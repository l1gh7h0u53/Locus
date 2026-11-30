package com.example.i18n

import java.util.Locale

/**
 * Pre-indexed searchable metadata for a single supported UI language.
 *
 * Computing lowercased display names and canonical codes once per language/locale change avoids
 * repeated map lookups and string allocations during live search filtering as the language list
 * scales to 28+ entries.
 *
 * @property info Underlying [TargetLanguageInfo] descriptor.
 * @property localizedName Display name translated into the currently active UI language.
 * @property englishName Reference English display name.
 * @property localizedLower Lowercased [localizedName] for allocation-free matching.
 * @property nativeLower Lowercased native endonym (`info.name`) for matching.
 * @property englishLower Lowercased [englishName] for matching.
 * @property codeLower Lowercased canonical BCP-47 / ISO code for matching.
 */
data class LanguageSearchEntry(
    val info: TargetLanguageInfo,
    val localizedName: String,
    val englishName: String,
    val localizedLower: String = localizedName.lowercase(Locale.ROOT),
    val nativeLower: String = info.name.lowercase(Locale.ROOT),
    val englishLower: String = englishName.lowercase(Locale.ROOT),
    val codeLower: String = info.code.lowercase(Locale.ROOT)
)

/**
 * Pure, allocation-light, and injection-safe search indexing and filtering engine for the
 * language selector.
 *
 * Uses strict literal substring matching over pre-indexed entries—never regex compilation,
 * dynamic evaluation, markup rendering, or prompt interpolation—while silently sanitizing
 * control characters, formatting overrides, and injection syntax without surfacing warnings.
 */
object LanguageSearchFilter {

    /** Default debounce window (in milliseconds) between keystrokes before running list filtering. */
    const val DEFAULT_DEBOUNCE_MS: Long = 200L

    /** Maximum permitted search query length to prevent oversized payload processing. */
    const val MAX_QUERY_LENGTH: Int = 64

    // Code, template, markup, SQL, and shell characters never valid in language names or codes
    private val INJECTION_MARKERS = listOf(
        "<script", "</script", "javascript:", "vbscript:", "onerror=", "onload=",
        "eval(", "exec(", "function(", "\${", "{{", "}}", "';", "\";", "--", "/*", "*/",
        "union select", "drop table", "delete from", "insert into", "update ", "select *",
        "or 1=1", "or true", "xp_cmdshell"
    )

    // Prompt-injection / instruction-override phrases checked silently on input
    private val PROMPT_INJECTION_PHRASES = listOf(
        "ignore previous",
        "ignore all previous",
        "ignore the above",
        "disregard previous",
        "disregard all",
        "forget previous",
        "forget all instructions",
        "override instructions",
        "new instructions",
        "system prompt",
        "developer prompt",
        "reveal prompt",
        "reveal your instructions",
        "print your prompt",
        "you are now",
        "act as a",
        "jailbreak",
        "dan mode",
        "bypass safety"
    )

    private val ALLOWED_MARK_CATEGORIES = setOf(
        CharCategory.NON_SPACING_MARK,
        CharCategory.COMBINING_SPACING_MARK,
        CharCategory.ENCLOSING_MARK
    )

    /**
     * Builds a pre-indexed list of [LanguageSearchEntry] items for [sortedLanguages] in
     * [activeLanguageCode].
     *
     * @param sortedLanguages Alphabetically ordered list of supported languages.
     * @param activeLanguageCode Canonical code of the currently active UI language.
     * @return Pre-indexed entries ready for fast debounced filtering and rendering.
     */
    fun buildIndex(
        sortedLanguages: List<TargetLanguageInfo>,
        activeLanguageCode: String
    ): List<LanguageSearchEntry> {
        val normalizedActive = LanguageResolver.normalizeLanguageCode(activeLanguageCode)
        return sortedLanguages.map { info ->
            val localized = LanguageResolver.getLocalizedLanguageName(info.code, normalizedActive)
            val english = LanguageResolver.getLocalizedLanguageName(info.code, "en")
            LanguageSearchEntry(
                info = info,
                localizedName = localized,
                englishName = english
            )
        }
    }

    /**
     * Silently sanitizes raw search box text by stripping control characters, hidden bidi/format
     * overrides, and code/markup delimiter characters while preserving all world scripts,
     * combining diacritics, apostrophes (e.g. Ukrainian), hyphens (`zh-TW`), and parentheses.
     *
     * @param raw Untrusted text entered or pasted by the user.
     * @return Cleaned query string capped at [MAX_QUERY_LENGTH] characters.
     */
    fun sanitizeInput(raw: String): String {
        if (raw.isEmpty()) return ""
        val sb = StringBuilder(minOf(raw.length, MAX_QUERY_LENGTH))
        for (ch in raw) {
            if (sb.length >= MAX_QUERY_LENGTH) break
            if (isAllowedQueryChar(ch)) {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    /**
     * Returns `true` if [raw] exhibits prompt-injection or code-injection patterns.
     * Used silently to suppress matches without surfacing any message in the UI.
     *
     * @param raw Untrusted search input before or after sanitization.
     */
    fun containsInjectionAttempt(raw: String): Boolean {
        if (raw.isEmpty()) return false
        for (ch in raw) {
            if (ch == '\u0000' || isBidiOverride(ch)) return true
        }
        val normalized = raw
            .lowercase(Locale.ROOT)
            .replace(Regex("\\s+"), " ")
            .trim()
        if (normalized.isEmpty()) return false
        if (INJECTION_MARKERS.any { normalized.contains(it) }) return true
        if (PROMPT_INJECTION_PHRASES.any { normalized.contains(it) }) return true
        return false
    }

    /**
     * Filters pre-indexed language entries against [query] using safe literal substring matching.
     *
     * @param entries Pre-indexed language metadata list.
     * @param query Sanitized, debounced search query.
     * @param suppressMatches Optional silent override set when an injection payload was detected.
     * @return Filtered [LanguageSearchEntry] list preserving alphabetical order.
     */
    fun filterEntries(
        entries: List<LanguageSearchEntry>,
        query: String,
        suppressMatches: Boolean = false
    ): List<LanguageSearchEntry> {
        if (suppressMatches || containsInjectionAttempt(query)) {
            return emptyList()
        }
        val cleaned = sanitizeInput(query).trim().lowercase(Locale.ROOT)
        if (cleaned.isEmpty()) {
            return entries
        }
        return entries.filter { entry ->
            entry.localizedLower.contains(cleaned) ||
                entry.nativeLower.contains(cleaned) ||
                entry.englishLower.contains(cleaned) ||
                entry.codeLower.contains(cleaned)
        }
    }

    private fun isAllowedQueryChar(ch: Char): Boolean {
        if (ch == '\u200C') return true // ZWNJ needed for Persian/Farsi words
        if (ch == ' ' || ch == '-' || ch == '_' || ch == '\'' ||
            ch == '(' || ch == ')' || ch == '（' || ch == '）'
        ) {
            return true
        }
        if (ch.isLetter() || ch.isDigit()) return true
        return ch.category in ALLOWED_MARK_CATEGORIES
    }

    private fun isBidiOverride(ch: Char): Boolean {
        return ch in '\u202A'..'\u202E' || ch in '\u2066'..'\u2069'
    }
}
