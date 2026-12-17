package com.example.data.repository

data class QuranKeyStat(
    val label: String,
    val arabicLabel: String,
    val value: String,
    val subtitle: String
)

data class QuranTitleInfo(
    val arabic: String,
    val transliteration: String,
    val meaning: String,
    val description: String,
    val reference: String,
    val surahNumber: Int,
    val ayahNumber: Int
)

data class QuranHistoryMilestone(
    val phase: String,
    val period: String,
    val title: String,
    val description: String,
    val referenceLabel: String,
    val surahNumber: Int,
    val ayahNumber: Int
)

data class QuranNotableHighlight(
    val title: String,
    val subtitle: String,
    val arabicSnippet: String,
    val description: String,
    val surahNumber: Int,
    val ayahNumber: Int
)

data class SajdahVerseInfo(
    val order: Int,
    val surahNumber: Int,
    val surahName: String,
    val surahArabic: String,
    val ayahNumber: Int,
    val juzNumber: Int,
    val typeNote: String
)

data class ManzilInfo(
    val number: Int,
    val arabicTitle: String,
    val startSurah: Int,
    val endSurah: Int,
    val surahRangeLabel: String,
    val daySuggestion: String
)

data class MuqattaatGroup(
    val arabicLetters: String,
    val transliteration: String,
    val surahNumbers: List<Int>,
    val note: String
)

data class QuranEtiquetteItem(
    val title: String,
    val arabicTitle: String,
    val detail: String
)

data class SurahRevelationDetails(
    val revelationOrder: Int,
    val themeSummary: String,
    val keyHighlight: String
)

object QuranAboutData {

    val keyStats: List<QuranKeyStat> = listOf(
        QuranKeyStat("Total Surahs", "السُّوَر", "114", "86 Meccan · 28 Medinan"),
        QuranKeyStat("Total Ayahs", "الآيَات", "6,236", "Standard Kufi / Hafs count"),
        QuranKeyStat("Juz Divisions", "الأَجْزَاء", "30", "60 Hizb · 240 Rub-el-Hizb"),
        QuranKeyStat("Weekly Manzils", "المَنَازِل", "7", "Complete Quran in 7 days"),
        QuranKeyStat("Sajdah Verses", "آيَات السَّجْدَة", "15", "Verses of prostration"),
        QuranKeyStat("Bismillah Count", "البَسْمَلَة", "114", "Omitted at S9; twice in S27"),
        QuranKeyStat("Muqatta'at Surahs", "المُقَطَّعَات", "29", "Surahs starting with letters"),
        QuranKeyStat("Revelation Span", "مُدَّة الوَحْي", "~23 yrs", "13 yrs Makkah · 10 yrs Madinah")
    )

    val quranTitles: List<QuranTitleInfo> = listOf(
        QuranTitleInfo(
            arabic = "القُرْآن",
            transliteration = "Al-Qur'an",
            meaning = "The Recitation / Most Read",
            description = "The most frequent name in the scripture itself, signifying a sacred text recited continuously in prayer and devotion.",
            reference = "Surah Al-Isra 17:9",
            surahNumber = 17,
            ayahNumber = 9
        ),
        QuranTitleInfo(
            arabic = "الكِتَاب",
            transliteration = "Al-Kitab",
            meaning = "The Book / Scripture",
            description = "Signifies a complete, preserved, and authoritative written revelation containing divine law and guidance.",
            reference = "Surah Al-Baqarah 2:2",
            surahNumber = 2,
            ayahNumber = 2
        ),
        QuranTitleInfo(
            arabic = "الفُرْقَان",
            transliteration = "Al-Furqan",
            meaning = "The Criterion",
            description = "That which clearly distinguishes truth from falsehood, justice from oppression, and guidance from misguidance.",
            reference = "Surah Al-Furqan 25:1",
            surahNumber = 25,
            ayahNumber = 1
        ),
        QuranTitleInfo(
            arabic = "الذِّكْر",
            transliteration = "Adh-Dhikr",
            meaning = "The Reminder",
            description = "Reminds humanity of their Creator, moral purpose, accountability, and the stories of earlier prophets.",
            reference = "Surah Al-Hijr 15:9",
            surahNumber = 15,
            ayahNumber = 9
        ),
        QuranTitleInfo(
            arabic = "النُّور",
            transliteration = "An-Nur",
            meaning = "The Light",
            description = "Illuminates hearts and societies out of spiritual darkness into clarity and faith.",
            reference = "Surah An-Nisa 4:174",
            surahNumber = 4,
            ayahNumber = 174
        ),
        QuranTitleInfo(
            arabic = "الشِّفَاء والهُدَى",
            transliteration = "Ash-Shifa & Al-Huda",
            meaning = "Healing & Guidance",
            description = "A spiritual healing for inner doubt, grief, and arrogance, and a sure guide and mercy for believers.",
            reference = "Surah Yunus 10:57",
            surahNumber = 10,
            ayahNumber = 57
        )
    )

