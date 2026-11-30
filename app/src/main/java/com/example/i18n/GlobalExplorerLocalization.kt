package com.example.i18n

import com.example.CountryTippingData
import com.example.CurrencyOption
import java.util.Currency
import java.util.Locale

/**
 * =========================================================================================
 * FEATURE: Dynamic Global Explorer & Currency Localization Engine
 * =========================================================================================
 *
 * Description:
 * Provides real-time dynamic internationalization (i18n) across all 28 supported languages for:
 * 1. World Currencies (ISO-4217 labels resolved dynamically + curated custom overrides).
 * 2. Country Names (Official ISO-3166 sovereign translations in the active language).
 * 3. Cultural Tipping Matrix Archetypes (Matrix A through E descriptions).
 * 4. Global Explorer unlock countdown and celebration messages.
 *
 * Dependencies:
 * - [com.example.CountryTippingData]: Tipping model and ISO codes.
 * - [com.example.CurrencyOption]: Currency options and symbols.
 * - [com.example.i18n.LocaleFormatter]: Target locale resolution.
 * =========================================================================================
 */
object GlobalExplorerLocalization {

    /**
     * Matrix Archetype descriptions localized across all 28 supported languages.
     */
    private val MATRIX_LOCALIZATIONS: Map<String, Map<String, String>> = mapOf(
        "A" to mapOf(
            "en" to "Matrix A: North America, Latin America & Africa",
            "de" to "Matrix A: Nordamerika, Lateinamerika & Afrika",
            "fr" to "Matrice A : Amérique du Nord, Amérique latine et Afrique",
            "es" to "Matriz A: Norteamérica, Latinoamérica y África",
            "pt" to "Matriz A: América do Norte, América Latina e África",
            "ru" to "Матрица А: Северная и Латинская Америка, Африка",
            "ja" to "マトリックスA：北米・中南米・アフリカ",
            "zh" to "矩阵 A：北美、拉丁美洲与非洲",
            "zh-TW" to "矩陣 A：北美、拉丁美洲與非洲",
            "ar" to "المصفوفة أ: أمريكا الشمالية واللاتينية وإفريقيا",
            "hi" to "मैट्रिक्स A: उत्तर अमेरिका, लैटिन अमेरिका और अफ्रीका",
            "bn" to "ম্যাট্রিক্স A: উত্তর আমেরিকা, ল্যাটিন আমেরিকা এবং আফ্রিকা",
            "tr" to "Matris A: Kuzey Amerika, Latin Amerika ve Afrika",
            "ko" to "매트릭스 A: 북미, 중남미 및 아프리카",
            "it" to "Matrice A: Nord America, America Latina e Africa",
            "fa" to "ماتریس A: آمریکای شمالی، آمریکای لاتین و آفریقا",
            "nl" to "Matrix A: Noord-Amerika, Latijns-Amerika & Afrika",
            "pl" to "Matryca A: Ameryka Północna, Ameryka Łacińska i Afryka",
            "th" to "เมทริกซ์ A: อเมริกาเหนือ ละตินอเมริกา และแอฟริกา",
            "sv" to "Matris A: Nordamerika, Latinamerika och Afrika",
            "uk" to "Матриця А: Північна і Латинська Америка, Африка",
            "cs" to "Matice A: Severní Amerika, Latinská Amerika a Afrika",
            "da" to "Matrice A: Nordamerika, Latinamerika og Afrika",
            "fil" to "Matrix A: Hilagang Amerika, Latin Amerika at Aprika",
            "vi" to "Ma trận A: Bắc Mỹ, Mỹ Latinh và Châu Phi",
            "nb" to "Matrise A: Nord-Amerika, Latin-Amerika og Afrika",
            "fi" to "Matriisi A: Pohjois-Amerikka, Latinalainen Amerikka ja Afrikka",
            "is" to "Fylki A: Norður-Ameríka, Rómanska Ameríka og Afríka"
        ),
        "B" to mapOf(
            "en" to "Matrix B: Eastern Europe, Balkans & Central Asia",
            "de" to "Matrix B: Osteuropa, Balkan & Zentralasien",
            "fr" to "Matrice B : Europe de l'Est, Balkans et Asie centrale",
            "es" to "Matriz B: Europa del Este, Balcanes y Asia Central",
            "pt" to "Matriz B: Europa Oriental, Bálcãs e Ásia Central",
            "ru" to "Матрица Б: Восточная Европа, Балканы и Центральная Азия",
            "ja" to "マトリックスB：東欧・バルカン・中央アジア",
            "zh" to "矩阵 B：东欧、巴尔干与中亚",
            "zh-TW" to "矩陣 B：東歐、巴爾幹與中亞",
            "ar" to "المصفوفة ب: أوروبا الشرقية والبلقان وآسيا الوسطى",
            "hi" to "मैट्रिक्स B: पूर्वी यूरोप, बाल्कन और मध्य एशिया",
            "bn" to "ম্যাট্রিক্স B: পূর্ব ইউরোপ, বলকান এবং মধ্য এশিয়া",
            "tr" to "Matris B: Doğu Avrupa, Balkanlar ve Orta Asya",
            "ko" to "매트릭스 B: 동유럽, 발칸반도 및 중앙아시아",
            "it" to "Matrice B: Europa Orientale, Balcani e Asia Centrale",
            "fa" to "ماتریس B: اروپای شرقی، بالکان و آسیای مرکزی",
            "nl" to "Matrix B: Oost-Europa, Balkan & Centraal-Azië",
            "pl" to "Matryca B: Europa Wschodnia, Bałkany i Azja Centralna",
            "th" to "เมทริกซ์ B: ยุโรปตะวันออก บอลข่าน และเอเชียกลาง",
            "sv" to "Matris B: Östeuropa, Balkan och Centralasien",
            "uk" to "Матриця Б: Східна Європа, Балкани та Центральна Азія",
            "cs" to "Matice B: Východní Evropa, Balkán a Střední Asie",
            "da" to "Matrice B: Østeuropa, Balkan og Centralasien",
            "fil" to "Matrix B: Silangang Europa, Balkans at Gitnang Asya",
            "vi" to "Ma trận B: Đông Âu, Balkan và Trung Á",
            "nb" to "Matrise B: Øst-Europa, Balkan og Sentral-Asia",
            "fi" to "Matriisi B: Itä-Eurooppa, Balkan ja Keski-Aasia",
            "is" to "Fylki B: Austur-Evrópa, Balkanskagi og Mið-Asía"
        ),
        "C" to mapOf(
            "en" to "Matrix C: Western & Northern Europe, Oceania",
            "de" to "Matrix C: West-/Nordeuropa & Ozeanien",
            "fr" to "Matrice C : Europe de l'Ouest / du Nord et Océanie",
            "es" to "Matriz C: Europa Occidental / del Norte y Oceanía",
            "pt" to "Matriz C: Europa Ocidental / Setentrional e Oceania",
            "ru" to "Матрица В: Западная и Северная Европа, Океания",
            "ja" to "マトリックスC：西欧・北欧・オセアニア",
            "zh" to "矩阵 C：西欧、北欧与大洋洲",
            "zh-TW" to "矩陣 C：西歐、北歐與大洋洲",
            "ar" to "المصفوفة ج: غرب وشمال أوروبا وأوقيانوسيا",
            "hi" to "मैट्रिक्स C: पश्चिमी और उत्तरी यूरोप, ओशिनिया",
            "bn" to "ম্যাট্রিক্স C: পশ্চিম ও উত্তর ইউরোপ এবং ওশেনিয়া",
            "tr" to "Matris C: Batı ve Kuzey Avrupa, Okyanusya",
            "ko" to "매트릭스 C: 서유럽, 북유럽 및 오세아니아",
            "it" to "Matrice C: Europa Occidentale e Settentrionale, Oceania",
            "fa" to "ماتریس C: اروپای غربی و شمالی، اقیانوسیه",
            "nl" to "Matrix C: West- & Noord-Europa, Oceanië",
            "pl" to "Matryca C: Europa Zachodnia i Północna, Oceania",
            "th" to "เมทริกซ์ C: ยุโรปตะวันตกและเหนือ โอเชียเนีย",
            "sv" to "Matris C: Västra & norra Europa, Oceanien",
            "uk" to "Матриця В: Західна і Північна Європа, Океанія",
            "cs" to "Matice C: Západní a severní Evropa, Oceánie",
            "da" to "Matrice C: Vest- og Nordeuropa, Oceanien",
            "fil" to "Matrix C: Kanluran at Hilagang Europa, Oceania",
            "vi" to "Ma trận C: Tây & Bắc Âu, Châu Đại Dương",
            "nb" to "Matrise C: Vest- og Nord-Europa, Oseania",
            "fi" to "Matriisi C: Länsi- ja Pohjois-Eurooppa, Oseania",
            "is" to "Fylki C: Vestur- og Norður-Evrópa, Eyjaálfa"
        ),
        "D" to mapOf(
            "en" to "Matrix D: East & Southeast Asia (No Tip)",
            "de" to "Matrix D: Ost- & Südostasien (Kein Trinkgeld)",
            "fr" to "Matrice D : Asie de l'Est et du Sud-Est (Sans pourboire)",
            "es" to "Matriz D: Asia Oriental y Sudeste Asiático (Sin propina)",
            "pt" to "Matriz D: Leste e Sudeste Asiático (Sem gorjeta)",
            "ru" to "Матрица Г: Восточная и Юго-Восточная Азия (Без чаевых)",
            "ja" to "マトリックスD：東アジア・東南アジア（チップ不要）",
            "zh" to "矩阵 D：东亚与东南亚（无需小费）",
            "zh-TW" to "矩陣 D：東亞與東南亞（無需小費）",
            "ar" to "المصفوفة د: شرق وجنوب شرق آسيا (بدون بقشيش)",
            "hi" to "मैट्रिक्स D: पूर्व और दक्षिण पूर्व एशिया (टिप नहीं)",
            "bn" to "ম্যাট্রিক্স D: পূর্ব ও দক্ষিণ-পূর্ব এশিয়া (টিপ নেই)",
            "tr" to "Matris D: Doğu ve Güneydoğu Asya (Bahşiş Yok)",
            "ko" to "매트릭스 D: 동아시아 및 동남아시아 (팁 문화 없음)",
            "it" to "Matrice D: Asia Orientale e Sud-Est Asiatico (Nessuna mancia)",
            "fa" to "ماتریس D: آسیای شرقی و جنوب شرقی (بدون انعام)",
            "nl" to "Matrix D: Oost- & Zuidoost-Azië (Geen fooi)",
            "pl" to "Matryca D: Azja Wschodnia i Południowo-Wschodnia (Bez napiwków)",
            "th" to "เมทริกซ์ D: เอเชียตะวันออกและตะวันออกเฉียงใต้ (ไม่ให้ทิป)",
            "sv" to "Matris D: Öst- och Sydostasien (Ingen dricks)",
            "uk" to "Матриця Г: Східна та Південно-Східна Азія (Без чайових)",
            "cs" to "Matice D: Východní a jihovýchodní Asie (Bez spropitného)",
            "da" to "Matrice D: Øst- og Sydøstasien (Ingen drikkepenge)",
            "fil" to "Matrix D: Silangan at Timog-Silangang Asya (Walang Tip)",
            "vi" to "Ma trận D: Đông Á & Đông Nam Á (Không tiền boa)",
            "nb" to "Matrise D: Øst- og Sørøst-Asia (Ingen tips)",
            "fi" to "Matriisi D: Itä- ja Kaakkois-Aasia (Ei tippiä)",
            "is" to "Fylki D: Austur- og Suðaustur-Asía (Ekkert þjórfé)"
        ),
        "E" to mapOf(
            "en" to "Matrix E: Middle East & North Africa (Baksheesh)",
            "de" to "Matrix E: Naher Osten & Nordafrika (Bakschisch)",
            "fr" to "Matrice E : Moyen-Orient et Afrique du Nord (Bakchich)",
            "es" to "Matriz E: Oriente Medio y Norte de África (Baksheesh)",
            "pt" to "Matriz E: Oriente Médio e Norte da África (Baksheesh)",
            "ru" to "Матрица Д: Ближний Восток и Северная Африка (Бакшиш)",
            "ja" to "マトリックスE：中東・北アフリカ（バクシーシ）",
            "zh" to "矩阵 E：中东与北非（小费习俗）",
            "zh-TW" to "矩陣 E：中東與北非（小費習俗）",
            "ar" to "المصفوفة هـ: الشرق الأوسط وشمال إفريقيا (بقشيش)",
            "hi" to "मैट्रिक्स E: मध्य पूर्व और उत्तरी अफ्रीका (बख्शीश)",
            "bn" to "ম্যাট্রিক্স E: মধ্যপ্রাচ্য ও উত্তর আফ্রিকা (বখশিশ)",
            "tr" to "Matris E: Orta Doğu ve Kuzey Afrika (Bahşiş)",
            "ko" to "매트릭스 E: 중동 및 북아프리카 (바크시시)",
            "it" to "Matrice E: Medio Oriente e Nord Africa (Baksheesh)",
            "fa" to "ماتریس E: خاورمیانه و شمال آفریقا (انعام)",
            "nl" to "Matrix E: Midden-Oosten & Noord-Afrika (Baksjiesj)",
            "pl" to "Matryca E: Bliski Wschód i Afryka Północna (Bakszysz)",
            "th" to "เมทริกซ์ E: ตะวันออกกลางและแอฟริกาเหนือ (บักชีช)",
            "sv" to "Matris E: Mellanöstern och Nordafrika (Bakschisch)",
            "uk" to "Матриця Д: Близький Схід і Північна Африка (Бакшиш)",
            "cs" to "Matice E: Blízký východ a severní Afrika (Bakšiš)",
            "da" to "Matrice E: Mellemøsten og Nordafrika (Baksheesh)",
            "fil" to "Matrix E: Gitnang Silangan at Hilagang Aprika (Baksheesh)",
            "vi" to "Ma trận E: Trung Đông & Bắc Phi (Baksheesh)",
            "nb" to "Matrise E: Midtøsten og Nord-Afrika (Baksheesh)",
            "fi" to "Matriisi E: Lähi-itä ja Pohjois-Afrikka (Baksheesh)",
            "is" to "Fylki E: Mið-Austurlönd og Norður-Afríka (Baksheesh)"
        )
    )

