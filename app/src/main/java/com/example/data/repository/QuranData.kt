package com.example.data.repository

import com.example.data.model.Ayah
import com.example.data.model.DhikrItem
import com.example.data.model.DuaItem
import com.example.data.model.JuzInfo
import com.example.data.model.Surah

object QuranData {

    const val TOTAL_QURAN_AYAHS = 6236

    val surahs: List<Surah> = listOf(
        Surah(1, "الفَاتِحَة", "Al-Fatihah", "The Opening", "Meccan", 7, 1, false),
        Surah(2, "البَقَرَة", "Al-Baqarah", "The Cow", "Medinan", 286, 1),
        Surah(3, "آل عِمْرَان", "Ali 'Imran", "Family of Imran", "Medinan", 200, 3),
        Surah(4, "النِّسَاء", "An-Nisa", "The Women", "Medinan", 176, 4),
        Surah(5, "المَائِدَة", "Al-Ma'idah", "The Table Spread", "Medinan", 120, 6),
        Surah(6, "الأَنْعَام", "Al-An'am", "The Cattle", "Meccan", 165, 7),
        Surah(7, "الأَعْرَاف", "Al-A'raf", "The Heights", "Meccan", 206, 8),
        Surah(8, "الأَنْفَال", "Al-Anfal", "The Spoils of War", "Medinan", 75, 9),
        Surah(9, "التَّوْبَة", "At-Tawbah", "The Repentance", "Medinan", 129, 10, false),
        Surah(10, "يُونُس", "Yunus", "Jonah", "Meccan", 109, 11),
        Surah(11, "هُود", "Hud", "Hud", "Meccan", 123, 11),
        Surah(12, "يُوسُف", "Yusuf", "Joseph", "Meccan", 111, 12),
        Surah(13, "الرَّعْد", "Ar-Ra'd", "The Thunder", "Medinan", 43, 13),
        Surah(14, "إِبْرَاهِيم", "Ibrahim", "Abraham", "Meccan", 52, 13),
        Surah(15, "الحِجْر", "Al-Hijr", "The Rocky Tract", "Meccan", 99, 14),
        Surah(16, "النَّحْل", "An-Nahl", "The Bee", "Meccan", 128, 14),
        Surah(17, "الإِسْرَاء", "Al-Isra", "The Night Journey", "Meccan", 111, 15),
        Surah(18, "الكَهْف", "Al-Kahf", "The Cave", "Meccan", 110, 15),
        Surah(19, "مَرْيَم", "Maryam", "Mary", "Meccan", 98, 16),
        Surah(20, "طه", "Ta-Ha", "Ta-Ha", "Meccan", 135, 16),
        Surah(21, "الأَنْبِيَاء", "Al-Anbiya", "The Prophets", "Meccan", 112, 17),
        Surah(22, "الحَجّ", "Al-Hajj", "The Pilgrimage", "Medinan", 78, 17),
        Surah(23, "المُؤْمِنُون", "Al-Mu'minun", "The Believers", "Meccan", 118, 18),
        Surah(24, "النُّور", "An-Nur", "The Light", "Medinan", 64, 18),
        Surah(25, "الفُرْقَان", "Al-Furqan", "The Criterion", "Meccan", 77, 18),
        Surah(26, "الشُّعَرَاء", "Ash-Shu'ara", "The Poets", "Meccan", 227, 19),
        Surah(27, "النَّمْل", "An-Naml", "The Ant", "Meccan", 93, 19),
        Surah(28, "القَصَص", "Al-Qasas", "The Stories", "Meccan", 88, 20),
        Surah(29, "العَنْكَبُوت", "Al-'Ankabut", "The Spider", "Meccan", 69, 20),
        Surah(30, "الرُّوم", "Ar-Rum", "The Romans", "Meccan", 60, 21),
        Surah(31, "لُقْمَان", "Luqman", "Luqman", "Meccan", 34, 21),
        Surah(32, "السَّجْدَة", "As-Sajdah", "The Prostration", "Meccan", 30, 21),
        Surah(33, "الأَحْزَاب", "Al-Ahzab", "The Combined Forces", "Medinan", 73, 21),
        Surah(34, "سَبَأ", "Saba", "Sheba", "Meccan", 54, 22),
        Surah(35, "فَاطِر", "Fatir", "Originator", "Meccan", 45, 22),
        Surah(36, "يس", "Ya-Sin", "Ya-Sin", "Meccan", 83, 22),
        Surah(37, "الصَّافَّات", "As-Saffat", "Those Who Set The Ranks", "Meccan", 182, 23),
        Surah(38, "ص", "Sad", "The Letter Sad", "Meccan", 88, 23),
        Surah(39, "الزُّمَر", "Az-Zumar", "The Troops", "Meccan", 75, 23),
        Surah(40, "غَافِر", "Ghafir", "The Forgiver", "Meccan", 85, 24),
        Surah(41, "فُصِّلَت", "Fussilat", "Explained In Detail", "Meccan", 54, 24),
        Surah(42, "الشُّورَى", "Ash-Shura", "The Consultation", "Meccan", 53, 25),
        Surah(43, "الزُّخْرُف", "Az-Zukhruf", "The Ornaments of Gold", "Meccan", 89, 25),
        Surah(44, "الدُّخَان", "Ad-Dukhan", "The Smoke", "Meccan", 59, 25),
        Surah(45, "الجَاثِيَة", "Al-Jathiyah", "The Crouching", "Meccan", 37, 25),
        Surah(46, "الأَحْقَاف", "Al-Ahqaf", "The Wind-Curved Sandhills", "Meccan", 35, 26),
        Surah(47, "مُحَمَّد", "Muhammad", "Muhammad", "Medinan", 38, 26),
        Surah(48, "الفَتْح", "Al-Fath", "The Victory", "Medinan", 29, 26),
        Surah(49, "الحُجُرَات", "Al-Hujurat", "The Rooms", "Medinan", 18, 26),
        Surah(50, "ق", "Qaf", "The Letter Qaf", "Meccan", 45, 26),
        Surah(51, "الذَّارِيَات", "Adh-Dhariyat", "The Winnowing Winds", "Meccan", 60, 26),
        Surah(52, "الطُّور", "At-Tur", "The Mount", "Meccan", 49, 27),
        Surah(53, "النَّجْم", "An-Najm", "The Star", "Meccan", 62, 27),
        Surah(54, "القَمَر", "Al-Qamar", "The Moon", "Meccan", 55, 27),
        Surah(55, "الرَّحْمَن", "Ar-Rahman", "The Beneficent", "Medinan", 78, 27),
        Surah(56, "الوَاقِعَة", "Al-Waqi'ah", "The Inevitable", "Meccan", 96, 27),
        Surah(57, "الحَدِيد", "Al-Hadid", "The Iron", "Medinan", 29, 27),
        Surah(58, "المُجَادِلَة", "Al-Mujadila", "The Pleading Woman", "Medinan", 22, 28),
        Surah(59, "الحَشْر", "Al-Hashr", "The Exile", "Medinan", 24, 28),
        Surah(60, "المُمْتَحَنَة", "Al-Mumtahanah", "She That Is To Be Examined", "Medinan", 13, 28),
        Surah(61, "الصَّفّ", "As-Saff", "The Ranks", "Medinan", 14, 28),
        Surah(62, "الجُمُعَة", "Al-Jumu'ah", "The Congregation", "Medinan", 11, 28),
        Surah(63, "المُنَافِقُون", "Al-Munafiqun", "The Hypocrites", "Medinan", 11, 28),
        Surah(64, "التَّغَابُن", "At-Taghabun", "The Mutual Disillusion", "Medinan", 18, 28),
        Surah(65, "الطَّلَاق", "At-Talaq", "The Divorce", "Medinan", 12, 28),
        Surah(66, "التَّحْرِيم", "At-Tahrim", "The Prohibition", "Medinan", 12, 28),
        Surah(67, "المُلْك", "Al-Mulk", "The Sovereignty", "Meccan", 30, 29),
        Surah(68, "القَلَم", "Al-Qalam", "The Pen", "Meccan", 52, 29),
        Surah(69, "الحَاقَّة", "Al-Haqqah", "The Reality", "Meccan", 52, 29),
        Surah(70, "المَعَارِج", "Al-Ma'arij", "The Ascending Stairways", "Meccan", 44, 29),
        Surah(71, "نُوح", "Nuh", "Noah", "Meccan", 28, 29),
        Surah(72, "الجِنّ", "Al-Jinn", "The Jinn", "Meccan", 28, 29),
        Surah(73, "المُزَّمِّل", "Al-Muzzammil", "The Enshrouded One", "Meccan", 20, 29),
        Surah(74, "المُدَّثِّر", "Al-Muddaththir", "The Cloaked One", "Meccan", 56, 29),
        Surah(75, "القِيَامَة", "Al-Qiyamah", "The Resurrection", "Meccan", 40, 29),
        Surah(76, "الإِنْسَان", "Al-Insan", "Man", "Medinan", 31, 29),
        Surah(77, "المُرْسَلَات", "Al-Mursalat", "The Emissaries", "Meccan", 50, 29),
        Surah(78, "النَّبَأ", "An-Naba", "The Tidings", "Meccan", 40, 30),
        Surah(79, "النَّازِعَات", "An-Nazi'at", "Those Who Drag Forth", "Meccan", 46, 30),
        Surah(80, "عَبَسَ", "'Abasa", "He Frowned", "Meccan", 42, 30),
        Surah(81, "التَّكْوِير", "At-Takwir", "The Overthrowing", "Meccan", 29, 30),
        Surah(82, "الانْفِطَار", "Al-Infitar", "The Cleaving", "Meccan", 19, 30),
        Surah(83, "المُطَفِّفِين", "Al-Mutaffifin", "The Defrauding", "Meccan", 36, 30),
        Surah(84, "الانْشِقَاق", "Al-Inshiqaq", "The Splitting Open", "Meccan", 25, 30),
        Surah(85, "البُرُوج", "Al-Buruj", "The Mansions of the Stars", "Meccan", 22, 30),
        Surah(86, "الطَّارِق", "At-Tariq", "The Morning Star", "Meccan", 17, 30),
        Surah(87, "الأَعْلَى", "Al-A'la", "The Most High", "Meccan", 19, 30),
        Surah(88, "الغَاشِيَة", "Al-Ghashiyah", "The Overwhelming", "Meccan", 26, 30),
        Surah(89, "الفَجْر", "Al-Fajr", "The Dawn", "Meccan", 30, 30),
        Surah(90, "البَلَد", "Al-Balad", "The City", "Meccan", 20, 30),
        Surah(91, "الشَّمْس", "Ash-Shams", "The Sun", "Meccan", 15, 30),
        Surah(92, "اللَّيْل", "Al-Layl", "The Night", "Meccan", 21, 30),
        Surah(93, "الضُّحَى", "Ad-Duha", "The Morning Brightness", "Meccan", 11, 30),
        Surah(94, "الشَّرْح", "Ash-Sharh", "The Relief", "Meccan", 8, 30),
        Surah(95, "التِّين", "At-Tin", "The Fig", "Meccan", 8, 30),
        Surah(96, "العَلَق", "Al-'Alaq", "The Clot", "Meccan", 19, 30),
        Surah(97, "القَدْر", "Al-Qadr", "The Night of Decree", "Meccan", 5, 30),
        Surah(98, "البَيِّنَة", "Al-Bayyinah", "The Clear Evidence", "Medinan", 8, 30),
        Surah(99, "الزَّلْزَلَة", "Az-Zalzalah", "The Earthquake", "Medinan", 8, 30),
        Surah(100, "العَادِيَات", "Al-'Adiyat", "The Courser", "Meccan", 11, 30),
        Surah(101, "القَارِعَة", "Al-Qari'ah", "The Calamity", "Meccan", 11, 30),
        Surah(102, "التَّكَاثُر", "At-Takathur", "The Rivalry in World Increase", "Meccan", 8, 30),
        Surah(103, "العَصْر", "Al-'Asr", "The Declining Day", "Meccan", 3, 30),
        Surah(104, "الهُمَزَة", "Al-Humazah", "The Traducer", "Meccan", 9, 30),
        Surah(105, "الفِيل", "Al-Fil", "The Elephant", "Meccan", 5, 30),
        Surah(106, "قُرَيْش", "Quraysh", "Quraysh", "Meccan", 4, 30),
        Surah(107, "المَاعُون", "Al-Ma'un", "Small Kindnesses", "Meccan", 7, 30),
        Surah(108, "الكَوْثَر", "Al-Kawthar", "Abundance", "Meccan", 3, 30),
        Surah(109, "الكَافِرُون", "Al-Kafirun", "The Disbelievers", "Meccan", 6, 30),
        Surah(110, "النَّصْر", "An-Nasr", "Divine Support", "Medinan", 3, 30),
        Surah(111, "المَسَد", "Al-Masad", "The Palm Fibre", "Meccan", 5, 30),
        Surah(112, "الإِخْلَاص", "Al-Ikhlas", "The Sincerity", "Meccan", 4, 30),
        Surah(113, "الفَلَق", "Al-Falaq", "The Daybreak", "Meccan", 5, 30),
        Surah(114, "النَّاس", "An-Nas", "Mankind", "Meccan", 6, 30)
    )

