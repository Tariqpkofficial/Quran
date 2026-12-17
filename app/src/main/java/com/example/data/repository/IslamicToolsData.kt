package com.example.data.repository

import com.example.data.model.AllahName
import com.example.data.model.IslamicEvent
import com.example.data.model.TajweedRule

object IslamicToolsData {

    val allahNames: List<AllahName> = listOf(
        AllahName(1, "الرَّحْمَنُ", "Ar-Rahman", "The Most Gracious", "The All-Compassionate who wills goodness and mercy for all his creation.", "Mercy"),
        AllahName(2, "الرَّحِيمُ", "Ar-Raheem", "The Most Merciful", "The Bestower of unending mercy especially to those who believe and act righteously.", "Mercy"),
        AllahName(3, "المَلِكُ", "Al-Malik", "The King / Sovereign", "The Absolute Ruler and Master of the entire universe.", "Majesty"),
        AllahName(4, "القُدُّوسُ", "Al-Quddus", "The Most Holy", "The Pure One, free from all imperfections, defects, and shortcomings.", "Majesty"),
        AllahName(5, "السَّلَامُ", "As-Salam", "The Source of Peace", "The Giver of peace, serenity, and security to hearts and the world.", "Peace"),
        AllahName(6, "المُؤْمِنُ", "Al-Mu'min", "The Guardian of Faith", "The Inspirer of faith and Guarantor of security and promises.", "Faith"),
        AllahName(7, "المُهَيْمِنُ", "Al-Muhaymin", "The Protector / Overseer", "The Watcher over all things, the Preserver and Protector of all.", "Protection"),
        AllahName(8, "العَزِيزُ", "Al-Aziz", "The Almighty / All-Powerful", "The Eminent, Invincible, and Unconquerable in might and glory.", "Majesty"),
        AllahName(9, "الجَبَّارُ", "Al-Jabbar", "The Restorer / Compeller", "The One who mends the broken, repairs hearts, and executes His will.", "Power"),
        AllahName(10, "المُتَكَبِّرُ", "Al-Mutakabbir", "The Supreme / Majestic", "The Dominant and Majestic, to whom alone all true greatness belongs.", "Majesty"),
        AllahName(11, "الخَالِقُ", "Al-Khaliq", "The Creator", "The Creator who brings everything from non-existence into existence.", "Creation"),
        AllahName(12, "البَارِئُ", "Al-Bari", "The Maker of Order", "The Maker who shapes each creation with precision and proportion.", "Creation"),
        AllahName(13, "المُصَوِّرُ", "Al-Musawwir", "The Fashioner of Forms", "The Bestower of unique forms, features, and colors to all beings.", "Creation"),
        AllahName(14, "الغَفَّارُ", "Al-Ghaffar", "The All-Forgiving", "The One who repeatedly forgives sins and conceals human faults.", "Forgiveness"),
        AllahName(15, "القَهَّارُ", "Al-Qahhar", "The Subduer", "The Subduer of all creation, before whose majesty all surrender.", "Power"),
        AllahName(16, "الوَهَّابُ", "Al-Wahhab", "The Bestower", "The Giver of boundless gifts and blessings without expecting any return.", "Generosity"),
        AllahName(17, "الرَّزَّاقُ", "Ar-Razzaq", "The Provider", "The Provider of sustenance, nourishment, and livelihood to all.", "Sustenance"),
        AllahName(18, "الفَتَّاحُ", "Al-Fattah", "The Opener / Judge", "The Opener of all closed doors, victories, knowledge, and righteous paths.", "Wisdom"),
        AllahName(19, "العَلِيمُ", "Al-Alim", "The All-Knowing", "The Omniscient who knows everything manifest and hidden across eternity.", "Knowledge"),
        AllahName(20, "القَابِضُ", "Al-Qabid", "The Withholder / Constrictor", "The One who withholds sustenance or expands it according to Divine Wisdom.", "Wisdom"),
        AllahName(21, "البَاسِطُ", "Al-Basit", "The Expander", "The One who expands hearts, provisions, and blessings abundantly.", "Sustenance"),
        AllahName(22, "الخَافِضُ", "Al-Khafid", "The Abaser", "The One who humbles the arrogant and lowers the unjust.", "Justice"),
        AllahName(23, "الرَّافِعُ", "Ar-Rafi", "The Exalter", "The One who elevates the righteous and exalts ranks in this life and the hereafter.", "Honor"),
        AllahName(24, "المُعِزُّ", "Al-Mu'izz", "The Bestower of Honor", "The Giver of true honor, dignity, and victory to whom He wills.", "Honor"),
        AllahName(25, "المُذِلُّ", "Al-Muzill", "The Dishonorer", "The One who leaves the haughty in dishonor and humiliation.", "Justice"),
        AllahName(26, "السَّمِيعُ", "As-Sami", "The All-Hearing", "The One who hears every whispered prayer, thought, and vocal sound.", "Omnipresence"),
        AllahName(27, "البَصِيرُ", "Al-Baseer", "The All-Seeing", "The One whose sight encompasses every particle in the heavens and the earth.", "Omnipresence"),
        AllahName(28, "الحَكَمُ", "Al-Hakam", "The Supreme Judge", "The Impartial Judge whose decree is final, just, and absolute.", "Justice"),
        AllahName(29, "العَدْلُ", "Al-Adl", "The Utterly Just", "The Embodiment of perfect, equitable, and flawless justice.", "Justice"),
        AllahName(30, "اللَّطِيفُ", "Al-Lateef", "The Subtly Kind", "The Gracious, Subtle One who delivers blessings in unnoticed, miraculous ways.", "Mercy"),
        AllahName(31, "الخَبِيرُ", "Al-Khabeer", "The All-Aware", "The Acquainted who knows the deepest secrets and inner realities.", "Knowledge"),
        AllahName(32, "الحَلِيمُ", "Al-Haleem", "The Forbearing", "The Clement One who does not rush to punish and grants time to repent.", "Patience"),
        AllahName(33, "العَظِيمُ", "Al-Azeem", "The Magnificent", "The Infinite in glory, power, majesty, and dignity.", "Majesty"),
        AllahName(34, "الغَفُورُ", "Al-Ghafoor", "The All-Forgiving", "The Vast in forgiveness, erasing guilt and purifying souls.", "Forgiveness"),
        AllahName(35, "الشَّكُورُ", "Ash-Shakoor", "The Most Appreciative", "The One who rewards even the smallest sincere good deed with endless bounty.", "Generosity"),
        AllahName(36, "العَلِيُّ", "Al-Aliyy", "The Most High", "The Exalted above all comparison, description, and deficiency.", "Majesty"),
        AllahName(37, "الكَبِيرُ", "Al-Kabeer", "The Most Great", "The Greatest in essence, attributes, and sovereignty.", "Majesty"),
        AllahName(38, "الحَفِيظُ", "Al-Hafeez", "The Preserver", "The Guardian who protects all creatures and preserves deeds for reckoning.", "Protection"),
        AllahName(39, "المُقِيتُ", "Al-Muqeet", "The Sustainer", "The Nourisher who supplies physical and spiritual nourishment.", "Sustenance"),
        AllahName(40, "الحَسِيبُ", "Al-Haseeb", "The Reckoner", "The Sufficient One who calculates all affairs and suffices the reliant.", "Sufficiency"),
        AllahName(41, "الجَلِيلُ", "Al-Jaleel", "The Majestic", "The Splendid and Sublime in majesty and perfection.", "Majesty"),
        AllahName(42, "الكَرِيمُ", "Al-Kareem", "The Most Generous", "The Bountiful and Noble who bestows blessings continuously.", "Generosity"),
        AllahName(43, "الرَّقِيبُ", "Ar-Raqeeb", "The Watchful", "The Ever-Observant who is never absent from any part of existence.", "Omnipresence"),
        AllahName(44, "المُجِيبُ", "Al-Mujeeb", "The Responsive", "The Answerer of supplications and calls of the distressed.", "Mercy"),
        AllahName(45, "الوَاسِعُ", "Al-Wasi", "The All-Encompassing", "The Boundless in capacity, knowledge, mercy, and provision.", "Wisdom"),
        AllahName(46, "الحَكِيمُ", "Al-Hakeem", "The All-Wise", "The Possessor of supreme wisdom in all laws, actions, and destiny.", "Wisdom"),
        AllahName(47, "الوَدُودُ", "Al-Wadood", "The Loving", "The Source of pure, unconditional love who loves His righteous servants.", "Love"),
        AllahName(48, "المَجِيدُ", "Al-Majeed", "The Most Glorious", "The Glorified in grandeur, noble deeds, and boundless benevolence.", "Majesty"),
        AllahName(49, "البَاعِثُ", "Al-Ba'ith", "The Resurrector", "The One who awakens the dead from their graves on the Day of Judgment.", "Power"),
        AllahName(50, "الشَّهِيدُ", "Ash-Shaheed", "The Witness", "The Ultimate Witness who beholds all that happens everywhere.", "Omnipresence"),
        AllahName(51, "الحَقُّ", "Al-Haqq", "The Truth", "The Absolute Reality whose existence and promises are undeniably true.", "Truth"),
        AllahName(52, "الوَكِيلُ", "Al-Wakeel", "The Trustee", "The Dependable Guardian upon whom all affairs are best entrusted.", "Trust"),
        AllahName(53, "القَوِيُّ", "Al-Qawiyy", "The All-Strong", "The Possessor of unyielding, inexhaustible physical and spiritual power.", "Power"),
        AllahName(54, "المَتِينُ", "Al-Mateen", "The Firm", "The Steadfast and Unshakable whose strength never wavers.", "Power"),
        AllahName(55, "الوَلِيُّ", "Al-Waliyy", "The Protecting Friend", "The Loving Helper, Guardian, and Patron of the righteous believers.", "Protection"),
        AllahName(56, "الحَمِيدُ", "Al-Hameed", "The Praiseworthy", "The One worthy of all praise and gratitude in every circumstance.", "Praise"),
        AllahName(57, "المُحْصِي", "Al-Muhsi", "The Accounter", "The One who counts and records every single breath and dust particle.", "Knowledge"),
        AllahName(58, "المُبْدِئُ", "Al-Mubdi", "The Originator", "The Initiator who created all existence from nothingness.", "Creation"),
        AllahName(59, "المُعِيدُ", "Al-Mu'eed", "The Restorer", "The One who repeats creation and recreates beings after death.", "Creation"),
        AllahName(60, "المُحْيِي", "Al-Muhyee", "The Giver of Life", "The Creator of life who infuses souls into bodies and revitalizes hearts.", "Life"),
        AllahName(61, "المُمِيتُ", "Al-Mumeet", "The Creator of Death", "The One who decrees death to all mortal beings when their time is reached.", "Life"),
        AllahName(62, "الحَيُّ", "Al-Hayy", "The Ever-Living", "The Eternal Living One who never dies and needs neither sleep nor rest.", "Life"),
        AllahName(63, "القَيُّومُ", "Al-Qayyoom", "The Self-Subsisting", "The Sustainer of all life upon whom the entire cosmos depends.", "Life"),
        AllahName(64, "الوَاجِدُ", "Al-Wajid", "The Finder / Resourceful", "The One who lacks nothing and finds whatever He wills instantly.", "Sufficiency"),
        AllahName(65, "المَاجِدُ", "Al-Majid", "The Noble", "The Magnificent in nobility, generosity, and splendor.", "Majesty"),
        AllahName(66, "الوَاحِدُ", "Al-Wahid", "The Unique One", "The Sole One with no partner, peer, or equal in any attribute.", "Oneness"),
        AllahName(67, "الأَحَدُ", "Al-Ahad", "The Indivisible", "The Absolute Unity who is uniquely single and eternal.", "Oneness"),
        AllahName(68, "الصَّمَدُ", "As-Samad", "The Eternal Refuge", "The Self-Sufficient upon whom all creation depends for every need.", "Sufficiency"),
        AllahName(69, "القَادِرُ", "Al-Qadir", "The Omnipotent", "The Able to do anything with absolute, boundless capability.", "Power"),
        AllahName(70, "المُقْتَدِرُ", "Al-Muqtadir", "The Creator of All Power", "The All-Powerful Determinant who executes destiny flawlessly.", "Power"),
        AllahName(71, "المُقَدِّمُ", "Al-Muqaddim", "The Advancer", "The One who brings forward what He wills in time and honor.", "Wisdom"),
        AllahName(72, "المُؤَخِّرُ", "Al-Mu'akhkhir", "The Delayer", "The One who sets back and delays according to divine wisdom.", "Wisdom"),
        AllahName(73, "الأَوَّلُ", "Al-Awwal", "The First", "The First before whom there was nothing, without beginning.", "Eternity"),
        AllahName(74, "الآخِرُ", "Al-Akhir", "The Last", "The Last who remains after everything perishes, without end.", "Eternity"),
        AllahName(75, "الظَّاهِرُ", "Az-Zahir", "The Manifest", "The Evident whose signs and existence are manifest across the universe.", "Omnipresence"),
        AllahName(76, "البَاطِنُ", "Al-Batin", "The Hidden", "The Unseen who is hidden from sight yet closer than the jugular vein.", "Omnipresence"),
        AllahName(77, "الوَالِي", "Al-Waali", "The Governor / Ruler", "The Sole Governor who orchestrates every cosmic event.", "Sovereignty"),
        AllahName(78, "المُتَعَالِي", "Al-Muta'ali", "The Supreme Exalted", "The Supremely Exalted above every human comprehension.", "Majesty"),
        AllahName(79, "البَرُّ", "Al-Barr", "The Source of All Goodness", "The Beneficent, Kind One who bestows goodness to His creatures.", "Generosity"),
        AllahName(80, "التَّوَّابُ", "At-Tawwab", "The Acceptor of Repentance", "The Ever-Forgiving who welcomes back all who sincerely repent.", "Forgiveness"),
        AllahName(81, "المُنْتَقِمُ", "Al-Muntaqim", "The Avenger", "The Just Retributor who justly punishes tyrants and oppressors.", "Justice"),
        AllahName(82, "العَفُوُّ", "Al-Afuww", "The Pardoner", "The Pardoner who completely obliterates sins as if they never occurred.", "Forgiveness"),
        AllahName(83, "الرَّؤُوفُ", "Ar-Ra'oof", "The Most Compassionate", "The Extremely Gentle and Compassionate towards all creatures.", "Mercy"),
        AllahName(84, "مَالِكُ المُلْكِ", "Malik-ul-Mulk", "Owner of All Dominion", "The Sovereign Owner of all kingdoms, planets, and realms.", "Sovereignty"),
        AllahName(85, "ذُو الجَلَالِ وَالإِكْرَامِ", "Dhul-Jalali wal-Ikram", "Lord of Glory and Honor", "The Lord of utter Majesty, Grandeur, and supreme Generosity.", "Majesty"),
        AllahName(86, "المُقْسِطُ", "Al-Muqsit", "The Equitable", "The Perfectly Just who guarantees equity for the wronged.", "Justice"),
        AllahName(87, "الجَامِعُ", "Al-Jami", "The Gatherer", "The One who gathers all humanity upon the Day of Resurrection.", "Justice"),
        AllahName(88, "الغَنِيُّ", "Al-Ghaniyy", "The Self-Sufficient", "The Rich who needs nothing, while all of creation is needy of Him.", "Sufficiency"),
        AllahName(89, "المُغْنِي", "Al-Mughni", "The Enricher", "The Enricher who bestows wealth, faith, and contentment upon whom He wills.", "Sustenance"),
        AllahName(90, "المَانِعُ", "Al-Mani", "The Preventer", "The Withholder whose prevention is rooted in protection and wisdom.", "Wisdom"),
        AllahName(91, "الضَّارُّ", "Ad-Darr", "The Afflicter", "The One under whose decree tests and harm occur to purify or try souls.", "Wisdom"),
        AllahName(92, "النَّافِعُ", "An-Nafi", "The Benefactor", "The Source of all real benefit, cure, prosperity, and joy.", "Generosity"),
        AllahName(93, "النُّورُ", "An-Noor", "The Light", "The Light of the heavens and earth who guides souls out of darkness.", "Guidance"),
        AllahName(94, "الهَادِي", "Al-Hadi", "The Guide", "The Supreme Guide who leads hearts to truth and righteous paths.", "Guidance"),
        AllahName(95, "البَدِيعُ", "Al-Badi", "The Incomparable Originator", "The Incomparable Architect who creates marvelous things without prior model.", "Creation"),
        AllahName(96, "البَاقِي", "Al-Baqi", "The Everlasting", "The Eternal One who remains forever when all else ceases to exist.", "Eternity"),
        AllahName(97, "الوَارِثُ", "Al-Warith", "The Supreme Inheritor", "The True Inheritor of all realms after the demise of creation.", "Eternity"),
        AllahName(98, "الرَّشِيدُ", "Ar-Rasheed", "The Infallible Teacher / Righteous Guide", "The Wise Director whose decrees and actions are all right and true.", "Wisdom"),
        AllahName(99, "الصَّبُورُ", "As-Saboor", "The Most Patient", "The Patient who does not hasten in judgment and acts with perfect composure.", "Patience")
    )