    val historyMilestones: List<QuranHistoryMilestone> = listOf(
        QuranHistoryMilestone(
            phase = "01",
            period = "610 CE · Ramadan",
            title = "First Revelation at Cave Hira",
            description = "Angel Jibril (AS) revealed the opening five verses of Surah Al-'Alaq ('Iqra' — Read in the name of your Lord) to Prophet Muhammad ﷺ on Jabal al-Nour in Makkah.",
            referenceLabel = "Read Surah 96:1–5",
            surahNumber = 96,
            ayahNumber = 1
        ),
        QuranHistoryMilestone(
            phase = "02",
            period = "610–622 CE (13 Years)",
            title = "The Meccan Period (Makki Surahs)",
            description = "Focused on pure Tawhid (Oneness of Allah), accountability on the Day of Judgment, stories of earlier prophets, patience under hardship, and noble character. 86 Surahs in the catalog are Makki.",
            referenceLabel = "Open Surah Al-Mulk (67)",
            surahNumber = 67,
            ayahNumber = 1
        ),
        QuranHistoryMilestone(
            phase = "03",
            period = "622–632 CE (10 Years)",
            title = "The Medinan Period (Madani Surahs)",
            description = "Following the Hijrah to Madinah, verses addressed community life, family ethics, charity (Zakat), fasting, Hajj, treaties, and civic justice. 28 Surahs are Madani.",
            referenceLabel = "Open Surah Al-Baqarah (2)",
            surahNumber = 2,
            ayahNumber = 1
        ),
        QuranHistoryMilestone(
            phase = "04",
            period = "Prophetic Era · Scribes & Hifz",
            title = "Dual Preservation: Memory & Parchment",
            description = "Every newly revealed passage was memorized verbatim by hundreds of Companions (Huffaz) and written down immediately by appointed scribes led by Zayd ibn Thabit (RA) on parchment, leather, and bone.",
            referenceLabel = "Promise of Preservation 15:9",
            surahNumber = 15,
            ayahNumber = 9
        ),
        QuranHistoryMilestone(
            phase = "05",
            period = "632–634 CE · Caliphate of Abu Bakr (RA)",
            title = "First Bound Compilation (Suhuf)",
            description = "After the Battle of Yamamah, Caliph Abu Bakr (RA) commissioned Zayd ibn Thabit (RA) to assemble every written parchment verified by at least two witnesses and matching memorized recitation into one bound master copy.",
            referenceLabel = "Read Surah At-Tawbah (9)",
            surahNumber = 9,
            ayahNumber = 128
        ),
        QuranHistoryMilestone(
            phase = "06",
            period = "~650 CE · Caliphate of Uthman (RA)",
            title = "Standardized Uthmani Mushaf",
            description = "Caliph Uthman ibn Affan (RA) prepared official standardized copies of the master codex (Rasm Uthmani) and dispatched them with qualified teachers to Makkah, Kufa, Basra, Damascus, and Madinah — the exact text read worldwide today.",
            referenceLabel = "Read Surah Al-Fatihah (1)",
            surahNumber = 1,
            ayahNumber = 1
        )
    )