    val juzList: List<JuzInfo> = (1..30).map { juzNum ->
        val (surahNum, surahName, ayahNum) = when (juzNum) {
            1 -> Triple(1, "Al-Fatihah", 1)
            2 -> Triple(2, "Al-Baqarah", 142)
            3 -> Triple(2, "Al-Baqarah", 253)
            4 -> Triple(3, "Ali 'Imran", 93)
            5 -> Triple(4, "An-Nisa", 24)
            6 -> Triple(4, "An-Nisa", 148)
            7 -> Triple(5, "Al-Ma'idah", 82)
            8 -> Triple(6, "Al-An'am", 111)
            9 -> Triple(7, "Al-A'raf", 88)
            10 -> Triple(8, "Al-Anfal", 41)
            11 -> Triple(9, "At-Tawbah", 93)
            12 -> Triple(11, "Hud", 6)
            13 -> Triple(12, "Yusuf", 53)
            14 -> Triple(15, "Al-Hijr", 1)
            15 -> Triple(17, "Al-Isra", 1)
            16 -> Triple(18, "Al-Kahf", 75)
            17 -> Triple(21, "Al-Anbiya", 1)
            18 -> Triple(23, "Al-Mu'minun", 1)
            19 -> Triple(25, "Al-Furqan", 21)
            20 -> Triple(27, "An-Naml", 56)
            21 -> Triple(29, "Al-'Ankabut", 46)
            22 -> Triple(33, "Al-Ahzab", 31)
            23 -> Triple(36, "Ya-Sin", 28)
            24 -> Triple(39, "Az-Zumar", 32)
            25 -> Triple(41, "Fussilat", 47)
            26 -> Triple(46, "Al-Ahqaf", 1)
            27 -> Triple(51, "Adh-Dhariyat", 31)
            28 -> Triple(58, "Al-Mujadila", 1)
            29 -> Triple(67, "Al-Mulk", 1)
            30 -> Triple(78, "An-Naba", 1)
            else -> Triple(1, "Al-Fatihah", 1)
        }
        val arabicTitle = "الجزء $juzNum"
        JuzInfo(juzNum, arabicTitle, "Juz $juzNum", surahNum, surahName, ayahNum)
    }