    val islamicEvents: List<IslamicEvent> = listOf(
        IslamicEvent(
            id = "ramadan",
            name = "Holy Month of Ramadan",
            arabicName = "شَهْرُ رَمَضَانَ المُبَارَك",
            hijriDate = "1 Ramadan 1447 AH",
            description = "The month of intensive fasting, Quranic recitation, Taraweeh prayers, and deep spiritual purification.",
            daysUntil = 18,
            category = "Fasting & Worship"
        ),
        IslamicEvent(
            id = "laylatul_qadr",
            name = "Laylat al-Qadr (Night of Power)",
            arabicName = "لَيْلَةُ القَدْرِ",
            hijriDate = "27 Ramadan 1447 AH",
            description = "A night better than a thousand months (83 years). Angelic descent and forgiveness of lifetime sins.",
            daysUntil = 45,
            category = "Sacred Night"
        ),
        IslamicEvent(
            id = "eid_fitr",
            name = "Eid al-Fitr",
            arabicName = "عِيدُ الفِطْرِ السَّعِيد",
            hijriDate = "1 Shawwal 1447 AH",
            description = "The joyful festival marking the successful completion of the blessed month of Ramadan.",
            daysUntil = 48,
            category = "Eid Festival"
        ),
        IslamicEvent(
            id = "arafah",
            name = "Day of Arafah",
            arabicName = "يَوْمُ عَرَفَة",
            hijriDate = "9 Dhul-Hijjah 1447 AH",
            description = "The pinnacle of Hajj pilgrimage. Fasting on this day expiates sins of the previous and coming year.",
            daysUntil = 114,
            category = "Hajj & Fasting"
        ),
        IslamicEvent(
            id = "eid_adha",
            name = "Eid al-Adha",
            arabicName = "عِيدُ الأَضْحَى المُبَارَك",
            hijriDate = "10 Dhul-Hijjah 1447 AH",
            description = "The Festival of Sacrifice commemorating Prophet Ibrahim's (AS) devotion, with Qurbani and Takbeeraat.",
            daysUntil = 115,
            category = "Eid Festival"
        ),
        IslamicEvent(
            id = "hijri_new_year",
            name = "Islamic New Year (1 Muharram)",
            arabicName = "رَأْسُ السَّنَةِ الهِجْرِيَّة",
            hijriDate = "1 Muharram 1448 AH",
            description = "Commemoration of the historic migration (Hijrah) of Prophet Muhammad (PBUH) from Makkah to Madinah.",
            daysUntil = 145,
            category = "Sacred Month"
        ),
        IslamicEvent(
            id = "ashura",
            name = "Day of Ashura (10 Muharram)",
            arabicName = "يَوْمُ عَاشُورَاء",
            hijriDate = "10 Muharram 1448 AH",
            description = "Day Prophet Musa (AS) was delivered from Pharaoh. Recommended day of fasting.",
            daysUntil = 155,
            category = "Sunnah Fast"
        ),
        IslamicEvent(
            id = "isra_miraj",
            name = "Al-Isra' wal-Mi'raj",
            arabicName = "الإِسْرَاءُ وَالمِعْرَاج",
            hijriDate = "27 Rajab 1448 AH",
            description = "The miraculous Night Journey to Jerusalem and Ascension through the seven heavens where 5 daily prayers were gifted.",
            daysUntil = 310,
            category = "Prophetic Miracle"
        ),
        IslamicEvent(
            id = "mid_shaban",
            name = "Nisf Sha'ban (Night of Forgiveness)",
            arabicName = "لَيْلَةُ النِّصْفِ مِنْ شَعْبَان",
            hijriDate = "15 Sha'ban 1448 AH",
            description = "A blessed night of supplication, seeking divine forgiveness and preparation for Ramadan.",
            daysUntil = 328,
            category = "Sacred Night"
        )
    )

