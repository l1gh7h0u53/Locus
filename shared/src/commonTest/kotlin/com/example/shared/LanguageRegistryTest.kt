package com.example.shared

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Cross-platform Kotlin Multiplatform unit tests verifying [SupportedLanguage] and
 * [LanguageRegistry] completeness, uniqueness, code normalization, and type-safe mappings
 * across all 28 supported languages.
 */
class LanguageRegistryTest {

    @Test
    fun `registry contains all 28 unique supported languages with native names and flag emojis`() {
        assertEquals(28, LanguageRegistry.all.size)
        assertEquals(28, LanguageRegistry.byCode.size)
        assertEquals(28, LanguageRegistry.nativeNamesByCode.size)
        assertEquals(28, LanguageRegistry.flagEmojisByCode.size)
        assertEquals(28, LanguageRegistry.supportedCodes.size)

        val expectedCodes = setOf(
            "ar", "bn", "zh", "zh-TW", "cs", "da", "nl", "en",
            "fil", "fi", "fr", "de", "hi", "is", "it", "ja",
            "ko", "nb", "fa", "pl", "pt", "ru", "es", "sv",
            "th", "tr", "uk", "vi"
        )
        assertEquals(expectedCodes, LanguageRegistry.supportedCodes)

        for (lang in LanguageRegistry.all) {
            assertTrue(lang.code.isNotBlank(), "Code must not be blank for $lang")
            assertTrue(lang.nativeName.isNotBlank(), "Native name must not be blank for ${lang.code}")
            assertTrue(lang.flagEmoji.isNotBlank(), "Flag emoji must not be blank for ${lang.code}")
            assertEquals(lang.nativeName, LanguageRegistry.nativeNamesByCode[lang.code])
            assertEquals(lang.flagEmoji, LanguageRegistry.flagEmojisByCode[lang.code])
        }
    }

    @Test
    fun `sealed class exhaustive when matching covers every supported language`() {
        fun describe(lang: SupportedLanguage): String = when (lang) {
            SupportedLanguage.Arabic -> "ar"
            SupportedLanguage.Bengali -> "bn"
            SupportedLanguage.ChineseSimplified -> "zh"
            SupportedLanguage.ChineseTraditional -> "zh-TW"
            SupportedLanguage.Czech -> "cs"
            SupportedLanguage.Danish -> "da"
            SupportedLanguage.Dutch -> "nl"
            SupportedLanguage.English -> "en"
            SupportedLanguage.Filipino -> "fil"
            SupportedLanguage.Finnish -> "fi"
            SupportedLanguage.French -> "fr"
            SupportedLanguage.German -> "de"
            SupportedLanguage.Hindi -> "hi"
            SupportedLanguage.Icelandic -> "is"
            SupportedLanguage.Italian -> "it"
            SupportedLanguage.Japanese -> "ja"
            SupportedLanguage.Korean -> "ko"
            SupportedLanguage.Norwegian -> "nb"
            SupportedLanguage.Persian -> "fa"
            SupportedLanguage.Polish -> "pl"
            SupportedLanguage.Portuguese -> "pt"
            SupportedLanguage.Russian -> "ru"
            SupportedLanguage.Spanish -> "es"
            SupportedLanguage.Swedish -> "sv"
            SupportedLanguage.Thai -> "th"
            SupportedLanguage.Turkish -> "tr"
            SupportedLanguage.Ukrainian -> "uk"
            SupportedLanguage.Vietnamese -> "vi"
        }

        for (lang in LanguageRegistry.all) {
            assertEquals(lang.code, describe(lang))
        }
    }

    @Test
    fun `code normalization and lookups resolve variants, rtl flags, and fallbacks accurately`() {
        assertEquals(SupportedLanguage.English, LanguageRegistry.fromCode("en-US"))
        assertEquals(SupportedLanguage.ChineseTraditional, LanguageRegistry.fromCode("zh_Hant_HK"))
        assertEquals(SupportedLanguage.ChineseSimplified, LanguageRegistry.fromCode("zh-CN"))
        assertEquals(SupportedLanguage.Filipino, LanguageRegistry.fromCode("tl-PH"))
        assertEquals(SupportedLanguage.Norwegian, LanguageRegistry.fromCode("no-NO"))
        assertEquals(SupportedLanguage.Persian, LanguageRegistry.fromCode("FA_ir"))

        assertEquals("فارسی (ایران)", LanguageRegistry.getNativeName("fa"))
        assertEquals("🇮🇷", LanguageRegistry.getFlagEmoji("fa"))
        assertEquals("中文（繁體）", LanguageRegistry.getNativeName("zh-TW"))
        assertEquals("🇹🇼", LanguageRegistry.getFlagEmoji("zh-TW"))

        assertTrue(SupportedLanguage.Arabic.isRtl)
        assertTrue(SupportedLanguage.Persian.isRtl)
        assertFalse(SupportedLanguage.English.isRtl)
        assertFalse(SupportedLanguage.Turkish.isRtl)

        assertNull(LanguageRegistry.fromCode("xx-XX"))
        assertNull(LanguageRegistry.getNativeName("xx"))
        assertNull(LanguageRegistry.getFlagEmoji("xx"))
        assertEquals(SupportedLanguage.English, LanguageRegistry.fromCodeOrDefault("xx"))
        assertNotNull(LanguageRegistry.fromCode("tr"))
    }
}