    /**
     * Special currency overrides for custom/newer ISO-4217 currencies across all 28 languages.
     */
    private val CURRENCY_FALLBACK_NAMES: Map<String, Map<String, String>> = mapOf(
        "XOF" to mapOf(
            "en" to "West African CFA Franc", "de" to "Westafrikanischer CFA-Franc",
            "fr" to "Franc CFA (BCEAO)", "es" to "Franco CFA de África Occidental",
            "pt" to "Franco CFA da África Ocidental", "ru" to "Западноафриканский франк",
            "ja" to "西アフリカCFAフラン", "zh" to "西非法郎", "zh-TW" to "西非法郎",
            "ar" to "فرنك سيفا غرب إفريقيا", "hi" to "पश्चिम अफ़्रीकी सीएफ़ए फ़्रैंक",
            "bn" to "পশ্চিম আফ্রিকান সিএফএ ফ্রাঙ্ক", "tr" to "Batı Afrika CFA Frangı",
            "ko" to "서아프리카 CFA 프랑", "it" to "Franco CFA BCEAO",
            "fa" to "فرانک سی‌اف‌ای غرب آفریقا", "nl" to "West-Afrikaanse CFA-frank",
            "pl" to "Frank CFA BCEAO", "th" to "ฟรังก์เซฟาแอฟริกาตะวันตก",
            "sv" to "Västafrikansk CFA-franc", "uk" to "Західноафриканський франк КФА",
            "cs" to "Západoafrický frank CFA", "da" to "Vestafrikansk CFA-franc",
            "fil" to "West African CFA Franc", "vi" to "Franc CFA Tây Phi",
            "nb" to "Vestafrikansk CFA-franc", "fi" to "Länsi-Afrikan CFA-frangi",
            "is" to "Vestur-afrískur CFA-franki"
        ),
        "XAF" to mapOf(
            "en" to "Central African CFA Franc", "de" to "Zentralafrikanischer CFA-Franc",
            "fr" to "Franc CFA (BEAC)", "es" to "Franco CFA de África Central",
            "pt" to "Franco CFA da África Central", "ru" to "Центральноафриканский франк",
            "ja" to "中央アフリカCFAフラン", "zh" to "中非法郎", "zh-TW" to "中非法郎",
            "ar" to "فرنك سيفا وسط إفريقيا", "hi" to "मध्य अफ़्रीकी सीएफ़ए फ़्रैंक",
            "bn" to "মধ্য আফ্রিকান সিএফএ ফ্রাঙ্ক", "tr" to "Orta Afrika CFA Frangı",
            "ko" to "중앙아프리카 CFA 프랑", "it" to "Franco CFA BEAC",
            "fa" to "فرانک سی‌اف‌ای مرکز آفریقا", "nl" to "Centraal-Afrikaanse CFA-frank",
            "pl" to "Frank CFA BEAC", "th" to "ฟรังก์เซฟาแอฟริกากลาง",
            "sv" to "Centralafrikansk CFA-franc", "uk" to "Центральноафриканський франк КФА",
            "cs" to "Středoafrický frank CFA", "da" to "Centralafrikansk CFA-franc",
            "fil" to "Central African CFA Franc", "vi" to "Franc CFA Trung Phi",
            "nb" to "Sentralafrikansk CFA-franc", "fi" to "Keski-Afrikan CFA-frangi",
            "is" to "Mið-afrískur CFA-franki"
        ),
        "XCD" to mapOf(
            "en" to "East Caribbean Dollar", "de" to "Ostkaribischer Dollar",
            "fr" to "Dollar des Caraïbes orientales", "es" to "Dólar del Caribe Oriental",
            "pt" to "Dólar das Caraíbas Orientais", "ru" to "Восточнокарибский доллар",
            "ja" to "東カリブ・ドル", "zh" to "东加勒比元", "zh-TW" to "東加勒比元",
            "ar" to "دولار شرق الكاريبي", "hi" to "पूर्वी कैरेबियाई डॉलर",
            "bn" to "পূর্ব ক্যারিবীয় ডলার", "tr" to "Doğu Karayip Doları",
            "ko" to "동카리브 달러", "it" to "Dollaro dei Caraibi Orientali",
            "fa" to "دلار کارائیب شرقی", "nl" to "Oost-Caribische dollar",
            "pl" to "Dolar wschodniokaraibski", "th" to "ดอลลาร์แคริบเบียนตะวันออก",
            "sv" to "Östkaribisk dollar", "uk" to "Східнокарибський долар",
            "cs" to "Východokaribský dolar", "da" to "Østkaribisk dollar",
            "fil" to "East Caribbean Dollar", "vi" to "Đô la Đông Caribê",
            "nb" to "Østkaribisk dollar", "fi" to "Itä-Karibian dollari",
            "is" to "Austur-karabískur dalur"
        ),
        "ZWG" to mapOf(
            "en" to "Zimbabwe Gold", "de" to "Simbabwe-Gold",
            "fr" to "Or du Zimbabwe", "es" to "Oro de Zimbabue",
            "pt" to "Ouro do Zimbábue", "ru" to "Зимбабвийское золото",
            "ja" to "ジンバブエ・ゴールド", "zh" to "津巴布韦黄金", "zh-TW" to "辛巴威黃金",
            "ar" to "ذهب زيمبابوي", "hi" to "ज़िम्बाब्वे गोल्ड",
            "bn" to "জিম্বাবুয়ে গোল্ড", "tr" to "Zimbabve Altını",
            "ko" to "짐바브웨 골드", "it" to "Oro dello Zimbabwe",
            "fa" to "طلای زیمبابوه", "nl" to "Zimbabwaans goud",
            "pl" to "Złoto Zimbabwe", "th" to "ซิมบับเวโกลด์",
            "sv" to "Zimbabwiskt guld", "uk" to "Зімбабвійське золото",
            "cs" to "Zimbabwské zlato", "da" to "Zimbabwisk guld",
            "fil" to "Zimbabwe Gold", "vi" to "Vàng Zimbabwe",
            "nb" to "Zimbabwisk gull", "fi" to "Zimbabwen kulta",
            "is" to "Simbabve-gull"
        )
    )

