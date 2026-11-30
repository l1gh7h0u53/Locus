package com.example.shared

/**
 * Type-safe sealed class hierarchy representing every supported application language in the
 * shared Kotlin Multiplatform domain layer.
 *
 * Each concrete `data object` binds a language's canonical BCP-47 / ISO-639 [code], endonym
 * [nativeName], representative [flagEmoji], and [isRtl] layout direction flag so callers can
 * perform exhaustive `when` matching without stringly-typed errors.
 *
 * @property code Canonical BCP-47 / ISO-639 language code (e.g., `"en"`, `"zh-TW"`, `"fil"`).
 * @property nativeName Endonym / native-script display name for the language.
 * @property flagEmoji Representative regional Unicode flag emoji for the language.
 * @property isRtl `true` when the language renders Right-to-Left (`"ar"`, `"fa"`).
 */
sealed class SupportedLanguage(
    val code: String,
    val nativeName: String,
    val flagEmoji: String,
    val isRtl: Boolean = false
) {
    /** Arabic (`ar`) — Right-to-Left. */
    data object Arabic : SupportedLanguage(
        code = "ar",
        nativeName = "العربية",
        flagEmoji = "🇸🇦",
        isRtl = true
    )

    /** Bengali (`bn`). */
    data object Bengali : SupportedLanguage(
        code = "bn",
        nativeName = "বাংলা",
        flagEmoji = "🇧🇩"
    )

    /** Chinese Simplified (`zh`). */
    data object ChineseSimplified : SupportedLanguage(
        code = "zh",
        nativeName = "中文（简体）",
        flagEmoji = "🇨🇳"
    )

    /** Chinese Traditional (`zh-TW`). */
    data object ChineseTraditional : SupportedLanguage(
        code = "zh-TW",
        nativeName = "中文（繁體）",
        flagEmoji = "🇹🇼"
    )

    /** Czech (`cs`). */
    data object Czech : SupportedLanguage(
        code = "cs",
        nativeName = "Čeština",
        flagEmoji = "🇨🇿"
    )

    /** Danish (`da`). */
    data object Danish : SupportedLanguage(
        code = "da",
        nativeName = "Dansk",
        flagEmoji = "🇩🇰"
    )

    /** Dutch (`nl`). */
    data object Dutch : SupportedLanguage(
        code = "nl",
        nativeName = "Nederlands",
        flagEmoji = "🇳🇱"
    )

    /** English (`en`). */
    data object English : SupportedLanguage(
        code = "en",
        nativeName = "English",
        flagEmoji = "🇬🇧"
    )

    /** Filipino / Tagalog (`fil`). */
    data object Filipino : SupportedLanguage(
        code = "fil",
        nativeName = "Filipino (Tagalog)",
        flagEmoji = "🇵🇭"
    )

    /** Finnish (`fi`). */
    data object Finnish : SupportedLanguage(
        code = "fi",
        nativeName = "Suomi",
        flagEmoji = "🇫🇮"
    )

    /** French (`fr`). */
    data object French : SupportedLanguage(
        code = "fr",
        nativeName = "Français",
        flagEmoji = "🇫🇷"
    )

    /** German (`de`). */
    data object German : SupportedLanguage(
        code = "de",
        nativeName = "Deutsch",
        flagEmoji = "🇩🇪"
    )

    /** Hindi (`hi`). */
    data object Hindi : SupportedLanguage(
        code = "hi",
        nativeName = "हिन्दी",
        flagEmoji = "🇮🇳"
    )

    /** Icelandic (`is`). */
    data object Icelandic : SupportedLanguage(
        code = "is",
        nativeName = "Íslenska",
        flagEmoji = "🇮🇸"
    )

    /** Italian (`it`). */
    data object Italian : SupportedLanguage(
        code = "it",
        nativeName = "Italiano",
        flagEmoji = "🇮🇹"
    )

    /** Japanese (`ja`). */
    data object Japanese : SupportedLanguage(
        code = "ja",
        nativeName = "日本語",
        flagEmoji = "🇯🇵"
    )

    /** Korean (`ko`). */
    data object Korean : SupportedLanguage(
        code = "ko",
        nativeName = "한국어",
        flagEmoji = "🇰🇷"
    )

    /** Norwegian Bokmål (`nb`). */
    data object Norwegian : SupportedLanguage(
        code = "nb",
        nativeName = "Norsk (Bokmål)",
        flagEmoji = "🇳🇴"
    )

    /** Iranian Persian / Farsi (`fa`) — Right-to-Left. */
    data object Persian : SupportedLanguage(
        code = "fa",
        nativeName = "فارسی (ایران)",
        flagEmoji = "🇮🇷",
        isRtl = true
    )

    /** Polish (`pl`). */
    data object Polish : SupportedLanguage(
        code = "pl",
        nativeName = "Polski",
        flagEmoji = "🇵🇱"
    )

    /** Portuguese (`pt`). */
    data object Portuguese : SupportedLanguage(
        code = "pt",
        nativeName = "Português",
        flagEmoji = "🇵🇹"
    )

    /** Russian (`ru`). */
    data object Russian : SupportedLanguage(
        code = "ru",
        nativeName = "Русский",
        flagEmoji = "🇷🇺"
    )

    /** Spanish (`es`). */
    data object Spanish : SupportedLanguage(
        code = "es",
        nativeName = "Español",
        flagEmoji = "🇪🇸"
    )

    /** Swedish (`sv`). */
    data object Swedish : SupportedLanguage(
        code = "sv",
        nativeName = "Svenska",
        flagEmoji = "🇸🇪"
    )

    /** Thai (`th`). */
    data object Thai : SupportedLanguage(
        code = "th",
        nativeName = "ไทย",
        flagEmoji = "🇹🇭"
    )

    /** Turkish (`tr`). */
    data object Turkish : SupportedLanguage(
        code = "tr",
        nativeName = "Türkçe",
        flagEmoji = "🇹🇷"
    )

    /** Ukrainian (`uk`). */
    data object Ukrainian : SupportedLanguage(
        code = "uk",
        nativeName = "Українська",
        flagEmoji = "🇺🇦"
    )

    /** Vietnamese (`vi`). */
    data object Vietnamese : SupportedLanguage(
        code = "vi",
        nativeName = "Tiếng Việt",
        flagEmoji = "🇻🇳"
    )
}