    val notableHighlights: List<QuranNotableHighlight> = listOf(
        QuranNotableHighlight(
            title = "Greatest Verse: Ayat al-Kursi",
            subtitle = "Surah Al-Baqarah · 2:255 (Juz 3)",
            arabicSnippet = "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ",
            description = "Affirming Allah's absolute sovereignty, eternal life, and knowledge over the heavens and earth. Recommended after every obligatory prayer and before sleep.",
            surahNumber = 2,
            ayahNumber = 255
        ),
        QuranNotableHighlight(
            title = "Opening & Mother of the Book: Al-Fatihah",
            subtitle = "Surah 1 · 7 Verses (Meccan)",
            arabicSnippet = "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ",
            description = "The Seven Oft-Repeated Verses (As-Sab' al-Mathani) recited in every rak'ah of daily Salah.",
            surahNumber = 1,
            ayahNumber = 1
        ),
        QuranNotableHighlight(
            title = "Longest Surah & Longest Verse",
            subtitle = "Surah Al-Baqarah (286 Ayahs) · Ayat al-Dayn 2:282",
            arabicSnippet = "يَا أَيُّهَا الَّذِينَ آمَنُوا إِذَا تَدَايَنتُم بِدَيْنٍ",
            description = "Al-Baqarah spans nearly 2.5 Juz and contains Ayah 282 — the longest single verse in the Quran, detailing written documentation and fairness in financial contracts.",
            surahNumber = 2,
            ayahNumber = 282
        ),
        QuranNotableHighlight(
            title = "Shortest Surahs (3 Ayahs Each)",
            subtitle = "Al-Kawthar (108), Al-'Asr (103), An-Nasr (110)",
            arabicSnippet = "إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ",
            description = "Surah Al-Kawthar is the shortest Surah by letter and word count; Imam Ash-Shafi'i famously remarked that contemplating Surah Al-'Asr alone suffices for human guidance.",
            surahNumber = 108,
            ayahNumber = 1
        ),
        QuranNotableHighlight(
            title = "Heart of the Quran: Surah Ya-Sin",
            subtitle = "Surah 36 · 83 Ayahs (Juz 22–23)",
            arabicSnippet = "يس ۝ وَالْقُرْآنِ الْحَكِيمِ",
            description = "Presents clear proofs of prophethood, signs of Allah in nature and cosmic order, and the certainty of resurrection.",
            surahNumber = 36,
            ayahNumber = 1
        ),
        QuranNotableHighlight(
            title = "Equivalent to a Third in Reward: Al-Ikhlas",
            subtitle = "Surah 112 · 4 Ayahs (Juz 30)",
            arabicSnippet = "قُلْ هُوَ اللَّهُ أَحَدٌ ۝ اللَّهُ الصَّمَدُ",
            description = "Pure summary of Islamic monotheism (Tawhid), declaring Allah's absolute oneness and self-sufficiency.",
            surahNumber = 112,
            ayahNumber = 1
        ),
        QuranNotableHighlight(
            title = "The Protector Surah: Al-Mulk",
            subtitle = "Surah 67 · 30 Ayahs (Juz 29)",
            arabicSnippet = "تَبَارَكَ الَّذِي بِيَدِهِ الْمُلْكُ",
            description = "Sunnah to recite nightly; reminds the believer of Allah's flawless creation and accountability.",
            surahNumber = 67,
            ayahNumber = 1
        )
    )