    /**
     * Normalizes ISO alpha-2/3 country codes for reliable Java Locale resolution.
     *
     * @param iso Two-letter or three-letter country code (e.g., `"US"`, `"USA"`, `"GBR"`).
     * @return Normalized uppercase ISO alpha-2 code (or the original string if unrecognized).
     */
    fun normalizeCountryIso(iso: String): String {
        return when (iso.uppercase(Locale.US).trim()) {
            "USA" -> "US"
            "GBR", "UK" -> "GB"
            "DEU" -> "DE"
            "FRA" -> "FR"
            "ESP" -> "ES"
            "ITA" -> "IT"
            "JPN" -> "JP"
            "CHN" -> "CN"
            "RUS" -> "RU"
            "IND" -> "IN"
            "BRA" -> "BR"
            "ARE", "UAE" -> "AE"
            "KOR" -> "KR"
            "PRK" -> "KP"
            "CAN" -> "CA"
            "AUS" -> "AU"
            "MEX" -> "MX"
            "ZAF" -> "ZA"
            "EGY" -> "EG"
            "COD", "DRC" -> "CD"
            "COG" -> "CG"
            else -> if (iso.length == 2) iso.uppercase(Locale.US) else iso
        }
    }

    /**
     * Resolves the country name dynamically in the specified language.
     *
     * @param iso Country ISO alpha-2 or alpha-3 code.
     * @param langCode Active canonical language tag (e.g., `"de"`, `"fr"`, `"zh-TW"`, `"fa"`).
     * @param fallbackName Original English/default name to fallback to.
     * @return Localized country name.
     */
    fun getLocalizedCountry(iso: String, langCode: String, fallbackName: String): String {
        val cleanLang = LanguageResolver.normalizeLanguageCode(langCode)
        val targetLocale = LocaleFormatter.getLocale(cleanLang)
        val normalizedIso = normalizeCountryIso(iso)

        try {
            val countryLocale = Locale("", normalizedIso)
            val displayCountry = countryLocale.getDisplayCountry(targetLocale)
            if (displayCountry.isNotBlank() && !displayCountry.equals(normalizedIso, ignoreCase = true)) {
                return displayCountry
            }
        } catch (e: Throwable) {
            // Fallback
        }
        return fallbackName
    }