    fun globalAyahNumber(surahNumber: Int, ayahInSurah: Int): Int {
        val precedingVerses = surahs.takeWhile { it.number < surahNumber }.sumOf { it.totalVerses }
        return precedingVerses + ayahInSurah
    }

    fun stripLeadingBismillah(surahNumber: Int, ayahInSurah: Int, arabicText: String): String {
        val clean = arabicText.trimStart('\uFEFF', '\u200B', ' ').trim()
        if (surahNumber == 1 || surahNumber == 9 || ayahInSurah != 1) return clean

        val tokens = clean.split(Regex("\\s+"))
        if (tokens.size <= 4) return clean

        val expectedSkeletons = listOf("بسم", "الله", "الرحمن", "الرحيم")
        val firstFourMatch = expectedSkeletons.indices.all { idx ->
            normalizeBismillahToken(tokens[idx]) == expectedSkeletons[idx]
        }
        return if (firstFourMatch) {
            tokens.drop(4).joinToString(" ").trim()
        } else {
            clean
        }
    }

    private fun normalizeBismillahToken(token: String): String {
        val sb = StringBuilder(token.length)
        for (ch in token) {
            when {
                ch == '\u0671' || ch == '\u0623' || ch == '\u0625' || ch == '\u0622' -> sb.append('\u0627') // Alef Wasla / Hamza -> Alef
                ch == '\u0640' -> Unit // Tatweel
                ch == '\u0670' -> Unit // Dagger Alef (superscript Alef)
                ch in '\u064B'..'\u065F' -> Unit // Standard Arabic tashkeel / harakat / shadda / sukoon
                ch in '\u06D6'..'\u06ED' -> Unit // Quranic annotation / pause / small high marks
                ch in '\u0610'..'\u061A' -> Unit // Honorific / Quranic signs
                ch == '\uFEFF' || ch == '\u200B' || ch == '\u200C' || ch == '\u200D' -> Unit
                else -> sb.append(ch)
            }
        }
        return sb.toString()
    }

    val authenticDhikrs: List<DhikrItem> = listOf(
        DhikrItem("subhanallah", "سُبْحَانَ اللَّهِ", "SubhanAllah", "Glory be to Allah", 33, "Erases sins like foam on the ocean"),
        DhikrItem("alhamdulillah", "الْحَمْدُ لِلَّهِ", "Alhamdulillah", "All praise is due to Allah", 33, "Fills the scale of good deeds"),
        DhikrItem("allahuakbar", "اللَّهُ أَكْبَرُ", "Allahu Akbar", "Allah is the Greatest", 33, "Greatest declaration of majesty"),
        DhikrItem("astaghfirullah", "أَسْتَغْفِرُ اللَّهَ", "Astaghfirullah", "I seek forgiveness from Allah", 100, "Opens doors of sustenance and ease"),
        DhikrItem("lailahaillallah", "لَا إِلَٰهَ إِلَّا اللَّهُ", "La ilaha illallah", "None has the right to be worshipped but Allah", 100, "The best dhikr and key to Jannah"),
        DhikrItem("salawat", "اللَّهُمَّ صَلِّ عَلَىٰ مُحَمَّدٍ", "Allahumma salli 'ala Muhammad", "O Allah, bestow peace upon Muhammad", 100, "Brings 10 blessings and forgives 10 sins"),
        DhikrItem("lahawla", "لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ", "La hawla wa la quwwata illa billah", "There is no power nor strength except with Allah", 33, "A treasure from beneath the Throne of Allah"),
        DhikrItem("subhanallah_bihamdihi", "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ ، سُبْحَانَ اللَّهِ الْعَظِيمِ", "Subhanallahi wa bihamdihi, Subhanallahil 'Adheem", "Glory and praise be to Allah, Glory be to Allah the Supreme", 100, "Light on the tongue, heavy in the Balance")
    )