    val sajdahVerses: List<SajdahVerseInfo> = listOf(
        SajdahVerseInfo(1, 7, "Al-A'raf", "الأَعْرَاف", 206, 9, "Recommended / Obligatory (Hanafi)"),
        SajdahVerseInfo(2, 13, "Ar-Ra'd", "الرَّعْد", 15, 13, "Unanimous Sajdah al-Tilawah"),
        SajdahVerseInfo(3, 16, "An-Nahl", "النَّحْل", 50, 14, "Unanimous Sajdah al-Tilawah"),
        SajdahVerseInfo(4, 17, "Al-Isra", "الإِسْرَاء", 109, 15, "Unanimous Sajdah al-Tilawah"),
        SajdahVerseInfo(5, 19, "Maryam", "مَرْيَم", 58, 16, "Unanimous Sajdah al-Tilawah"),
        SajdahVerseInfo(6, 22, "Al-Hajj", "الحَجّ", 18, 17, "Unanimous 1st Sajdah in Al-Hajj"),
        SajdahVerseInfo(7, 22, "Al-Hajj", "الحَجّ", 77, 17, "2nd Sajdah (Shafi'i & Hanbali)"),
        SajdahVerseInfo(8, 25, "Al-Furqan", "الفُرْقَان", 60, 19, "Unanimous Sajdah al-Tilawah"),
        SajdahVerseInfo(9, 27, "An-Naml", "النَّمْل", 26, 19, "Unanimous Sajdah al-Tilawah"),
        SajdahVerseInfo(10, 32, "As-Sajdah", "السَّجْدَة", 15, 21, "Unanimous Sajdah al-Tilawah"),
        SajdahVerseInfo(11, 38, "Sad", "ص", 24, 23, "Hanafi/Maliki Tilawah · Shafi'i Shukr"),
        SajdahVerseInfo(12, 41, "Fussilat", "فُصِّلَت", 38, 24, "Unanimous Sajdah al-Tilawah"),
        SajdahVerseInfo(13, 53, "An-Najm", "النَّجْم", 62, 27, "Sajdah at end of Surah An-Najm"),
        SajdahVerseInfo(14, 84, "Al-Inshiqaq", "الانْشِقَاق", 21, 30, "Practiced Sajdah al-Tilawah"),
        SajdahVerseInfo(15, 96, "Al-'Alaq", "العَلَق", 19, 30, "Closing verse of the 1st-revealed Surah")
    )

    val manzilList: List<ManzilInfo> = listOf(
        ManzilInfo(1, "المنزل الأول", 1, 4, "Surah 1 (Al-Fatihah) – Surah 4 (An-Nisa)", "Day 1 · 4 Surahs"),
        ManzilInfo(2, "المنزل الثاني", 5, 9, "Surah 5 (Al-Ma'idah) – Surah 9 (At-Tawbah)", "Day 2 · 5 Surahs"),
        ManzilInfo(3, "المنزل الثالث", 10, 16, "Surah 10 (Yunus) – Surah 16 (An-Nahl)", "Day 3 · 7 Surahs"),
        ManzilInfo(4, "المنزل الرابع", 17, 25, "Surah 17 (Al-Isra) – Surah 25 (Al-Furqan)", "Day 4 · 9 Surahs"),
        ManzilInfo(5, "المنزل الخامس", 26, 36, "Surah 26 (Ash-Shu'ara) – Surah 36 (Ya-Sin)", "Day 5 · 11 Surahs"),
        ManzilInfo(6, "المنزل السادس", 37, 49, "Surah 37 (As-Saffat) – Surah 49 (Al-Hujurat)", "Day 6 · 13 Surahs"),
        ManzilInfo(7, "المنزل السابع", 50, 114, "Surah 50 (Qaf) – Surah 114 (An-Nas)", "Day 7 · 65 Surahs")
    )