    /**
     * Resolves the cultural tipping matrix archetype description in the specified language.
     *
     * @param baseMatrix Archetype code ("A", "B", "C", "D", "E") or matrix name.
     * @param langCode Active canonical language tag.
     * @param fallbackMatrixName Original matrix name.
     * @return Localized Matrix Archetype label.
     */
    fun getLocalizedMatrixName(baseMatrix: String, langCode: String, fallbackMatrixName: String = ""): String {
        val cleanLang = LanguageResolver.normalizeLanguageCode(langCode)
        val matrixKey = when {
            baseMatrix.contains("A", ignoreCase = true) -> "A"
            baseMatrix.contains("B", ignoreCase = true) -> "B"
            baseMatrix.contains("C", ignoreCase = true) -> "C"
            baseMatrix.contains("D", ignoreCase = true) -> "D"
            baseMatrix.contains("E", ignoreCase = true) -> "E"
            else -> "A"
        }

        val localized = MATRIX_LOCALIZATIONS[matrixKey]?.get(cleanLang)
            ?: MATRIX_LOCALIZATIONS[matrixKey]?.get("en")

        return localized ?: fallbackMatrixName.ifBlank { "Matrix $matrixKey" }
    }

    /**
     * Resolves the currency display name dynamically in the specified language.
     *
     * @param currency The [CurrencyOption] instance.
     * @param langCode Active canonical language tag.
     * @return Localized currency name.
     */
    fun getLocalizedCurrencyLabel(currency: CurrencyOption, langCode: String): String {
        val cleanLang = LanguageResolver.normalizeLanguageCode(langCode)
        val targetLocale = LocaleFormatter.getLocale(cleanLang)

        CURRENCY_FALLBACK_NAMES[currency.code]?.get(cleanLang)?.let {
            return it
        }

        try {
            val javaCurrency = Currency.getInstance(currency.code)
            val displayName = javaCurrency.getDisplayName(targetLocale)
            if (displayName.isNotBlank() && !displayName.equals(currency.code, ignoreCase = true)) {
                return displayName.replaceFirstChar {
                    if (it.isLowerCase()) it.titlecase(targetLocale) else it.toString()
                }
            }
        } catch (e: Throwable) {
            // Non-standard currency or older JVM fallback
        }

        return currency.label
    }