    val authenticDuas: List<DuaItem> = listOf(
        DuaItem(
            id = "dua_1",
            title = "Dua for Good in This Life and Hereafter",
            category = "Rabbana",
            arabicText = "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ",
            transliteration = "Rabbana atina fid-dunya hasanatan wa fil-akhirati hasanatan waqina 'adhaban-nar",
            englishTranslation = "Our Lord! Grant us the good in this world and the good in the Hereafter, and save us from the punishment of the Fire.",
            surahReference = "Surah Al-Baqarah (2:201)",
            benefit = "One of the most comprehensive and frequently recited duas of the Prophet ﷺ."
        ),
        DuaItem(
            id = "dua_2",
            title = "Dua for Patience & Firmness",
            category = "Rabbana",
            arabicText = "رَبَّنَا أَفْرِغْ عَلَيْنَا صَبْرًا وَثَبِّتْ أَقْدَامَنَا وَانصُرْنَا عَلَى الْقَوْمِ الْكَافِرِينَ",
            transliteration = "Rabbana afrigh 'alayna sabran wa thabbit aqdamana wansurna 'alal-qawmil-kafirin",
            englishTranslation = "Our Lord! Pour out upon us patience, and establish our feet firmly, and help us against the disbelieving folk.",
            surahReference = "Surah Al-Baqarah (2:250)",
            benefit = "Recited during trials, challenges, and moments requiring strength."
        ),
        DuaItem(
            id = "dua_3",
            title = "Dua for Parents' Mercy",
            category = "Family",
            arabicText = "رَّبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
            transliteration = "Rabbi irhamhuma kama rabbayani sagheera",
            englishTranslation = "My Lord! Bestow on them Your Mercy even as they brought me up when I was small.",
            surahReference = "Surah Al-Isra (17:24)",
            benefit = "A heartfelt supplication for both living and deceased parents."
        ),
        DuaItem(
            id = "dua_4",
            title = "Dua for Righteous Spouse & Children",
            category = "Family",
            arabicText = "رَبَّنَا هَبْ لَنَا مِنْ أَزْوَاجِنَا وَذُرِّيَّاتِنَا قُرَّةَ أَعْيُنٍ وَاجْعَلْنَا لِلْمُتَّقِينَ إِمَامًا",
            transliteration = "Rabbana hab lana min azwajina wa dhurriyyatina qurrata a'yunin waj'alna lil-muttaqina imama",
            englishTranslation = "Our Lord! Grant us from among our wives and offspring comfort to our eyes and make us an example for the righteous.",
            surahReference = "Surah Al-Furqan (25:74)",
            benefit = "Bestows peace, love, and righteousness within the household."
        ),
        DuaItem(
            id = "dua_5",
            title = "Prophet Yunus's Dua in Distress",
            category = "Protection",
            arabicText = "لَّا إِلَٰهَ إِلَّا أَنتَ سُبْحَانَكَ إِنِّي كُنتُ مِنَ الظَّالِمِينَ",
            transliteration = "La ilaha illa Anta subhanaka inni kuntu minaz-zalimeen",
            englishTranslation = "There is no deity except You; exalted are You. Indeed, I have been of the wrongdoers.",
            surahReference = "Surah Al-Anbiya (21:87)",
            benefit = "Prophet Muhammad ﷺ stated: No Muslim supplicates with this Dua in any situation but Allah answers him."
        ),
        DuaItem(
            id = "dua_6",
            title = "Dua for Relief from Hardship (Prophet Musa)",
            category = "Guidance",
            arabicText = "رَبِّ اشْرَحْ لِي صَدْرِي وَيَسِّرْ لِي أَمْرِي وَاحْلُلْ عُقْدَةً مِّن لِّسَانِي يَفْقَهُوا قَوْلِي",
            transliteration = "Rabbish-rah li sadri wa yassir li amri wahlul 'uqdatan min lisani yafqahu qawli",
            englishTranslation = "My Lord, expand for me my breast, and ease for me my task, and untie the knot from my tongue that they may understand my speech.",
            surahReference = "Surah Ta-Ha (20:25-28)",
            benefit = "Recited before speaking, exams, interviews, and major tasks."
        ),
        DuaItem(
            id = "dua_7",
            title = "Dua for Increase in Knowledge",
            category = "Guidance",
            arabicText = "رَّبِّ زِدْنِي عِلْمًا",
            transliteration = "Rabbi zidni 'ilma",
            englishTranslation = "My Lord, increase me in knowledge.",
            surahReference = "Surah Ta-Ha (20:114)",
            benefit = "Simple yet powerful prayer for understanding and wisdom."
        ),
        DuaItem(
            id = "dua_8",
            title = "Dua of Prophet Ayyub in Sickness",
            category = "Protection",
            arabicText = "أَنِّي مَسَّنِيَ الضُّرُّ وَأَنتَ أَرْحَمُ الرَّاحِمِينَ",
            transliteration = "Annee massaniyad-durru wa Anta arhamur-rahimeen",
            englishTranslation = "Indeed, adversity has touched me, and You are the Most Merciful of the merciful.",
            surahReference = "Surah Al-Anbiya (21:83)",
            benefit = "A blessed prayer for shifa (healing) and relief from physical pain."
        ),
        DuaItem(
            id = "dua_9",
            title = "Dua for Forgiveness & Mercy",
            category = "Forgiveness",
            arabicText = "رَبَّنَا ظَلَمْنَا أَنفُسَنَا وَإِن لَّمْ تَغْفِرْ لَنَا وَتَرْحَمْنَا لَنَكُونَنَّ مِنَ الْخَاسِرِينَ",
            transliteration = "Rabbana zalamna anfusana wa illam taghfir lana wa tarhamna lanakunanna minal-khasireen",
            englishTranslation = "Our Lord, we have wronged ourselves, and if You do not forgive us and have mercy upon us, we will surely be among the losers.",
            surahReference = "Surah Al-A'raf (7:23)",
            benefit = "The historic repentance dua of Adam and Hawwa (peace be upon them)."
        ),
        DuaItem(
            id = "dua_10",
            title = "Dua for Steadfastness in Faith",
            category = "Rabbana",
            arabicText = "رَبَّنَا لَا تُزِغْ قُلُوبَنَا بَعْدَ إِذْ هَدَيْتَنَا وَهَبْ لَنَا مِن لَّدُنكَ رَحْمَةً ۚ إِنَّكَ أَنتَ الْوَهَّابُ",
            transliteration = "Rabbana la tuzigh qulubana ba'da idh hadaytana wa hab lana mil-ladunka rahmah, innaka Antal-Wahhab",
            englishTranslation = "Our Lord, let not our hearts deviate after You have guided us and grant us from Yourself mercy. Indeed, You are the Bestower.",
            surahReference = "Surah Ali 'Imran (3:8)",
            benefit = "Protects heart against doubts, deviations, and trials."
        )
    )