    val muqattaatGroups: List<MuqattaatGroup> = listOf(
        MuqattaatGroup("الم", "Alif-Lam-Mim", listOf(2, 3, 29, 30, 31, 32), "Appears in 6 Surahs; highlights the miraculous nature of the Arabic Quran."),
        MuqattaatGroup("المص", "Alif-Lam-Mim-Sad", listOf(7), "Opens Surah Al-A'raf."),
        MuqattaatGroup("الر", "Alif-Lam-Ra", listOf(10, 11, 12, 14, 15), "Opens 5 consecutive Meccan Surahs (except Ar-Ra'd between them)."),
        MuqattaatGroup("المر", "Alif-Lam-Mim-Ra", listOf(13), "Opens Surah Ar-Ra'd."),
        MuqattaatGroup("كهيعص", "Kaf-Ha-Ya-'Ayn-Sad", listOf(19), "5-letter opening of Surah Maryam."),
        MuqattaatGroup("طه", "Ta-Ha", listOf(20), "Opens Surah Ta-Ha."),
        MuqattaatGroup("طسم", "Ta-Sin-Mim", listOf(26, 28), "Opens Surahs Ash-Shu'ara and Al-Qasas."),
        MuqattaatGroup("طس", "Ta-Sin", listOf(27), "Opens Surah An-Naml."),
        MuqattaatGroup("يس", "Ya-Sin", listOf(36), "Opens Surah Ya-Sin."),
        MuqattaatGroup("ص", "Sad", listOf(38), "Single-letter opening of Surah Sad."),
        MuqattaatGroup("حم", "Ha-Mim", listOf(40, 41, 43, 44, 45, 46), "The Ha-Mim family (Al-Hawamim) spanning 6 Surahs."),
        MuqattaatGroup("حم عسق", "Ha-Mim 'Ayn-Sin-Qaf", listOf(42), "Two-verse Muqatta'at opening of Surah Ash-Shura."),
        MuqattaatGroup("ق", "Qaf", listOf(50), "Single-letter opening of Surah Qaf."),
        MuqattaatGroup("ن", "Nun", listOf(68), "Single-letter opening of Surah Al-Qalam ('The Pen').")
    )

    val etiquetteItems: List<QuranEtiquetteItem> = listOf(
        QuranEtiquetteItem(
            title = "Purity of Intention & Ablution (Wudu)",
            arabicTitle = "الإخلاص والطهارة",
            detail = "Approach the Quran seeking Allah's pleasure and guidance, ideally in a state of Wudu and seated respectfully."
        ),
        QuranEtiquetteItem(
            title = "Seek Refuge & Begin with Bismillah",
            arabicTitle = "الاستعاذة والبسملة",
            detail = "Recite 'A'udhu billahi minash-shaytanir-rajim' before beginning (Surah 16:98), followed by Bismillah except at the start of Surah 9 (At-Tawbah)."
        ),
        QuranEtiquetteItem(
            title = "Measured Recitation (Tartil & Tajweed)",
            arabicTitle = "الترتيل وتجويد الحروف",
            detail = "Recite calmly with clear articulation, observing Madd elongations, Ghunnah, and proper stops (Surah 73:4)."
        ),
        QuranEtiquetteItem(
            title = "Contemplation & Application (Tadabbur)",
            arabicTitle = "التدبر والعمل بالقرآن",
            detail = "Pause at verses of mercy to supplicate and at verses of warning to seek forgiveness, striving to embody Quranic ethics daily."
        ),
        QuranEtiquetteItem(
            title = "Attentive Silence When Listening",
            arabicTitle = "الإنصات عند التلاوة",
            detail = "When the Quran is recited aloud, listen attentively in stillness so you may receive mercy (Surah Al-A'raf 7:204)."
        )
    )

    fun surahBismillahNote(surahNumber: Int): String = when (surahNumber) {
        1 -> "Bismillah is counted as Ayah 1 in Al-Fatihah"
        9 -> "No Bismillah precedes Surah At-Tawbah"
        27 -> "Preceded by Bismillah + repeated in Ayah 30"
        else -> "Preceded by Bismillah ar-Rahman ar-Rahim"
    }

    fun surahJuzRangeLabel(surahNumber: Int): String {
        val startSurah = QuranData.surahs.find { it.number == surahNumber } ?: return "Juz 1"
        val startJuz = startSurah.startJuz
        val surahEndGlobal = QuranData.globalAyahNumber(surahNumber, startSurah.totalVerses)
        var endJuz = startJuz
        for (juz in QuranData.juzList) {
            val juzStartGlobal = QuranData.globalAyahNumber(juz.startSurahNumber, juz.startAyahNumber)
            if (juzStartGlobal <= surahEndGlobal) {
                endJuz = maxOf(endJuz, juz.number)
            }
        }
        return if (endJuz > startJuz) "Juz $startJuz–$endJuz" else "Juz $startJuz"
    }
}
