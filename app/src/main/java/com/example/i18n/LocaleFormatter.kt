package com.example.i18n

import com.example.CurrencyOption
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale
import kotlin.math.roundToInt

/**
 * =========================================================================================
 * FEATURE: Localized Currency & Numeric Formatter (LocaleFormatter)
 * =========================================================================================
 *
 * Description:
 * Production-grade typographic and numerical formatting engine ensuring tip values,
 * totals, percentages, and bill shares adhere strictly to regional conventions across
 * all 28 supported international languages.
 *
 * Formatting Rules Enforced:
 * - Decimal separators: Comma in European/Latin locales (e.g. 12,50 €), Dot in US/JP/TW ($12.50).
 * - Grouping thousands separators: Periods, non-breaking spaces, or commas.
 * - Currency placement: Prefix ($10.00, ¥1,500) vs Suffix (10,00 €, 150,00 zł, 250,00 Kč).
 * - Zero-decimal currencies: Japanese Yen, Korean Won, Vietnamese Dong, Icelandic Króna.
 * - Percentage typographic rules: French spacing before percent sign (15 % vs 15%).
 *
 * Dependencies:
 * - [com.example.CurrencyOption]: Currency symbols, suffix definitions, and codes.
 * - [java.text.DecimalFormat], [java.text.DecimalFormatSymbols]: Standard Java i18n formatters.
 * =========================================================================================
 */
object LocaleFormatter {

    /**
     * Currencies that conventionally operate without decimal fraction subdivisions (e.g. JPY, KRW, VND, ISK).
     */
    private val ZERO_DECIMAL_CURRENCIES = setOf(
        "JPY", "KRW", "VND", "CLP", "PYG", "HUF", "UGX", "RWF",
        "BIF", "GNF", "KMF", "DJF", "XAF", "XOF", "XPF", "ISK"
    )

    /**
     * Maps a canonical language code to its standard primary Java [Locale].
     *
     * @param langCode Canonical language tag (e.g., `"de"`, `"fr"`, `"fa"`, `"zh-TW"`, `"fil"`).
     * @return Resolved [Locale].
     */
    fun getLocaleForLanguage(langCode: String): Locale {
        return getLocale(langCode, null)
    }

    /**
     * Resolves precise Java [Locale] using both language code and optional country ISO across all
     * 28 supported languages.
     *
     * @param langCode Canonical language tag or ISO code.
     * @param countryIso Optional 2-letter ISO country code.
     * @return Configured [Locale].
     */
    fun getLocale(langCode: String, countryIso: String? = null): Locale {
        val cleanLang = LanguageResolver.normalizeLanguageCode(langCode)
        val cleanCountry = countryIso?.uppercase(Locale.US)?.trim()

        return try {
            when (cleanLang) {
                "ar" -> Locale.Builder().setLanguage("ar").setRegion(cleanCountry ?: "SA").build()
                "bn" -> Locale.Builder().setLanguage("bn").setRegion(cleanCountry ?: "BD").build()
                "zh" -> if (cleanCountry == "TW" || cleanCountry == "HK" || cleanCountry == "MO") {
                    Locale.TRADITIONAL_CHINESE
                } else {
                    Locale.SIMPLIFIED_CHINESE
                }
                "zh-TW" -> Locale.TRADITIONAL_CHINESE
                "cs" -> Locale.Builder().setLanguage("cs").setRegion(cleanCountry ?: "CZ").build()
                "da" -> Locale.Builder().setLanguage("da").setRegion(cleanCountry ?: "DK").build()
                "nl" -> Locale.Builder().setLanguage("nl").setRegion(cleanCountry ?: "NL").build()
                "fil" -> Locale.Builder().setLanguage("fil").setRegion(cleanCountry ?: "PH").build()
                "fi" -> Locale.Builder().setLanguage("fi").setRegion(cleanCountry ?: "FI").build()
                "fr" -> Locale.Builder().setLanguage("fr").setRegion(cleanCountry ?: "FR").build()
                "de" -> Locale.Builder().setLanguage("de").setRegion(cleanCountry ?: "DE").build()
                "hi" -> Locale.Builder().setLanguage("hi").setRegion(cleanCountry ?: "IN").build()
                "is" -> Locale.Builder().setLanguage("is").setRegion(cleanCountry ?: "IS").build()
                "it" -> Locale.Builder().setLanguage("it").setRegion(cleanCountry ?: "IT").build()
                "ja" -> Locale.JAPAN
                "ko" -> Locale.KOREA
                "nb" -> Locale.Builder().setLanguage("nb").setRegion(cleanCountry ?: "NO").build()
                "fa" -> Locale.Builder().setLanguage("fa").setRegion(cleanCountry ?: "IR").build()
                "pl" -> Locale.Builder().setLanguage("pl").setRegion(cleanCountry ?: "PL").build()
                "pt" -> Locale.Builder().setLanguage("pt").setRegion(cleanCountry ?: "BR").build()
                "ru" -> Locale.Builder().setLanguage("ru").setRegion(cleanCountry ?: "RU").build()
                "es" -> Locale.Builder().setLanguage("es").setRegion(cleanCountry ?: "ES").build()
                "sv" -> Locale.Builder().setLanguage("sv").setRegion(cleanCountry ?: "SE").build()
                "th" -> Locale.Builder().setLanguage("th").setRegion(cleanCountry ?: "TH").build()
                "tr" -> Locale.Builder().setLanguage("tr").setRegion(cleanCountry ?: "TR").build()
                "uk" -> Locale.Builder().setLanguage("uk").setRegion(cleanCountry ?: "UA").build()
                "vi" -> Locale.Builder().setLanguage("vi").setRegion(cleanCountry ?: "VN").build()
                else -> Locale.Builder().setLanguage("en").setRegion(cleanCountry ?: "US").build()
            }
        } catch (e: Throwable) {
            Locale.US
        }
    }