    /**
     * Resolves the localized countdown notification pill message for unlocking Global Explorer across all 28 languages.
     *
     * @param remainingTaps Number of taps left (1 to 4).
     * @param langCode Active canonical language tag.
     * @return Localized notification message.
     */
    fun getUnlockCountdownText(remainingTaps: Int, langCode: String): String {
        val cleanLang = LanguageResolver.normalizeLanguageCode(langCode)
        return when (cleanLang) {
            "de" -> if (remainingTaps == 1) "Noch 1 Tipp, um den Global Explorer freizuschalten" else "Noch $remainingTaps Tipps, um den Global Explorer freizuschalten"
            "es" -> if (remainingTaps == 1) "Falta 1 toque para desbloquear el Explorador Global" else "Faltan $remainingTaps toques para desbloquear el Explorador Global"
            "fr" -> if (remainingTaps == 1) "Encore 1 appui pour déverrouiller l'Explorateur Global" else "Encore $remainingTaps appuis pour déverrouiller l'Explorateur Global"
            "pt" -> if (remainingTaps == 1) "Mais 1 toque para desbloquear o Explorador Global" else "Mais $remainingTaps toques para desbloquear o Explorador Global"
            "ru" -> when {
                remainingTaps == 1 -> "Осталось 1 нажатие для разблокировки Global Explorer"
                remainingTaps in 2..4 -> "Осталось $remainingTaps нажатия для разблокировки Global Explorer"
                else -> "Осталось $remainingTaps нажатий для разблокировки Global Explorer"
            }
            "zh" -> "还需轻触 $remainingTaps 次以解锁全球探索器"
            "zh-TW" -> "還需輕觸 $remainingTaps 次以解鎖全球探索器"
            "ja" -> "グローバルエクスプローラー解除まであと $remainingTaps 回タップ"
            "ar" -> if (remainingTaps == 1) "تبقّت نقرة واحدة لفتح المستكشف العالمي" else "تبقّت $remainingTaps نقرات لفتح المستكشف العالمي"
            "hi" -> if (remainingTaps == 1) "ग्लोबल एक्सप्लोरर अनलॉक करने के लिए 1 बार टैप करें" else "ग्लोबल एक्सप्लोरर अनलॉक करने के लिए $remainingTaps बार टैप करें"
            "bn" -> if (remainingTaps == 1) "গ্লোবাল এক্সপ্লোরার আনলক করতে আর ১ বার ট্যাপ করুন" else "গ্লোবাল এক্সপ্লোরার আনলক করতে আর $remainingTaps বার ট্যাপ করুন"
            "tr" -> if (remainingTaps == 1) "Global Explorer kilidini açmak için 1 dokunuş kaldı" else "Global Explorer kilidini açmak için $remainingTaps dokunuş kaldı"
            "ko" -> "글로벌 익스플로러 잠금 해제까지 ${remainingTaps}회 탭 남았습니다"
            "it" -> if (remainingTaps == 1) "1 tocco per sbloccare Global Explorer" else "$remainingTaps tocchi per sbloccare Global Explorer"
            "fa" -> if (remainingTaps == 1) "۱ ضربه دیگر تا باز شدن کاوشگر جهانی" else "$remainingTaps ضربه دیگر تا باز شدن کاوشگر جهانی"
            "nl" -> if (remainingTaps == 1) "Nog 1 tik om Global Explorer te ontgrendelen" else "Nog $remainingTaps tikken om Global Explorer te ontgrendelen"
            "pl" -> if (remainingTaps == 1) "Jeszcze 1 dotknięcie, aby odblokować Global Explorer" else "Jeszcze $remainingTaps dotknięcia, aby odblokować Global Explorer"
            "th" -> "แตะอีก $remainingTaps ครั้งเพื่อปลดล็อก Global Explorer"
            "sv" -> if (remainingTaps == 1) "1 tryck kvar för att låsa upp Global Explorer" else "$remainingTaps tryck kvar för att låsa upp Global Explorer"
            "uk" -> when {
                remainingTaps == 1 -> "Залишилося 1 натискання, щоб відкрити Global Explorer"
                remainingTaps in 2..4 -> "Залишилося $remainingTaps натискання, щоб відкрити Global Explorer"
                else -> "Залишилося $remainingTaps натискань, щоб відкрити Global Explorer"
            }
            "cs" -> if (remainingTaps == 1) "Zbývá 1 klepnutí k odemknutí Global Explorer" else "Zbývají $remainingTaps klepnutí k odemknutí Global Explorer"
            "da" -> if (remainingTaps == 1) "1 tryk tilbage for at låse Global Explorer op" else "$remainingTaps tryk tilbage for at låse Global Explorer op"
            "fil" -> if (remainingTaps == 1) "1 tap na lang para mabuksan ang Global Explorer" else "$remainingTaps tap para mabuksan ang Global Explorer"
            "vi" -> "Còn $remainingTaps lần chạm để mở khóa Global Explorer"
            "nb" -> if (remainingTaps == 1) "1 trykk igjen for å låse opp Global Explorer" else "$remainingTaps trykk igjen for å låse opp Global Explorer"
            "fi" -> if (remainingTaps == 1) "1 napautus jäljellä Global Explorerin avaamiseen" else "$remainingTaps napautusta jäljellä Global Explorerin avaamiseen"
            "is" -> if (remainingTaps == 1) "1 snerting eftir til að opna Global Explorer" else "$remainingTaps snertingar eftir til að opna Global Explorer"
            else -> if (remainingTaps == 1) "1 tap to unlock Global Explorer" else "$remainingTaps taps to unlock Global Explorer"
        }
    }

