package com.example.i18n

import java.text.Collator
import java.util.Locale

/**
 * Standard configuration schema for a supported UI target language.
 *
 * @property code BCP-47 / ISO-639 language code (e.g., `"en"`, `"ar"`, `"fil"`, `"zh-TW"`).
 * @property name Human-readable language display name in native script / reference form.
 * @property dir Layout text direction (`"ltr"` or `"rtl"`).
 * @property script Four-letter ISO-15924 script identifier (e.g., `"Latn"`, `"Arab"`, `"Hans"`, `"Hant"`).
 * @property plurals Number of plural forms defined by CLDR for this language.
 */
data class TargetLanguageInfo(
    val code: String,
    val name: String,
    val dir: String,
    val script: String,
    val plurals: Int
)

/**
 * Complete Offline Country-to-Language Resolver supporting 28 full UI languages.
 *
 * Resolves language completely offline using:
 * 1. Direct System Locale & BCP-47 Script Check (if matching any of the 28 target languages)
 * 2. Country ISO Mapping Lookup (Telephony SIM / Network / Locale Country)
 * 3. Hard Fallback to English (`"en"`)
 */
object LanguageResolver {

    /** Default fallback language code when neither locale nor country ISO matches. */
    const val DEFAULT_LANGUAGE = "en"

    /** Registry of all 28 supported offline languages keyed by canonical language tag. */
    val TARGET_LANGUAGES = mapOf(
        "en" to TargetLanguageInfo("en", "English", "ltr", "Latn", 2),
        "ar" to TargetLanguageInfo("ar", "العربية", "rtl", "Arab", 6),
        "bn" to TargetLanguageInfo("bn", "বাংলা", "ltr", "Beng", 2),
        "zh" to TargetLanguageInfo("zh", "中文（简体）", "ltr", "Hans", 1),
        "zh-TW" to TargetLanguageInfo("zh-TW", "中文（繁體）", "ltr", "Hant", 1),
        "cs" to TargetLanguageInfo("cs", "Čeština", "ltr", "Latn", 3),
        "da" to TargetLanguageInfo("da", "Dansk", "ltr", "Latn", 2),
        "nl" to TargetLanguageInfo("nl", "Nederlands", "ltr", "Latn", 2),
        "fil" to TargetLanguageInfo("fil", "Filipino (Tagalog)", "ltr", "Latn", 2),
        "fi" to TargetLanguageInfo("fi", "Suomi", "ltr", "Latn", 2),
        "fr" to TargetLanguageInfo("fr", "Français", "ltr", "Latn", 2),
        "de" to TargetLanguageInfo("de", "Deutsch", "ltr", "Latn", 2),
        "hi" to TargetLanguageInfo("hi", "हिन्दी", "ltr", "Deva", 2),
        "is" to TargetLanguageInfo("is", "Íslenska", "ltr", "Latn", 2),
        "it" to TargetLanguageInfo("it", "Italiano", "ltr", "Latn", 2),
        "ja" to TargetLanguageInfo("ja", "日本語", "ltr", "Jpan", 1),
        "ko" to TargetLanguageInfo("ko", "한국어", "ltr", "Kore", 1),
        "nb" to TargetLanguageInfo("nb", "Norsk (Bokmål)", "ltr", "Latn", 2),
        "fa" to TargetLanguageInfo("fa", "فارسی (ایران)", "rtl", "Arab", 2),
        "pl" to TargetLanguageInfo("pl", "Polski", "ltr", "Latn", 3),
        "pt" to TargetLanguageInfo("pt", "Português", "ltr", "Latn", 2),
        "ru" to TargetLanguageInfo("ru", "Русский", "ltr", "Cyrl", 3),
        "es" to TargetLanguageInfo("es", "Español", "ltr", "Latn", 2),
        "sv" to TargetLanguageInfo("sv", "Svenska", "ltr", "Latn", 2),
        "th" to TargetLanguageInfo("th", "ไทย", "ltr", "Thai", 1),
        "tr" to TargetLanguageInfo("tr", "Türkçe", "ltr", "Latn", 2),
        "uk" to TargetLanguageInfo("uk", "Українська", "ltr", "Cyrl", 3),
        "vi" to TargetLanguageInfo("vi", "Tiếng Việt", "ltr", "Latn", 1)
    )

    /** Set of all 28 supported canonical language codes derived from [TARGET_LANGUAGES]. */
    val SUPPORTED_LANGUAGES = TARGET_LANGUAGES.keys

