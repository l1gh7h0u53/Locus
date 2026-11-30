package com.example.i18n

import android.content.Context
import android.content.ContextWrapper
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import java.util.Locale

/**
 * =========================================================================================
 * FEATURE: Dynamic Runtime Locale Context Wrapper (LocaleContextWrapper)
 * =========================================================================================
 *
 * Description:
 * Injects a customized [Configuration] into the Android [Context] hierarchy at runtime.
 * Allows instant, flicker-free language switching across all 28 supported offline languages
 * (including Traditional vs. Simplified Chinese, Filipino/Tagalog, Norwegian Bokmål, and RTL
 * Arabic & Iranian Persian/Farsi) without requiring a full process restart.
 *
 * Capabilities:
 * - API 24+ LocaleList support: Updates Android N+ locale lists and layout direction (LTR/RTL).
 * - Legacy fallback: Sets configuration locale for older Android API levels.
 * - RTL awareness: Automatically flips layout directions for Right-to-Left languages (Arabic, Persian).
 * =========================================================================================
 */
class LocaleContextWrapper(base: Context) : ContextWrapper(base) {
    companion object {
        /**
         * Wraps an existing [Context] with a new [Configuration] tuned to the requested [languageCode].
         *
         * @param context Source Android context.
         * @param languageCode Canonical language tag (e.g. `"en"`, `"zh-TW"`, `"fil"`, `"fa"`, `"ar"`).
         * @param forceRtl When `true`, forces the wrapped configuration's layout direction to RTL
         *   while retaining the requested language's strings and regional formatting.
         * @return Wrapped [ContextWrapper] referencing the localized configuration.
         */
        fun wrap(
            context: Context,
            languageCode: String,
            forceRtl: Boolean = false
        ): ContextWrapper {
            val normalized = LanguageResolver.normalizeLanguageCode(languageCode)
            val locale = when (normalized) {
                "zh" -> Locale.SIMPLIFIED_CHINESE
                "zh-TW" -> Locale.TRADITIONAL_CHINESE
                "fil" -> Locale.forLanguageTag("fil-PH")
                "nb" -> Locale.forLanguageTag("nb-NO")
                "fa" -> Locale.forLanguageTag("fa-IR")
                else -> Locale.forLanguageTag(normalized)
            }
            Locale.setDefault(locale)

            val resources = context.resources
            val configuration = Configuration(resources.configuration)

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                configuration.setLocales(LocaleList(locale))
            } else {
                @Suppress("DEPRECATION")
                configuration.locale = locale
            }

            // Override layout direction with an RTL locale when Force RTL debug mode is active
            val directionLocale = if (forceRtl) Locale.forLanguageTag("fa-IR") else locale
            configuration.setLayoutDirection(directionLocale)
            val newContext = context.createConfigurationContext(configuration)
            return ContextWrapper(newContext)
        }
    }
}