    /**
     * Retrieves the localized decimal separator character for the given language.
     *
     * @param langCode Canonical language tag.
     * @return Character (e.g. `'.'`, `','`, or `'٫'`).
     */
    fun getDecimalSeparator(langCode: String): Char {
        val locale = getLocaleForLanguage(langCode)
        return DecimalFormatSymbols.getInstance(locale).decimalSeparator
    }

    /**
     * Retrieves the localized grouping (thousands) separator character for the given language.
     *
     * @param langCode Canonical language tag.
     * @return Character (e.g. `','`, `'.'`, or `' '`).
     */
    fun getGroupingSeparator(langCode: String): Char {
        val locale = getLocaleForLanguage(langCode)
        return DecimalFormatSymbols.getInstance(locale).groupingSeparator
    }

    /**
     * Formats decimal currency values according to currency symbol placement and regional locale rules.
     *
     * @param amount Numerical monetary amount.
     * @param currency Active [CurrencyOption].
     * @param langCode Target canonical language tag.
     * @param countryIso Optional ISO country code.
     * @return Localized formatted string (e.g. `"$25.00"`, `"25,00 €"`, `"¥2,500"`).
     */
    fun formatCurrency(
        amount: Double,
        currency: CurrencyOption,
        langCode: String,
        countryIso: String? = null
    ): String {
        if (amount.isNaN() || amount.isInfinite()) {
            return if (currency.isSymbolAfter) "0.00 ${currency.symbol}" else "${currency.symbol}0.00"
        }

        val locale = getLocale(langCode, countryIso)
        val symbols = DecimalFormatSymbols.getInstance(locale)

        val isZeroDecimal = ZERO_DECIMAL_CURRENCIES.contains(currency.code.uppercase(Locale.US))
        val pattern = if (isZeroDecimal && amount % 1.0 == 0.0) {
            "#,##0"
        } else {
            "#,##0.00"
        }

        val df = DecimalFormat(pattern, symbols)
        val formattedNumber = df.format(amount)

        val isSuffix = currency.isSymbolAfter || isLocaleSuffixStandard(langCode, currency)
        val spaceSeparator = if (isSuffix) "\u00A0" else if (isPrefixWithSpace(langCode, currency)) "\u00A0" else ""

        val rawResult = if (isSuffix) {
            "$formattedNumber$spaceSeparator${currency.symbol}"
        } else {
            "${currency.symbol}$spaceSeparator$formattedNumber"
        }

        // Ensure non-breaking spaces so numbers and currency symbols never break across lines
        return rawResult.replace(' ', '\u00A0')
    }