/**
 * Pure Kotlin Multiplatform registry mapping all 28 supported languages to their strongly-typed
 * [SupportedLanguage] entries, localized BCP-47 codes, native names, and flag emojis.
 */
object LanguageRegistry {

    /** Canonical default language fallback. */
    val defaultLanguage: SupportedLanguage = SupportedLanguage.English

    /** Complete ordered list of all 28 supported [SupportedLanguage] entries. */
    val all: List<SupportedLanguage> = listOf(
        SupportedLanguage.Arabic,
        SupportedLanguage.Bengali,
        SupportedLanguage.ChineseSimplified,
        SupportedLanguage.ChineseTraditional,
        SupportedLanguage.Czech,
        SupportedLanguage.Danish,
        SupportedLanguage.Dutch,
        SupportedLanguage.English,
        SupportedLanguage.Filipino,
        SupportedLanguage.Finnish,
        SupportedLanguage.French,
        SupportedLanguage.German,
        SupportedLanguage.Hindi,
        SupportedLanguage.Icelandic,
        SupportedLanguage.Italian,
        SupportedLanguage.Japanese,
        SupportedLanguage.Korean,
        SupportedLanguage.Norwegian,
        SupportedLanguage.Persian,
        SupportedLanguage.Polish,
        SupportedLanguage.Portuguese,
        SupportedLanguage.Russian,
        SupportedLanguage.Spanish,
        SupportedLanguage.Swedish,
        SupportedLanguage.Thai,
        SupportedLanguage.Turkish,
        SupportedLanguage.Ukrainian,
        SupportedLanguage.Vietnamese
    )

    /** Map of canonical localized language codes to their [SupportedLanguage] instances. */
    val byCode: Map<String, SupportedLanguage> = all.associateBy { it.code }

    /** Map of canonical localized language codes to their native display names. */
    val nativeNamesByCode: Map<String, String> = all.associate { it.code to it.nativeName }

    /** Map of canonical localized language codes to their representative flag emojis. */
    val flagEmojisByCode: Map<String, String> = all.associate { it.code to it.flagEmoji }

    /** Set of all 28 canonical localized language codes. */
    val supportedCodes: Set<String> = byCode.keys

    /**
     * Normalizes an arbitrary BCP-47 language tag or alias (e.g., `"zh_Hant_TW"`, `"tl-PH"`,
     * `"no-NO"`, `"FA_ir"`) into a canonical language code recognized by [byCode].
     *
     * @param languageTag Raw language tag or code.
     * @return Normalized canonical code (or lowercased primary subtag if outside the 28 languages).
     */
    fun normalizeCode(languageTag: String): String {
        val cleaned = languageTag.trim().replace('_', '-')
        if (cleaned.isEmpty()) return defaultLanguage.code

        val parts = cleaned.split('-').filter { it.isNotEmpty() }
        val base = parts.firstOrNull()?.lowercase() ?: return defaultLanguage.code

        if (base == "zh") {
            val isTraditional = parts.drop(1).any { sub ->
                val upper = sub.uppercase()
                upper == "TW" || upper == "HK" || upper == "MO" || upper == "HANT"
            }
            return if (isTraditional) SupportedLanguage.ChineseTraditional.code
            else SupportedLanguage.ChineseSimplified.code
        }

        if (base == "tl" || base == "fil") {
            return SupportedLanguage.Filipino.code
        }

        if (base == "no" || base == "nn" || base == "nb") {
            return SupportedLanguage.Norwegian.code
        }

        return base
    }

    /**
     * Looks up a [SupportedLanguage] by any localized code or BCP-47 tag, returning `null` if unsupported.
     */
    fun fromCode(code: String): SupportedLanguage? {
        return byCode[normalizeCode(code)]
    }

    /**
     * Resolves a [SupportedLanguage] by any localized code or BCP-47 tag, falling back to
     * [SupportedLanguage.English] when unsupported or blank.
     */
    fun fromCodeOrDefault(code: String): SupportedLanguage {
        return fromCode(code) ?: defaultLanguage
    }

    /**
     * Returns the native display name for the given [code] (normalized), or `null` if unsupported.
     */
    fun getNativeName(code: String): String? = fromCode(code)?.nativeName

    /**
     * Returns the representative flag emoji for the given [code] (normalized), or `null` if unsupported.
     */
    fun getFlagEmoji(code: String): String? = fromCode(code)?.flagEmoji
}