    /**
     * Resolves the localized celebration notification pill message when Global Explorer is unlocked across all 28 languages.
     *
     * @param langCode Active canonical language tag.
     * @return Localized celebration message.
     */
    fun getUnlockSuccessText(langCode: String): String {
        val cleanLang = LanguageResolver.normalizeLanguageCode(langCode)
        return when (cleanLang) {
            "de" -> "🎉 Geheimnis entdeckt! Globaler Länderauswähler freigeschaltet"
            "es" -> "🎉 ¡Secreto descubierto! Selector global de países desbloqueado"
            "fr" -> "🎉 Secret découvert ! Sélecteur global de pays déverrouillé"
            "pt" -> "🎉 Segredo descoberto! Seletor global de países desbloqueado"
            "ru" -> "🎉 Секрет раскрыт! Глобальный выбор стран разблокирован"
            "zh" -> "🎉 发现隐藏功能！全球国家选择器已解锁"
            "zh-TW" -> "🎉 發現隱藏功能！全球國家選擇器已解鎖"
            "ja" -> "🎉 シークレット発見！グローバル国セレクターが解除されました"
            "ar" -> "🎉 تم اكتشاف السر! تم فتح محدد البلدان العالمي"
            "hi" -> "🎉 गुप्त फीचर खुला! वैश्विक देश चयनकर्ता अनलॉक हो गया"
            "bn" -> "🎉 গোপন রহস্য উন্মোচিত! গ্লোবাল দেশ নির্বাচক আনলক হয়েছে"
            "tr" -> "🎉 Sır keşfedildi! Küresel Ülke Seçici açıldı"
            "ko" -> "🎉 비밀 기능 발견! 글로벌 국가 선택기가 잠금 해제되었습니다"
            "it" -> "🎉 Segreto scoperto! Selettore globale dei paesi sbloccato"
            "fa" -> "🎉 راز کشف شد! انتخابگر جهانی کشورها باز شد"
            "nl" -> "🎉 Geheim ontdekt! Wereldwijde landenkiezer ontgrendeld"
            "pl" -> "🎉 Odkryto sekret! Globalny wybór krajów odblokowany"
            "th" -> "🎉 ค้นพบความลับ! ปลดล็อกตัวเลือกประเทศทั่วโลกแล้ว"
            "sv" -> "🎉 Hemlighet upptäckt! Global landsväljare upplåst"
            "uk" -> "🎉 Секрет розкрито! Глобальний вибір країн розблоковано"
            "cs" -> "🎉 Tajemství odhaleno! Globální výběr zemí odemčen"
            "da" -> "🎉 Hemmelighed opdaget! Global landevælger låst op"
            "fil" -> "🎉 Natuklasan ang sikreto! Nabuksan ang Global Country Selector"
            "vi" -> "🎉 Đã khám phá bí mật! Đã mở khóa Bộ chọn Quốc gia Toàn cầu"
            "nb" -> "🎉 Hemmelighet oppdaget! Global landvelger låst opp"
            "fi" -> "🎉 Salaisuus paljastettu! Maailmanlaajuinen maavalitsin avattu"
            "is" -> "🎉 Leyndarmál uppgötvað! Alþjóðlegur landaveljari opnaður"
            else -> "🎉 Secret Discovered! Global Country Selector Unlocked"
        }
    }
}

/**
 * Extension helper on [CountryTippingData] to retrieve the country name in the active language.
 *
 * @param languageCode Active canonical language tag (e.g. `"en"`, `"de"`, `"zh-TW"`, `"fa"`).
 * @return Localized country name string.
 */
fun CountryTippingData.getLocalizedCountry(languageCode: String): String {
    return GlobalExplorerLocalization.getLocalizedCountry(iso, languageCode, country)
}

/**
 * Extension helper on [CountryTippingData] to retrieve the cultural matrix description in the active language.
 *
 * @param languageCode Active canonical language tag.
 * @return Localized cultural matrix description string.
 */
fun CountryTippingData.getLocalizedMatrixName(languageCode: String): String {
    return GlobalExplorerLocalization.getLocalizedMatrixName(baseMatrix, languageCode, matrixName)
}

/**
 * Extension helper on [CurrencyOption] to retrieve the currency label in the active language.
 *
 * @param languageCode Active canonical language tag.
 * @return Localized currency display label.
 */
fun CurrencyOption.getLocalizedLabel(languageCode: String): String {
    return GlobalExplorerLocalization.getLocalizedCurrencyLabel(this, languageCode)
}