    val tajweedRules: List<TajweedRule> = listOf(
        TajweedRule(
            name = "Ghunnah (Nasalization)",
            arabicName = "الغُنَّة",
            description = "A pleasant nasal sound produced through the nasal cavity for a duration of 2 counts when Nun or Meem carries a Shaddah (نّ or مّ).",
            exampleArabic = "إِنَّ الَّذِينَ آمَنُوا • عَمَّ يَتَسَاءَلُونَ",
            exampleSurah = "Surah Al-Baqarah & Surah An-Naba",
            colorHex = "#FF8F00"
        ),
        TajweedRule(
            name = "Qalqalah (Echo / Bounce)",
            arabicName = "القَلْقَلَة",
            description = "Vibration or echoing sound when pronouncing the 5 Qalqalah letters (ق ط ب ج د - Qutb Jad) when carrying a Sukoon or stopping.",
            exampleArabic = "قُلْ هُوَ اللَّهُ أَحَدٌ • الفَلَقِ • حَبْلٌ",
            exampleSurah = "Surah Al-Ikhlas & Surah Al-Falaq",
            colorHex = "#2E7D32"
        ),
        TajweedRule(
            name = "Idgham (Merging)",
            arabicName = "الإِدْغَام",
            description = "Merging a Nun Sakinah (نْ) or Tanween into one of the 6 letters of Yarmaloon (ي ر م ل و ن) with or without Ghunnah.",
            exampleArabic = "مَن يَقُولُ • غَفُورٌ رَّحِيمٌ • مِن مَّالٍ",
            exampleSurah = "Surah Al-Baqarah",
            colorHex = "#1565C0"
        ),
        TajweedRule(
            name = "Ikhfa (Concealment)",
            arabicName = "الإِخْفَاء",
            description = "Pronouncing Nun Sakinah or Tanween between Izhar and Idgham with Ghunnah for 2 counts before 15 specific letters.",
            exampleArabic = "مِن قَبْلُ • أَنفُسَكُمْ • رِزْقاً حَسَناً",
            exampleSurah = "Surah Al-Baqarah & Ali Imran",
            colorHex = "#6A1B9A"
        ),
        TajweedRule(
            name = "Madd (Elongation)",
            arabicName = "المَدّ",
            description = "Elongation of vowel sounds (Alif, Waw, Ya) from 2 to 6 counts depending on following Hamzah or Sukoon (Madd Lazim, Madd Muttasil, Madd Munfasil).",
            exampleArabic = "جَاءَ • السَّمَاءِ • الضَّالِّينَ",
            exampleSurah = "Surah Al-Fatihah & Surah An-Nasr",
            colorHex = "#C2185B"
        ),
        TajweedRule(
            name = "Iqlab (Conversion)",
            arabicName = "الإِقْلَاب",
            description = "Converting Nun Sakinah (نْ) or Tanween into a concealed Meem (م) with Ghunnah when followed by the letter Ba (ب).",
            exampleArabic = "مِن بَعْدِ • أَنۢبِئْهُم • سَمِيعٌ بَصِيرٌ",
            exampleSurah = "Surah Al-Baqarah & Luqman",
            colorHex = "#00838F"
        )
    )
}