    /**
     * Formats pure numerical amount with locale grouping and decimal separators without currency symbol.
     *
     * @param amount Decimal amount.
     * @param langCode Target canonical language tag.
     * @param forceTwoDecimals True to always output 2 fractional digits.
     * @return Formatted numerical string.
     */
    fun formatAmountOnly(
        amount: Double,
        langCode: String,
        forceTwoDecimals: Boolean = true
    ): String {
        if (amount.isNaN() || amount.isInfinite()) return "0.00"
        val locale = getLocaleForLanguage(langCode)
        val symbols = DecimalFormatSymbols.getInstance(locale)
        val pattern = if (forceTwoDecimals) "#,##0.00" else "#,##0.##"
        val df = DecimalFormat(pattern, symbols)
        return df.format(amount)
    }

    /**
     * Formats quick add pill values (+1, +5, +10, etc.) with correct symbol placement.
     *
     * @param amount Value to increment.
     * @param currency Target currency.
     * @param langCode Canonical language tag.
     * @return Formatted chip text (e.g. `"+$5"`, `"+5 €"`).
     */
    fun formatQuickAdd(amount: Double, currency: CurrencyOption, langCode: String): String {
        val whole = amount.toInt()
        val isSuffix = currency.isSymbolAfter || isLocaleSuffixStandard(langCode, currency)
        return if (isSuffix) {
            "+$whole ${currency.symbol}"
        } else {
            "+${currency.symbol}$whole"
        }
    }

    /**
     * Formats percentage values with locale-aware decimal formatting.
     *
     * @param percent Percentage as decimal fraction (e.g. `0.15` for `15%`).
     * @param langCode Target canonical language tag.
     * @return Formatted percentage string (e.g. `"15.0%"`, `"15,0 %"`).
     */
    fun formatPercent(percent: Double, langCode: String): String {
        val locale = getLocaleForLanguage(langCode)
        val symbols = DecimalFormatSymbols.getInstance(locale)
        val percentValue = percent * 100
        val df = DecimalFormat("#0.0", symbols)
        val valueStr = df.format(percentValue)
        return when (LanguageResolver.normalizeLanguageCode(langCode)) {
            "fr" -> "$valueStr %"
            else -> "$valueStr%"
        }
    }

    /**
     * Formats integer percentage values (e.g. `15%`).
     *
     * @param percent Percentage as decimal fraction (e.g. `0.15`).
     * @param langCode Target canonical language tag.
     * @return Formatted string (e.g. `"15%"`, `"15 %"`).
     */
    fun formatIntegerPercent(percent: Double, langCode: String): String {
        val intVal = (percent * 100).roundToInt()
        return when (LanguageResolver.normalizeLanguageCode(langCode)) {
            "fr" -> "$intVal %"
            else -> "$intVal%"
        }
    }

    /**
     * Determines whether regional conventions for this locale place the currency symbol as a suffix.
     */
    private fun isLocaleSuffixStandard(langCode: String, currency: CurrencyOption): Boolean {
        val cleanLang = LanguageResolver.normalizeLanguageCode(langCode)
        return when (cleanLang) {
            "de", "es", "it", "fi", "sv", "da", "nb", "cs", "pl", "is" ->
                currency == CurrencyOption.EUR || currency.code == "EUR"
            "fr" -> currency == CurrencyOption.EUR || currency.code == "EUR" || currency.code.endsWith("F")
            "ru", "uk" -> true
            "tr" -> currency.code == "TRY" || currency.code == "EUR"
            else -> false
        }
    }

    /**
     * Determines whether regional conventions for this locale insert a space between symbol and number for prefixes.
     */
    private fun isPrefixWithSpace(langCode: String, currency: CurrencyOption): Boolean {
        val cleanLang = LanguageResolver.normalizeLanguageCode(langCode)
        return when {
            currency.code == "BRL" -> true
            cleanLang == "hi" && currency.code == "INR" -> true
            cleanLang == "bn" && currency.code == "BDT" -> true
            cleanLang == "nl" && currency.code == "EUR" -> true
            else -> false
        }
    }
}