    // Static offline country-to-language routing table for automatic cold-start detection
    private val COUNTRY_TO_LANG_MAP: Map<String, String> = mapOf(
        // German (de)
        "DE" to "de", "AT" to "de", "CH" to "de", "LI" to "de", "LU" to "de",

        // Spanish (es)
        "ES" to "es", "MX" to "es", "AR" to "es", "CO" to "es", "PE" to "es",
        "CL" to "es", "EC" to "es", "GT" to "es", "CU" to "es", "BO" to "es",
        "DO" to "es", "HN" to "es", "PY" to "es", "SV" to "es", "NI" to "es",
        "CR" to "es", "PA" to "es", "UY" to "es", "VE" to "es", "GQ" to "es",

        // French (fr)
        "FR" to "fr", "BE" to "fr", "MC" to "fr", "SN" to "fr", "CI" to "fr",
        "CD" to "fr", "CG" to "fr", "CM" to "fr", "MG" to "fr", "ML" to "fr",
        "BF" to "fr", "NE" to "fr", "GN" to "fr", "TD" to "fr", "HT" to "fr",
        "BI" to "fr", "BJ" to "fr", "TG" to "fr", "GA" to "fr", "DJ" to "fr",

        // Arabic (ar)
        "SA" to "ar", "AE" to "ar", "EG" to "ar", "DZ" to "ar", "MA" to "ar",
        "IQ" to "ar", "SD" to "ar", "YE" to "ar", "SY" to "ar", "TN" to "ar",
        "JO" to "ar", "LY" to "ar", "OM" to "ar", "KW" to "ar", "QA" to "ar",
        "BH" to "ar", "MR" to "ar", "SO" to "ar", "KM" to "ar",

        // Iranian Persian / Farsi (fa)
        "IR" to "fa",

        // Italian (it)
        "IT" to "it", "SM" to "it", "VA" to "it",

        // Dutch (nl)
        "NL" to "nl", "SR" to "nl",

        // Turkish (tr)
        "TR" to "tr",

        // Polish (pl)
        "PL" to "pl",

        // Czech (cs)
        "CZ" to "cs",

        // Danish (da)
        "DK" to "da",

        // Swedish (sv)
        "SE" to "sv",

        // Norwegian Bokmål (nb)
        "NO" to "nb",

        // Finnish (fi)
        "FI" to "fi",

        // Icelandic (is)
        "IS" to "is",

        // Ukrainian (uk)
        "UA" to "uk",

        // Russian (ru)
        "RU" to "ru", "BY" to "ru", "KZ" to "ru", "KG" to "ru", "TJ" to "ru",
        "UZ" to "ru", "TM" to "ru", "AM" to "ru", "AZ" to "ru", "GE" to "ru",
        "MD" to "ru",

        // Portuguese (pt)
        "PT" to "pt", "BR" to "pt", "AO" to "pt", "MZ" to "pt", "CV" to "pt",
        "GW" to "pt", "ST" to "pt", "TL" to "pt",

        // Chinese Simplified (zh) & Traditional (zh-TW)
        "CN" to "zh", "SG" to "zh",
        "TW" to "zh-TW", "HK" to "zh-TW", "MO" to "zh-TW",

        // Korean (ko)
        "KR" to "ko",

        // Thai (th)
        "TH" to "th",

        // Vietnamese (vi)
        "VN" to "vi",

        // Filipino / Tagalog (fil)
        "PH" to "fil",

        // Hindi (hi)
        "IN" to "hi", "NP" to "hi", "BT" to "hi",

        // Bengali (bn)
        "BD" to "bn",

        // Japanese (ja)
        "JP" to "ja",

        // English (en)
        "US" to "en", "GB" to "en", "CA" to "en", "AU" to "en", "NZ" to "en",
        "IE" to "en", "ZA" to "en", "NG" to "en", "PK" to "en",
        "KE" to "en", "GH" to "en"
    )

    /**
     * Normalizes an arbitrary BCP-47 language tag (e.g., `"zh-Hant-TW"`, `"zh_TW"`, `"tl-PH"`,
     * `"no-NO"`, `"de-AT"`) to one of our canonical keys in [TARGET_LANGUAGES] when applicable.
     *
     * @param languageTag Raw language tag or code from Android [Locale], preferences, or tests.
     * @return Normalized canonical language key (or base subtag if unsupported).
     */
    fun normalizeLanguageCode(languageTag: String): String {
        val cleaned = languageTag.trim().replace('_', '-')
        if (cleaned.isEmpty()) return DEFAULT_LANGUAGE
        val parts = cleaned.split('-').filter { it.isNotEmpty() }
        val base = parts.firstOrNull()?.lowercase(Locale.US) ?: return DEFAULT_LANGUAGE

        if (base == "zh") {
            val hasTraditionalMarker = parts.drop(1).any { sub ->
                val upper = sub.uppercase(Locale.US)
                upper == "TW" || upper == "HK" || upper == "MO" || upper == "HANT"
            }
            return if (hasTraditionalMarker) "zh-TW" else "zh"
        }

        if (base == "tl" || base == "fil") {
            return "fil"
        }

        if (base == "no" || base == "nn" || base == "nb") {
            return "nb"
        }

        return base
    }

