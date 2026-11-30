package com.example.i18n

/**
 * Curated localized display names for all 28 supported languages across every supported UI language.
 *
 * Ensures that the Select Language list renders and sorts alphabetically in the user's currently
 * selected language with consistent script and variant clarity (such as Simplified vs. Traditional
 * Chinese, Iranian Persian/Farsi, Norwegian Bokmål, and Filipino/Tagalog) across all Android API
 * levels.
 */
internal object LanguageDisplayNames {

    private val DISPLAY_NAMES: Map<String, Map<String, String>> = mapOf(
        "en" to mapOf(
            "en" to "English", "ar" to "Arabic", "bn" to "Bengali",
            "zh" to "Chinese (Simplified)", "zh-TW" to "Chinese (Traditional)",
            "cs" to "Czech", "da" to "Danish", "nl" to "Dutch",
            "fil" to "Filipino (Tagalog)", "fi" to "Finnish", "fr" to "French",
            "de" to "German", "hi" to "Hindi", "is" to "Icelandic",
            "it" to "Italian", "ja" to "Japanese", "ko" to "Korean",
            "nb" to "Norwegian", "fa" to "Persian (Farsi)", "pl" to "Polish",
            "pt" to "Portuguese", "ru" to "Russian", "es" to "Spanish",
            "sv" to "Swedish", "th" to "Thai", "tr" to "Turkish",
            "uk" to "Ukrainian", "vi" to "Vietnamese"
        ),
        "ar" to mapOf(
            "en" to "الإنجليزية", "ar" to "العربية", "bn" to "البنغالية",
            "zh" to "الصينية (المبسطة)", "zh-TW" to "الصينية (التقليدية)",
            "cs" to "التشيكية", "da" to "الدنماركية", "nl" to "الهولندية",
            "fil" to "الفلبينية (التاغالوغ)", "fi" to "الفنلندية", "fr" to "الفرنسية",
            "de" to "الألمانية", "hi" to "الهندية", "is" to "الأيسلندية",
            "it" to "الإيطالية", "ja" to "اليابانية", "ko" to "الكورية",
            "nb" to "النرويجية", "fa" to "الفارسية (الإيرانية)", "pl" to "البولندية",
            "pt" to "البرتغالية", "ru" to "الروسية", "es" to "الإسبانية",
            "sv" to "السويدية", "th" to "التايلاندية", "tr" to "التركية",
            "uk" to "الأوكرانية", "vi" to "الفيتنامية"
        ),
        "bn" to mapOf(
            "en" to "ইংরেজি", "ar" to "আরবি", "bn" to "বাংলা",
            "zh" to "চীনা (সরলীকৃত)", "zh-TW" to "চীনা (ঐতিহ্যবাহী)",
            "cs" to "চেক", "da" to "ড্যানিশ", "nl" to "ডাচ",
            "fil" to "ফিলিপিনো (তাগালগ)", "fi" to "ফিনিশ", "fr" to "ফরাসি",
            "de" to "জার্মান", "hi" to "হিন্দি", "is" to "আইসল্যান্ডিক",
            "it" to "ইতালীয়", "ja" to "জাপানি", "ko" to "কোরিয়ান",
            "nb" to "নরওয়েজিয়ান", "fa" to "ফারসি (ইরানি)", "pl" to "পোলিশ",
            "pt" to "পর্তুগিজ", "ru" to "রুশ", "es" to "স্প্যানিশ",
            "sv" to "সুইডিশ", "th" to "থাই", "tr" to "তুর্কি",
            "uk" to "ইউক্রেনীয়", "vi" to "ভিয়েতনামী"
        ),
        "zh" to mapOf(
            "en" to "英语", "ar" to "阿拉伯语", "bn" to "孟加拉语",
            "zh" to "中文（简体）", "zh-TW" to "中文（繁体）",
            "cs" to "捷克语", "da" to "丹麦语", "nl" to "荷兰语",
            "fil" to "菲律宾语（他加禄语）", "fi" to "芬兰语", "fr" to "法语",
            "de" to "德语", "hi" to "印地语", "is" to "冰岛语",
            "it" to "意大利语", "ja" to "日语", "ko" to "韩语",
            "nb" to "挪威语", "fa" to "波斯语（伊朗）", "pl" to "波兰语",
            "pt" to "葡萄牙语", "ru" to "俄语", "es" to "西班牙语",
            "sv" to "瑞典语", "th" to "泰语", "tr" to "土耳其语",
            "uk" to "乌克兰语", "vi" to "越南语"
        ),
        "zh-TW" to mapOf(
            "en" to "英語", "ar" to "阿拉伯語", "bn" to "孟加拉語",
            "zh" to "中文（簡體）", "zh-TW" to "中文（繁體）",
            "cs" to "捷克語", "da" to "丹麥語", "nl" to "荷蘭語",
            "fil" to "菲律賓語（他加祿語）", "fi" to "芬蘭語", "fr" to "法語",
            "de" to "德語", "hi" to "印地語", "is" to "冰島語",
            "it" to "義大利語", "ja" to "日語", "ko" to "韓語",
            "nb" to "挪威語", "fa" to "波斯語（伊朗）", "pl" to "波蘭語",
            "pt" to "葡萄牙語", "ru" to "俄語", "es" to "西班牙語",
            "sv" to "瑞典語", "th" to "泰語", "tr" to "土耳其語",
            "uk" to "烏克蘭語", "vi" to "越南語"
        ),
        "cs" to mapOf(
            "en" to "Angličtina", "ar" to "Arabština", "bn" to "Bengálština",
            "zh" to "Čínština (zjednodušená)", "zh-TW" to "Čínština (tradiční)",
            "cs" to "Čeština", "da" to "Dánština", "nl" to "Nizozemština",
            "fil" to "Filipínština (tagalog)", "fi" to "Finština", "fr" to "Francouzština",
            "de" to "Němčina", "hi" to "Hindština", "is" to "Islandština",
            "it" to "Italština", "ja" to "Japonština", "ko" to "Korejština",
            "nb" to "Norština", "fa" to "Perština (fársí)", "pl" to "Polština",
            "pt" to "Portugalština", "ru" to "Ruština", "es" to "Španělština",
            "sv" to "Švédština", "th" to "Thajština", "tr" to "Turečtina",
            "uk" to "Ukrajinština", "vi" to "Vietnamština"
        ),
        "da" to mapOf(
            "en" to "Engelsk", "ar" to "Arabisk", "bn" to "Bengalsk",
            "zh" to "Kinesisk (forenklet)", "zh-TW" to "Kinesisk (traditionelt)",
            "cs" to "Tjekkisk", "da" to "Dansk", "nl" to "Nederlandsk",
            "fil" to "Filippinsk (tagalog)", "fi" to "Finsk", "fr" to "Fransk",
            "de" to "Tysk", "hi" to "Hindi", "is" to "Islandsk",
            "it" to "Italiensk", "ja" to "Japansk", "ko" to "Koreansk",
            "nb" to "Norsk", "fa" to "Persisk (farsi)", "pl" to "Polsk",
            "pt" to "Portugisisk", "ru" to "Russisk", "es" to "Spansk",
            "sv" to "Svensk", "th" to "Thailandsk", "tr" to "Tyrkisk",
            "uk" to "Ukrainsk", "vi" to "Vietnamesisk"
        ),
        "nl" to mapOf(
            "en" to "Engels", "ar" to "Arabisch", "bn" to "Bengaals",
            "zh" to "Chinees (vereenvoudigd)", "zh-TW" to "Chinees (traditioneel)",
            "cs" to "Tsjechisch", "da" to "Deens", "nl" to "Nederlands",
            "fil" to "Filipijns (Tagalog)", "fi" to "Fins", "fr" to "Frans",
            "de" to "Duits", "hi" to "Hindi", "is" to "IJslands",
            "it" to "Italiaans", "ja" to "Japans", "ko" to "Koreaans",
            "nb" to "Noors", "fa" to "Perzisch (Farsi)", "pl" to "Pools",
            "pt" to "Portugees", "ru" to "Russisch", "es" to "Spaans",
            "sv" to "Zweeds", "th" to "Thais", "tr" to "Turks",
            "uk" to "Oekraïens", "vi" to "Vietnamees"
        ),
        "fil" to mapOf(
            "en" to "Ingles", "ar" to "Arabe", "bn" to "Bengali",
            "zh" to "Tsino (Pinasimple)", "zh-TW" to "Tsino (Tradisyonal)",
            "cs" to "Czech", "da" to "Danish", "nl" to "Dutch",
            "fil" to "Filipino (Tagalog)", "fi" to "Finnish", "fr" to "Pranses",
            "de" to "Aleman", "hi" to "Hindi", "is" to "Icelandic",
            "it" to "Italyano", "ja" to "Hapon", "ko" to "Koreano",
            "nb" to "Norwegian", "fa" to "Persyano (Farsi)", "pl" to "Polish",
            "pt" to "Portuges", "ru" to "Ruso", "es" to "Espanyol",
            "sv" to "Swedish", "th" to "Thai", "tr" to "Turko",
            "uk" to "Ukrainian", "vi" to "Vietnamese"
        ),
        "fi" to mapOf(
            "en" to "Englanti", "ar" to "Arabia", "bn" to "Bengali",
            "zh" to "Kiina (yksinkertaistettu)", "zh-TW" to "Kiina (perinteinen)",
            "cs" to "Tšekki", "da" to "Tanska", "nl" to "Hollanti",
            "fil" to "Filipino (tagalog)", "fi" to "Suomi", "fr" to "Ranska",
            "de" to "Saksa", "hi" to "Hindi", "is" to "Islanti",
            "it" to "Italia", "ja" to "Japani", "ko" to "Korea",
            "nb" to "Norja", "fa" to "Persia (farsi)", "pl" to "Puola",
            "pt" to "Portugali", "ru" to "Venäjä", "es" to "Espanja",
            "sv" to "Ruotsi", "th" to "Thai", "tr" to "Turkki",
            "uk" to "Ukraina", "vi" to "Vietnam"
        ),
        "fr" to mapOf(
            "en" to "Anglais", "ar" to "Arabe", "bn" to "Bengali",
            "zh" to "Chinois (simplifié)", "zh-TW" to "Chinois (traditionnel)",
            "cs" to "Tchèque", "da" to "Danois", "nl" to "Néerlandais",
            "fil" to "Filipino (tagalog)", "fi" to "Finnois", "fr" to "Français",
            "de" to "Allemand", "hi" to "Hindi", "is" to "Islandais",
            "it" to "Italien", "ja" to "Japonais", "ko" to "Coréen",
            "nb" to "Norvégien", "fa" to "Persan (farsi)", "pl" to "Polonais",
            "pt" to "Portugais", "ru" to "Russe", "es" to "Espagnol",
            "sv" to "Suédois", "th" to "Thaï", "tr" to "Turc",
            "uk" to "Ukrainien", "vi" to "Vietnamien"
        ),
        "de" to mapOf(
            "en" to "Englisch", "ar" to "Arabisch", "bn" to "Bengalisch",
            "zh" to "Chinesisch (Vereinfacht)", "zh-TW" to "Chinesisch (Traditionell)",
            "cs" to "Tschechisch", "da" to "Dänisch", "nl" to "Niederländisch",
            "fil" to "Filipino (Tagalog)", "fi" to "Finnisch", "fr" to "Französisch",
            "de" to "Deutsch", "hi" to "Hindi", "is" to "Isländisch",
            "it" to "Italienisch", "ja" to "Japanisch", "ko" to "Koreanisch",
            "nb" to "Norwegisch", "fa" to "Persisch (Farsi)", "pl" to "Polnisch",
            "pt" to "Portugiesisch", "ru" to "Russisch", "es" to "Spanisch",
            "sv" to "Schwedisch", "th" to "Thailändisch", "tr" to "Türkisch",
            "uk" to "Ukrainisch", "vi" to "Vietnamesisch"
        ),
        "hi" to mapOf(
            "en" to "अंग्रेज़ी", "ar" to "अरबी", "bn" to "बंगाली",
            "zh" to "चीनी (सरलीकृत)", "zh-TW" to "चीनी (पारंपरिक)",
            "cs" to "चेक", "da" to "डेनिश", "nl" to "डच",
            "fil" to "फ़िलिपीनो (तागालोग)", "fi" to "फ़िनिश", "fr" to "फ़्रेंच",
            "de" to "जर्मन", "hi" to "हिन्दी", "is" to "आइसलैंडिक",
            "it" to "इतालवी", "ja" to "जापानी", "ko" to "कोरियाई",
            "nb" to "नॉर्वेजियाई", "fa" to "फ़ारसी (ईरानी)", "pl" to "पोलिश",
            "pt" to "पुर्तगाली", "ru" to "रूसी", "es" to "स्पेनिश",
            "sv" to "स्वीडिश", "th" to "थाई", "tr" to "तुर्की",
            "uk" to "यूक्रेनी", "vi" to "वियतनामी"
        ),
        "is" to mapOf(
            "en" to "Enska", "ar" to "Arabíska", "bn" to "Bengalska",
            "zh" to "Kínverska (einfölduð)", "zh-TW" to "Kínverska (hefðbundin)",
            "cs" to "Tékkneska", "da" to "Danska", "nl" to "Hollenska",
            "fil" to "Filippseyska (tagalog)", "fi" to "Finnska", "fr" to "Franska",
            "de" to "Þýska", "hi" to "Hindí", "is" to "Íslenska",
            "it" to "Ítalska", "ja" to "Japanska", "ko" to "Kóreska",
            "nb" to "Norska", "fa" to "Persneska (farsí)", "pl" to "Pólska",
            "pt" to "Portúgalska", "ru" to "Rússneska", "es" to "Spænska",
            "sv" to "Sænska", "th" to "Taílenska", "tr" to "Tyrkneska",
            "uk" to "Úkraínska", "vi" to "Víetnamska"
        ),
        "it" to mapOf(
            "en" to "Inglese", "ar" to "Arabo", "bn" to "Bengalese",
            "zh" to "Cinese (semplificato)", "zh-TW" to "Cinese (tradizionale)",
            "cs" to "Ceco", "da" to "Danese", "nl" to "Olandese",
            "fil" to "Filippino (tagalog)", "fi" to "Finlandese", "fr" to "Francese",
            "de" to "Tedesco", "hi" to "Hindi", "is" to "Islandese",
            "it" to "Italiano", "ja" to "Giapponese", "ko" to "Coreano",
            "nb" to "Norvegese", "fa" to "Persiano (farsi)", "pl" to "Polacco",
            "pt" to "Portoghese", "ru" to "Russo", "es" to "Spagnolo",
            "sv" to "Svedese", "th" to "Thailandese", "tr" to "Turco",
            "uk" to "Ucraino", "vi" to "Vietnamita"
        ),
        "ja" to mapOf(
            "en" to "英語", "ar" to "アラビア語", "bn" to "ベンガル語",
            "zh" to "中国語（簡体字）", "zh-TW" to "中国語（繁体字）",
            "cs" to "チェコ語", "da" to "デンマーク語", "nl" to "オランダ語",
            "fil" to "フィリピン語（タガログ語）", "fi" to "フィンランド語", "fr" to "フランス語",
            "de" to "ドイツ語", "hi" to "ヒンディー語", "is" to "アイスランド語",
            "it" to "イタリア語", "ja" to "日本語", "ko" to "韓国語",
            "nb" to "ノルウェー語", "fa" to "ペルシア語（ファルシ語）", "pl" to "ポーランド語",
            "pt" to "ポルトガル語", "ru" to "ロシア語", "es" to "スペイン語",
            "sv" to "スウェーデン語", "th" to "タイ語", "tr" to "トルコ語",
            "uk" to "ウクライナ語", "vi" to "ベトナム語"
        ),
        "ko" to mapOf(
            "en" to "영어", "ar" to "아랍어", "bn" to "벵골어",
            "zh" to "중국어 (간체)", "zh-TW" to "중국어 (번체)",
            "cs" to "체코어", "da" to "덴마크어", "nl" to "네덜란드어",
            "fil" to "필리핀어 (타갈로그어)", "fi" to "핀란드어", "fr" to "프랑스어",
            "de" to "독일어", "hi" to "힌디어", "is" to "아이슬란드어",
            "it" to "이탈리아어", "ja" to "일본어", "ko" to "한국어",
            "nb" to "노르웨이어", "fa" to "페르시아어 (이란어)", "pl" to "폴란드어",
            "pt" to "포르투갈어", "ru" to "러시아어", "es" to "스페인어",
            "sv" to "스웨덴어", "th" to "태국어", "tr" to "터키어",
            "uk" to "우크라이나어", "vi" to "베트남어"
        ),
        "nb" to mapOf(
            "en" to "Engelsk", "ar" to "Arabisk", "bn" to "Bengali",
            "zh" to "Kinesisk (forenklet)", "zh-TW" to "Kinesisk (tradisjonell)",
            "cs" to "Tsjekkisk", "da" to "Dansk", "nl" to "Nederlandsk",
            "fil" to "Filippinsk (tagalog)", "fi" to "Finsk", "fr" to "Fransk",
            "de" to "Tysk", "hi" to "Hindi", "is" to "Islandsk",
            "it" to "Italiensk", "ja" to "Japansk", "ko" to "Koreansk",
            "nb" to "Norsk", "fa" to "Persisk (farsi)", "pl" to "Polsk",
            "pt" to "Portugisisk", "ru" to "Russisk", "es" to "Spansk",
            "sv" to "Svensk", "th" to "Thai", "tr" to "Tyrkisk",
            "uk" to "Ukrainsk", "vi" to "Vietnamesisk"
        ),
        "fa" to mapOf(
            "en" to "انگلیسی", "ar" to "عربی", "bn" to "بنگالی",
            "zh" to "چینی (ساده‌شده)", "zh-TW" to "چینی (سنتی)",
            "cs" to "چکی", "da" to "دانمارکی", "nl" to "هلندی",
            "fil" to "فیلیپینی (تاگالوگ)", "fi" to "فنلاندی", "fr" to "فرانسوی",
            "de" to "آلمانی", "hi" to "هندی", "is" to "ایسلندی",
            "it" to "ایتالیایی", "ja" to "ژاپنی", "ko" to "کره‌ای",
            "nb" to "نروژی", "fa" to "فارسی (ایران)", "pl" to "لهستانی",
            "pt" to "پرتغالی", "ru" to "روسی", "es" to "اسپانیایی",
            "sv" to "سوئدی", "th" to "تایلندی", "tr" to "ترکی استانبولی",
            "uk" to "اوکراینی", "vi" to "ویتنامی"
        ),
        "pl" to mapOf(
            "en" to "Angielski", "ar" to "Arabski", "bn" to "Bengalski",
            "zh" to "Chiński (uproszczony)", "zh-TW" to "Chiński (tradycyjny)",
            "cs" to "Czeski", "da" to "Duński", "nl" to "Niderlandzki",
            "fil" to "Filipiński (tagalog)", "fi" to "Fiński", "fr" to "Francuski",
            "de" to "Niemiecki", "hi" to "Hindi", "is" to "Islandzki",
            "it" to "Włoski", "ja" to "Japoński", "ko" to "Koreański",
            "nb" to "Norweski", "fa" to "Perski (farsi)", "pl" to "Polski",
            "pt" to "Portugalski", "ru" to "Rosyjski", "es" to "Hiszpański",
            "sv" to "Szwedzki", "th" to "Tajski", "tr" to "Turecki",
            "uk" to "Ukraiński", "vi" to "Wietnamski"
        ),
        "pt" to mapOf(
            "en" to "Inglês", "ar" to "Árabe", "bn" to "Bengali",
            "zh" to "Chinês (simplificado)", "zh-TW" to "Chinês (tradicional)",
            "cs" to "Tcheco", "da" to "Dinamarquês", "nl" to "Holandês",
            "fil" to "Filipino (tagalo)", "fi" to "Finlandês", "fr" to "Francês",
            "de" to "Alemão", "hi" to "Hindi", "is" to "Islandês",
            "it" to "Italiano", "ja" to "Japonês", "ko" to "Coreano",
            "nb" to "Norueguês", "fa" to "Persa (farsi)", "pl" to "Polonês",
            "pt" to "Português", "ru" to "Russo", "es" to "Espanhol",
            "sv" to "Sueco", "th" to "Tailandês", "tr" to "Turco",
            "uk" to "Ucraniano", "vi" to "Vietnamita"
        ),
        "ru" to mapOf(
            "en" to "Английский", "ar" to "Арабский", "bn" to "Бенгальский",
            "zh" to "Китайский (упрощённый)", "zh-TW" to "Китайский (традиционный)",
            "cs" to "Чешский", "da" to "Датский", "nl" to "Нидерландский",
            "fil" to "Филиппинский (тагальский)", "fi" to "Финский", "fr" to "Французский",
            "de" to "Немецкий", "hi" to "Хинди", "is" to "Исландский",
            "it" to "Итальянский", "ja" to "Японский", "ko" to "Корейский",
            "nb" to "Норвежский", "fa" to "Персидский (фарси)", "pl" to "Польский",
            "pt" to "Португальский", "ru" to "Русский", "es" to "Испанский",
            "sv" to "Шведский", "th" to "Тайский", "tr" to "Турецкий",
            "uk" to "Украинский", "vi" to "Вьетнамский"
        ),
        "es" to mapOf(
            "en" to "Inglés", "ar" to "Árabe", "bn" to "Bengalí",
            "zh" to "Chino (simplificado)", "zh-TW" to "Chino (tradicional)",
            "cs" to "Checo", "da" to "Danés", "nl" to "Neerlandés",
            "fil" to "Filipino (tagalo)", "fi" to "Finés", "fr" to "Francés",
            "de" to "Alemán", "hi" to "Hindi", "is" to "Islandés",
            "it" to "Italiano", "ja" to "Japonés", "ko" to "Coreano",
            "nb" to "Noruego", "fa" to "Persa (farsi)", "pl" to "Polaco",
            "pt" to "Portugués", "ru" to "Ruso", "es" to "Español",
            "sv" to "Sueco", "th" to "Tailandés", "tr" to "Turco",
            "uk" to "Ucraniano", "vi" to "Vietnamita"
        ),
        "sv" to mapOf(
            "en" to "Engelska", "ar" to "Arabiska", "bn" to "Bengaliska",
            "zh" to "Kinesiska (förenklad)", "zh-TW" to "Kinesiska (traditionell)",
            "cs" to "Tjeckiska", "da" to "Danska", "nl" to "Nederländska",
            "fil" to "Filippinska (tagalog)", "fi" to "Finska", "fr" to "Franska",
            "de" to "Tyska", "hi" to "Hindi", "is" to "Isländska",
            "it" to "Italienska", "ja" to "Japanska", "ko" to "Koreanska",
            "nb" to "Norska", "fa" to "Persiska (farsi)", "pl" to "Polska",
            "pt" to "Portugisiska", "ru" to "Ryska", "es" to "Spanska",
            "sv" to "Svenska", "th" to "Thailändska", "tr" to "Turkiska",
            "uk" to "Ukrainska", "vi" to "Vietnamesiska"
        ),
        "th" to mapOf(
            "en" to "อังกฤษ", "ar" to "อาหรับ", "bn" to "เบงกาลี",
            "zh" to "จีน (ตัวย่อ)", "zh-TW" to "จีน (ตัวเต็ม)",
            "cs" to "เช็ก", "da" to "เดนมาร์ก", "nl" to "ดัตช์",
            "fil" to "ฟิลิปปินส์ (ตากาล็อก)", "fi" to "ฟินแลนด์", "fr" to "ฝรั่งเศส",
            "de" to "เยอรมัน", "hi" to "ฮินดี", "is" to "ไอซ์แลนด์",
            "it" to "อิตาลี", "ja" to "ญี่ปุ่น", "ko" to "เกาหลี",
            "nb" to "นอร์เวย์", "fa" to "เปอร์เซีย (ฟาร์ซี)", "pl" to "โปแลนด์",
            "pt" to "โปรตุเกส", "ru" to "รัสเซีย", "es" to "สเปน",
            "sv" to "สวีเดน", "th" to "ไทย", "tr" to "ตุรกี",
            "uk" to "ยูเครน", "vi" to "เวียดนาม"
        ),
        "tr" to mapOf(
            "en" to "İngilizce", "ar" to "Arapça", "bn" to "Bengalce",
            "zh" to "Çince (Basitleştirilmiş)", "zh-TW" to "Çince (Geleneksel)",
            "cs" to "Çekçe", "da" to "Danca", "nl" to "Felemenkçe",
            "fil" to "Filipince (Tagalog)", "fi" to "Fince", "fr" to "Fransızca",
            "de" to "Almanca", "hi" to "Hintçe", "is" to "İzlandaca",
            "it" to "İtalyanca", "ja" to "Japonca", "ko" to "Korece",
            "nb" to "Norveççe", "fa" to "Farsça (İran)", "pl" to "Lehçe",
            "pt" to "Portekizce", "ru" to "Rusça", "es" to "İspanyolca",
            "sv" to "İsveççe", "th" to "Tayca", "tr" to "Türkçe",
            "uk" to "Ukraynaca", "vi" to "Vietnamca"
        ),
        "uk" to mapOf(
            "en" to "Англійська", "ar" to "Арабська", "bn" to "Бенгальська",
            "zh" to "Китайська (спрощена)", "zh-TW" to "Китайська (традиційна)",
            "cs" to "Чеська", "da" to "Данська", "nl" to "Нідерландська",
            "fil" to "Філіппінська (тагальська)", "fi" to "Фінська", "fr" to "Французька",
            "de" to "Німецька", "hi" to "Гінді", "is" to "Ісландська",
            "it" to "Італійська", "ja" to "Японська", "ko" to "Корейська",
            "nb" to "Норвезька", "fa" to "Перська (фарсі)", "pl" to "Польська",
            "pt" to "Португальська", "ru" to "Російська", "es" to "Іспанська",
            "sv" to "Шведська", "th" to "Тайська", "tr" to "Турецька",
            "uk" to "Українська", "vi" to "В'єтнамська"
        ),
        "vi" to mapOf(
            "en" to "Tiếng Anh", "ar" to "Tiếng Ả Rập", "bn" to "Tiếng Bengal",
            "zh" to "Tiếng Trung (Giản thể)", "zh-TW" to "Tiếng Trung (Phồn thể)",
            "cs" to "Tiếng Séc", "da" to "Tiếng Đan Mạch", "nl" to "Tiếng Hà Lan",
            "fil" to "Tiếng Philippines (Tagalog)", "fi" to "Tiếng Phần Lan", "fr" to "Tiếng Pháp",
            "de" to "Tiếng Đức", "hi" to "Tiếng Hindi", "is" to "Tiếng Iceland",
            "it" to "Tiếng Ý", "ja" to "Tiếng Nhật", "ko" to "Tiếng Hàn",
            "nb" to "Tiếng Na Uy", "fa" to "Tiếng Ba Tư (Farsi)", "pl" to "Tiếng Ba Lan",
            "pt" to "Tiếng Bồ Đào Nha", "ru" to "Tiếng Nga", "es" to "Tiếng Tây Ban Nha",
            "sv" to "Tiếng Thụy Điển", "th" to "Tiếng Thái", "tr" to "Tiếng Thổ Nhĩ Kỳ",
            "uk" to "Tiếng Ukraina", "vi" to "Tiếng Việt"
        )
    )

    /**
     * Returns the display name of [targetLangCode] written in [activeLangCode], falling back to
     * English if either key is unrecognized.
     *
     * @param targetLangCode Canonical code of the language being labeled (e.g., `"fa"`, `"zh-TW"`).
     * @param activeLangCode Canonical code of the currently active UI language.
     * @return Localized language name string.
     */
    fun getName(targetLangCode: String, activeLangCode: String): String {
        val activeMap = DISPLAY_NAMES[activeLangCode] ?: DISPLAY_NAMES["en"]!!
        return activeMap[targetLangCode]
            ?: DISPLAY_NAMES["en"]?.get(targetLangCode)
            ?: targetLangCode
    }
}