    private fun ayah(
        surahNumber: Int,
        numberInSurah: Int,
        textArabic: String,
        textEnglish: String,
        transliteration: String
    ): Ayah = Ayah(
        numberInSurah = numberInSurah,
        surahNumber = surahNumber,
        globalNumber = globalAyahNumber(surahNumber, numberInSurah),
        textArabic = textArabic,
        textEnglish = textEnglish,
        transliteration = transliteration
    )

    // Authentic built-in Surahs for reliable offline reading (never returns fabricated placeholder text)
    fun getBuiltinSurahAyahs(surahNumber: Int): List<Ayah> {
        return when (surahNumber) {
            1 -> listOf(
                ayah(1, 1, "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "In the name of Allah, the Entirely Merciful, the Especially Merciful.", "Bismillahir-Rahmanir-Raheem"),
                ayah(1, 2, "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ", "[All] praise is [due] to Allah, Lord of the worlds -", "Al-hamdu lillahi Rabbil-'Alameen"),
                ayah(1, 3, "الرَّحْمَٰنِ الرَّحِيمِ", "The Entirely Merciful, the Especially Merciful,", "Ar-Rahmanir-Raheem"),
                ayah(1, 4, "مَالِكِ يَوْمِ الدِّينِ", "Sovereign of the Day of Recompense.", "Maliki Yawmid-Deen"),
                ayah(1, 5, "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", "It is You we worship and You we ask for help.", "Iyyaka na'budu wa iyyaka nasta'een"),
                ayah(1, 6, "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ", "Guide us to the straight path -", "Ihdinas-Siratal-Mustaqeem"),
                ayah(1, 7, "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ", "The path of those upon whom You have bestowed favor, not of those who have evoked [Your] anger or of those who are astray.", "Siratal-ladheena an'amta 'alayhim, ghayril-maghdubi 'alayhim wa lad-dallin")
            )
            36 -> listOf(
                ayah(36, 1, "يس", "Ya, Seen.", "Ya-Seen"),
                ayah(36, 2, "وَالْقُرْآنِ الْحَكِيمِ", "By the wise Qur'an.", "Wal-Qur'anil-Hakeem"),
                ayah(36, 3, "إِنَّكَ لَمِنَ الْمُرْسَلِينَ", "Indeed you, [O Muhammad], are from among the messengers,", "Innaka laminal-mursaleen"),
                ayah(36, 4, "عَلَىٰ صِرَاطٍ مُسْتَقِيمٍ", "On a straight path.", "'Ala siratim-mustaqeem"),
                ayah(36, 5, "تَنزِيلَ الْعَزِيزِ الرَّحِيمِ", "[This is] a revelation of the Exalted in Might, the Merciful,", "Tanzeelal-'Azeezir-Raheem"),
                ayah(36, 6, "لِتُنذِرَ قَوْمًا مَّا أُنذِرَ آبَاؤُهُمْ فَهُمْ غَافِلُونَ", "That you may warn a people whose forefathers were not warned, so they are unaware.", "Litundhira qawmam-ma undhira aba'uhum fahum ghafiloon"),
                ayah(36, 7, "لَقَدْ حَقَّ الْقَوْلُ عَلَىٰ أَكْثَرِهِمْ فَهُمْ لَا يُؤْمِنُونَ", "Already the word has come into effect upon most of them, so they do not believe.", "Laqad haqqal-qawlu 'ala aktharihim fahum la yu'minoon"),
                ayah(36, 8, "إِنَّا جَعَلْنَا فِي أَعْنَاقِهِمْ أَغْلَالًا فَهِيَ إِلَى الْأَذْقَانِ فَهُم مُّقْمَحُونَ", "Indeed, We have put shackles on their necks, and they are up to their chins, so they are with heads [kept] aloft.", "Inna ja'alna fee a'naqihim aghlalan fahiya ilal-adhqani fahum muqmahoon")
            )
            55 -> listOf(
                ayah(55, 1, "الرَّحْمَٰنُ", "The Most Merciful", "Ar-Rahman"),
                ayah(55, 2, "عَلَّمَ الْقُرْآنَ", "Taught the Qur'an,", "'Allamal-Qur'an"),
                ayah(55, 3, "خَلَقَ الْإِنسَانَ", "Created man,", "Khalaqal-insan"),
                ayah(55, 4, "عَلَّمَهُ الْبَيَانَ", "[And] taught him eloquence.", "'Allamahul-bayan"),
                ayah(55, 5, "الشَّمْسُ وَالْقَمَرُ بِحُسْبَانٍ", "The sun and the moon [move] by precise calculation,", "Ash-shamsu wal-qamaru bihusban"),
                ayah(55, 6, "وَالنَّجْمُ وَالشَّجَرُ يَسْجُدَانِ", "And the stars and trees prostrate,", "Wan-najmu wash-shajaru yasjudan"),
                ayah(55, 7, "وَالسَّمَاءَ رَفَعَهَا وَوَضَعَ الْمِيزَانَ", "And the heaven He raised and imposed the balance", "Was-sama'a rafa'aha wa wada'al-meezan"),
                ayah(55, 8, "أَلَّا تَطْغَوْا فِي الْمِيزَانِ", "That you not transgress within the balance.", "Alla tatghaw fil-meezan")
            )
            67 -> listOf(
                ayah(67, 1, "تَبَارَكَ الَّذِي بِيَدِهِ الْمُلْكُ وَهُوَ عَلَىٰ كُلِّ شَيْءٍ قَدِيرٌ", "Blessed is He in whose hand is dominion, and He is over all things competent -", "Tabarakal-ladhee biyadihil-mulku wa Huwa 'ala kulli shay'in qadeer"),
                ayah(67, 2, "الَّذِي خَلَقَ الْمَوْتَ وَالْحَيَاةَ لِيَبْلُوَكُمْ أَيُّكُمْ أَحْسَنُ عَمَلًا ۚ وَهُوَ الْعَزِيزُ الْغَفُورُ", "[He] who created death and life to test you [as to] which of you is best in deed - and He is the Exalted in Might, the Forgiving -", "Alladhee khalaqal-mawta wal-hayata liyabluwakum ayyukum ahsanu 'amala, wa Huwal-'Azeezul-Ghafoor"),
                ayah(67, 3, "الَّذِي خَلَقَ سَبْعَ سَمَاوَاتٍ طِبَاقًا ۖ مَّا تَرَىٰ فِي خَلْقِ الرَّحْمَٰنِ مِن تَفَاوُتٍ ۖ فَارْجِعِ الْبَصَرَ هَلْ تَرَىٰ مِن فُطُورٍ", "[And] who created seven heavens in layers. You do not see in the creation of the Most Merciful any inconsistency. So return [your] vision; do you see any breaks?", "Alladhee khalaqa sab'a samawatin tibaqa, ma tara fee khalqir-Rahmani min tafawut, farji'il-basara hal tara min futoor"),
                ayah(67, 4, "ثُمَّ ارْجِعِ الْبَصَرَ كَرَّتَيْنِ يَنقَلِبْ إِلَيْكَ الْبَصَرُ خَاسِئًا وَهُوَ حَسِيرٌ", "Then return [your] vision twice again. [Your] vision will return to you humbled while it is fatigued.", "Thummar-ji'il-basara karratayni yanqalib ilaykal-basaru khasi'an wa huwa haseer")
            )
            93 -> listOf(
                ayah(93, 1, "وَالضُّحَىٰ", "By the morning brightness", "Wad-duha"),
                ayah(93, 2, "وَاللَّيْلِ إِذَا سَجَىٰ", "And [by] the night when it covers with darkness,", "Wal-layli idha saja"),
                ayah(93, 3, "مَا وَدَّعَكَ رَبُّكَ وَمَا قَلَىٰ", "Your Lord has not taken leave of you, [O Muhammad], nor has He detested [you].", "Ma wadda'aka Rabbuka wa ma qala"),
                ayah(93, 4, "وَلَلْآخِرَةُ خَيْرٌ لَّكَ مِنَ الْأُولَىٰ", "And the Hereafter is better for you than the first [life].", "Wa lal-akhiratu khayrul-laka minal-oola"),
                ayah(93, 5, "وَلَسَوْفَ يُعْطِيكَ رَبُّكَ فَتَرْضَىٰ", "And your Lord is going to give you, and you will be satisfied.", "Wa lasawfa yu'teeka Rabbuka fatarda"),
                ayah(93, 6, "أَلَمْ يَجِدْكَ يَتِيمًا فَآوَىٰ", "Did He not find you an orphan and give [you] refuge?", "Alam yajidka yateeman fa-awa"),
                ayah(93, 7, "وَوَجَدَكَ ضَالًّا فَهَدَىٰ", "And He found you lost and guided [you],", "Wa wajadaka dallan fahada"),
                ayah(93, 8, "وَوَجَدَكَ عَائِلًا فَأَغْنَىٰ", "And He found you poor and made [you] self-sufficient.", "Wa wajadaka 'a'ilan fa-aghna"),
                ayah(93, 9, "فَأَمَّا الْيَتِيمَ فَلَا تَقْهَرْ", "So as for the orphan, do not oppress [him].", "Fa-ammal-yateema fala taqhar"),
                ayah(93, 10, "وَأَمَّا السَّائِلَ فَلَا تَنْهَرْ", "And as for the petitioner, do not repel [him].", "Wa ammas-sa'ila fala tanhar"),
                ayah(93, 11, "وَأَمَّا بِنِعْمَةِ رَبِّكَ فَحَدِّثْ", "But as for the favor of your Lord, report [it].", "Wa amma bini'mati Rabbika fahaddith")
            )
            94 -> listOf(
                ayah(94, 1, "أَلَمْ نَشْرَحْ لَكَ صَدْرَكَ", "Did We not expand for you, [O Muhammad], your breast?", "Alam nashrah laka sadrak"),
                ayah(94, 2, "وَوَضَعْنَا عَنكَ وِزْرَكَ", "And We removed from you your burden", "Wa wada'na 'anka wizrak"),
                ayah(94, 3, "الَّذِي أَنقَضَ ظَهْرَكَ", "Which had weighed upon your back", "Alladhee anqada zahrak"),
                ayah(94, 4, "وَرَفَعْنَا لَكَ ذِكْرَكَ", "And raised high for you your repute.", "Wa rafa'na laka dhikrak"),
                ayah(94, 5, "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا", "For indeed, with hardship [will be] ease.", "Fa-inna ma'al-'usri yusra"),
                ayah(94, 6, "إِنَّ مَعَ الْعُسْرِ يُسْرًا", "Indeed, with hardship [will be] ease.", "Inna ma'al-'usri yusra"),
                ayah(94, 7, "فَإِذَا فَرَغْتَ فَانصَبْ", "So when you have finished [your duties], then stand up [for worship].", "Fa-idha faraghta fansab"),
                ayah(94, 8, "وَإِلَىٰ رَبِّكَ فَارْغَب", "And to your Lord direct [your] longing.", "Wa ila Rabbika far-ghab")
            )
            97 -> listOf(
                ayah(97, 1, "إِنَّا أَنزَلْنَاهُ فِي لَيْلَةِ الْقَدْرِ", "Indeed, We sent the Qur'an down during the Night of Decree.", "Inna anzalnahu fee laylatil-qadr"),
                ayah(97, 2, "وَمَا أَدْرَاكَ مَا لَيْلَةُ الْقَدْرِ", "And what can make you know what is the Night of Decree?", "Wa ma adraka ma laylatul-qadr"),
                ayah(97, 3, "لَيْلَةُ الْقَدْرِ خَيْرٌ مِّنْ أَلْفِ شَهْرٍ", "The Night of Decree is better than a thousand months.", "Laylatul-qadri khayrum-min alfi shahr"),
                ayah(97, 4, "تَنَزَّلُ الْمَلَائِكَةُ وَالرُّوحُ فِيهَا بِإِذْنِ رَبِّهِم مِّن كُلِّ أَمْرٍ", "The angels and the Spirit descend therein by permission of their Lord for every matter.", "Tanazzalul-mala'ikatu war-Roohu feeha bi-idhni Rabbihim min kulli amr"),
                ayah(97, 5, "سَلَامٌ هِيَ حَتَّىٰ مَطْلَعِ الْفَجْرِ", "Peace it is until the emergence of dawn.", "Salamun hiya hatta matla'il-fajr")
            )
            103 -> listOf(
                ayah(103, 1, "وَالْعَصْرِ", "By time,", "Wal-'Asr"),
                ayah(103, 2, "إِنَّ الْإِنسَانَ لَفِي خُسْرٍ", "Indeed, mankind is in loss,", "Innal-insana lafee khusr"),
                ayah(103, 3, "إِلَّا الَّذِينَ آمَنُوا وَعَمِلُوا الصَّالِحَاتِ وَتَوَاصَوْا بِالْحَقِّ وَتَوَاصَوْا بِالصَّبْرِ", "Except for those who have believed and done righteous deeds and advised each other to truth and advised each other to patience.", "Illal-ladheena amanoo wa 'amilus-salihati wa tawassaw bil-haqqi wa tawassaw bis-sabr")
            )
            105 -> listOf(
                ayah(105, 1, "أَلَمْ تَرَ كَيْفَ فَعَلَ رَبُّكَ بِأَصْحَابِ الْفِيلِ", "Have you not considered, [O Muhammad], how your Lord dealt with the companions of the elephant?", "Alam tara kayfa fa'ala Rabbuka bi-ashabil-feel"),
                ayah(105, 2, "أَلَمْ يَجْعَلْ كَيْدَهُمْ فِي تَضْلِيلٍ", "Did He not make their plan into misguidance?", "Alam yaj'al kaydahum fee tadleel"),
                ayah(105, 3, "وَأَرْسَلَ عَلَيْهِمْ طَيْرًا أَبَابِيلَ", "And He sent against them birds in flocks,", "Wa arsala 'alayhim tayran ababeel"),
                ayah(105, 4, "تَرْمِيهِم بِحِجَارَةٍ مِّن سِجِّيلٍ", "Striking them with stones of hard clay,", "Tarmeehim bihijaratim-min sijjeel"),
                ayah(105, 5, "فَجَعَلَهُمْ كَعَصْفٍ مَّأْكُولٍ", "And He made them like eaten straw.", "Faja'alahum ka'asfim-ma'kool")
            )
            106 -> listOf(
                ayah(106, 1, "لِإِيلَافِ قُرَيْشٍ", "For the accustomed security of the Quraysh -", "Li-eelafi Quraysh"),
                ayah(106, 2, "إِيلَافِهِمْ رِحْلَةَ الشِّتَاءِ وَالصَّيْفِ", "Their accustomed security [in] the caravan of winter and summer -", "Eelafihim rihlatash-shita'i was-sayf"),
                ayah(106, 3, "فَلْيَعْبُدُوا رَبَّ هَٰذَا الْبَيْتِ", "Let them worship the Lord of this House,", "Falya'budoo Rabba hadhal-bayt"),
                ayah(106, 4, "الَّذِي أَطْعَمَهُم مِّن جُوعٍ وَآمَنَهُم مِّنْ خَوْفٍ", "Who has fed them, [saving them] from hunger and made them safe, [saving them] from fear.", "Alladhee at'amahum-min joo'in wa amanahum-min khawf")
            )
            107 -> listOf(
                ayah(107, 1, "أَرَأَيْتَ الَّذِي يُكَذِّبُ بِالدِّينِ", "Have you seen the one who denies the Recompense?", "Ara'aytal-ladhee yukadhdhibu bid-deen"),
                ayah(107, 2, "فَذَٰلِكَ الَّذِي يَدُعُّ الْيَتِيمَ", "For that is the one who drives away the orphan", "Fadhalikal-ladhee yadu''ul-yateem"),
                ayah(107, 3, "وَلَا يَحُضُّ عَلَىٰ طَعَامِ الْمِسْكِينِ", "And does not encourage the feeding of the poor.", "Wa la yahuddu 'ala ta'amil-miskeen"),
                ayah(107, 4, "فَوَيْلٌ لِّلْمُصَلِّينَ", "So woe to those who pray", "Fawaylul-lil-musalleen"),
                ayah(107, 5, "الَّذِينَ هُمْ عَن صَلَاتِهِمْ سَاهُونَ", "[But] who are heedless of their prayer -", "Alladheena hum 'an salatihim sahoon"),
                ayah(107, 6, "الَّذِينَ هُمْ يُرَاءُونَ", "Those who make show [of their deeds]", "Alladheena hum yura'oon"),
                ayah(107, 7, "وَيَمْنَعُونَ الْمَاعُونَ", "And withhold [simple] assistance.", "Wa yamna'oonal-ma'oon")
            )
            108 -> listOf(
                ayah(108, 1, "إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ", "Indeed, We have granted you, [O Muhammad], al-Kawthar.", "Inna a'taynaka al-kawthar"),
                ayah(108, 2, "فَصَلِّ لِرَبِّكَ وَانْحَرْ", "So pray to your Lord and sacrifice [to Him alone].", "Fa-salli li-Rabbika wan-har"),
                ayah(108, 3, "إِنَّ شَانِئَكَ هُوَ الْأَبْتَرُ", "Indeed, your enemy is the one cut off.", "Inna shani'aka huwal-abtar")
            )
            109 -> listOf(
                ayah(109, 1, "قُلْ يَا أَيُّهَا الْكَافِرُونَ", "Say, \"O disbelievers,", "Qul ya ayyuhal-kafiroon"),
                ayah(109, 2, "لَا أَعْبُدُ مَا تَعْبُدُونَ", "I do not worship what you worship.", "La a'budu ma ta'budoon"),
                ayah(109, 3, "وَلَا أَنتُمْ عَابِدُونَ مَا أَعْبُدُ", "Nor are you worshippers of what I worship.", "Wa la antum 'abidoona ma a'bud"),
                ayah(109, 4, "وَلَا أَنَا عَابِدٌ مَّا عَبَدتُّمْ", "Nor will I be a worshipper of what you worship.", "Wa la ana 'abidum-ma 'abattum"),
                ayah(109, 5, "وَلَا أَنتُمْ عَابِدُونَ مَا أَعْبُدُ", "Nor will you be worshippers of what I worship.", "Wa la antum 'abidoona ma a'bud"),
                ayah(109, 6, "لَكُمْ دِينُكُمْ وَلِيَ دِينِ", "For you is your religion, and for me is my religion.\"", "Lakum deenukum wa liya deen")
            )
            110 -> listOf(
                ayah(110, 1, "إِذَا جَاءَ نَصْرُ اللَّهِ وَالْفَتْحُ", "When the victory of Allah has come and the conquest,", "Idha ja'a nasrul-lahi wal-fath"),
                ayah(110, 2, "وَرَأَيْتَ النَّاسَ يَدْخُلُونَ فِي دِينِ اللَّهِ أَفْوَاجًا", "And you see the people entering into the religion of Allah in multitudes,", "Wa ra'aytan-nasa yadkhuloona fee deenil-lahi afwaja"),
                ayah(110, 3, "فَسَبِّحْ بِحَمْدِ رَبِّكَ وَاسْتَغْفِرْهُ ۚ إِنَّهُ كَانَ تَوَّابًا", "Then exalt [Him] with praise of your Lord and ask forgiveness of Him. Indeed, He is ever Accepting of repentance.", "Fasabbih bihamdi Rabbika wastaghfirh, innahu kana tawwaba")
            )
            111 -> listOf(
                ayah(111, 1, "تَبَّتْ يَدَا أَبِي لَهَبٍ وَتَبَّ", "May the hands of Abu Lahab be ruined, and ruined is he.", "Tabbat yada Abee Lahabiw-wa tabb"),
                ayah(111, 2, "مَا أَغْنَىٰ عَنْهُ مَالُهُ وَمَا كَسَبَ", "His wealth will not avail him or that which he gained.", "Ma aghna 'anhu maluhu wa ma kasab"),
                ayah(111, 3, "سَيَصْلَىٰ نَارًا ذَاتَ لَهَبٍ", "He will [enter to] burn in a Fire of [blazing] flame", "Sayasla naran dhata lahab"),
                ayah(111, 4, "وَامْرَأَتُهُ حَمَّالَةَ الْحَطَبِ", "And his wife [as well] - the carrier of firewood.", "Wamra'atuhu hammalatal-hatab"),
                ayah(111, 5, "فِي جِيدِهَا حَبْلٌ مِّن مَّسَدٍ", "Around her neck is a rope of [twisted] fiber.", "Fee jeediha hablum-mim-masad")
            )
            112 -> listOf(
                ayah(112, 1, "قُلْ هُوَ اللَّهُ أَحَدٌ", "Say, \"He is Allah, [who is] One,", "Qul Huwal-lahu Ahad"),
                ayah(112, 2, "اللَّهُ الصَّمَدُ", "Allah, the Eternal Refuge.", "Allahus-Samad"),
                ayah(112, 3, "لَمْ يَلِدْ وَلَمْ يُولَدْ", "He neither begets nor is born,", "Lam yalid wa lam yoolad"),
                ayah(112, 4, "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ", "Nor is there to Him any equivalent.\"", "Wa lam yakul-lahu kufuwan ahad")
            )
            113 -> listOf(
                ayah(113, 1, "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ", "Say, \"I seek refuge in the Lord of daybreak", "Qul a'oodhu bi-Rabbil-falaq"),
                ayah(113, 2, "مِن شَرِّ مَا خَلَقَ", "From the evil of that which He created", "Min sharri ma khalaq"),
                ayah(113, 3, "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ", "And from the evil of darkness when it settles", "Wa min sharri ghasiqin idha waqab"),
                ayah(113, 4, "وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ", "And from the evil of the blowers in knots", "Wa min sharrin-naffathati fil-'uqad"),
                ayah(113, 5, "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ", "And from the evil of an envier when he envies.\"", "Wa min sharri hasidin idha hasad")
            )
            114 -> listOf(
                ayah(114, 1, "قُلْ أَعُوذُ بِرَبِّ النَّاسِ", "Say, \"I seek refuge in the Lord of mankind,", "Qul a'oodhu bi-Rabbin-nas"),
                ayah(114, 2, "مَلِكِ النَّاسِ", "The Sovereign of mankind.", "Malikin-nas"),
                ayah(114, 3, "إِلَٰهِ النَّاسِ", "The God of mankind,", "Ilahin-nas"),
                ayah(114, 4, "مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ", "From the evil of the retreating whisperer -", "Min sharril-waswasil-khannas"),
                ayah(114, 5, "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ", "Who whispers into the breasts of mankind -", "Alladhee yuwaswisu fee sudoorin-nas"),
                ayah(114, 6, "مِنَ الْجِنَّةِ وَالنَّاسِ", "From among the jinn and mankind.\"", "Minal-jinnati wan-nas")
            )
            else -> emptyList()
        }
    }
}