    /**
     * Resolves the nearest supported language code across all 28 languages:
     * 1. Direct System Locale Check (if matching any of [SUPPORTED_LANGUAGES])
     * 2. Offline Country ISO Mapping (SIM / Network / Region)
     * 3. Hard Fallback to [DEFAULT_LANGUAGE] (`"en"`)
     *
     * @param systemLang Device locale language tag (e.g., `"en-US"`, `"zh-TW"`, `"tr"`, `"fa"`).
     * @param countryIso Optional 2-letter ISO country code from telephony or locale.
     * @return Resolved canonical language key from [SUPPORTED_LANGUAGES].
     */
    fun resolveLanguage(systemLang: String, countryIso: String?): String {
        val normalizedLang = normalizeLanguageCode(systemLang)

        // 1. Direct language match (accounting for zh-TW when country ISO is TW/HK/MO under generic zh)
        if (SUPPORTED_LANGUAGES.contains(normalizedLang)) {
            if (normalizedLang == "zh" && !systemLang.contains("-")) {
                val region = countryIso?.uppercase(Locale.US)?.trim()
                if (region == "TW" || region == "HK" || region == "MO") {
                    return "zh-TW"
                }
            }
            return normalizedLang
        }

        // 2. Offline Country ISO lookup
        val normalizedCountry = countryIso?.uppercase(Locale.US)?.trim().orEmpty()
        if (normalizedCountry.isNotEmpty() && COUNTRY_TO_LANG_MAP.containsKey(normalizedCountry)) {
            return COUNTRY_TO_LANG_MAP[normalizedCountry]!!
        }

        // 3. Fallback
        return DEFAULT_LANGUAGE
    }

    /**
     * Resolves the localized display name of [targetLangCode] written in [activeLangCode], ensuring
     * the Select Language picker presents all 28 languages in the user's current language.
     *
     * @param targetLangCode Canonical code of the language entry being displayed.
     * @param activeLangCode Currently selected UI language code.
     * @return Localized display label.
     */
    fun getLocalizedLanguageName(targetLangCode: String, activeLangCode: String): String {
        val normalizedTarget = normalizeLanguageCode(targetLangCode)
        val normalizedActive = normalizeLanguageCode(activeLangCode)
        return LanguageDisplayNames.getName(normalizedTarget, normalizedActive)
    }

    /**
     * Returns all 28 supported languages sorted alphabetically using locale-aware [Collator]
     * rules for [activeLangCode].
     *
     * @param activeLangCode Currently active UI language code determining sort order and labels.
     * @return Alphabetically sorted list of [TargetLanguageInfo] entries.
     */
    fun getSortedLanguagesForLocale(activeLangCode: String): List<TargetLanguageInfo> {
        val normalizedActive = normalizeLanguageCode(activeLangCode)
        val collatorLocale = LocaleFormatter.getLocaleForLanguage(normalizedActive)
        val collator = Collator.getInstance(collatorLocale).apply {
            strength = Collator.PRIMARY
        }
        return TARGET_LANGUAGES.values.sortedWith { a, b ->
            val nameA = getLocalizedLanguageName(a.code, normalizedActive)
            val nameB = getLocalizedLanguageName(b.code, normalizedActive)
            val cmp = collator.compare(nameA, nameB)
            if (cmp != 0) cmp else a.code.compareTo(b.code)
        }
    }

    /**
     * Checks whether the given language code uses Right-to-Left (RTL) layout direction.
     *
     * @param languageCode Language code or tag (e.g., `"ar"`, `"fa"`).
     * @return `true` if the language requires RTL layout direction (Arabic or Persian/Farsi).
     */
    fun isRtl(languageCode: String): Boolean {
        val normalized = normalizeLanguageCode(languageCode)
        return TARGET_LANGUAGES[normalized]?.dir == "rtl" || normalized == "ar" || normalized == "fa"
    }

    /**
     * Checks whether the language typically produces longer button labels that benefit from
     * taller button containers and adaptive text wrapping.
     *
     * @param languageCode Optional language code or tag; returns `false` when `null`.
     * @return `true` for languages with longer compound/inflected action labels.
     */
    fun isLongTextLanguage(languageCode: String?): Boolean {
        if (languageCode == null) return false
        val lang = normalizeLanguageCode(languageCode)
        return lang in setOf(
            "es", "fr", "pt", "it", "nl", "pl", "cs",
            "uk", "ru", "tr", "vi", "fil", "sv", "da", "nb", "fi", "is"
        )
    }
}
