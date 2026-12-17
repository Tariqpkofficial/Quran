package com.example.data.repository

import com.example.data.model.DonationPlan
import com.example.data.model.HadithItem
import com.example.data.model.ReciterInfo
import com.example.data.model.TranslationEdition

object HadithData {

    val collections: List<String> = listOf(
        "All Collections",
        "40 Hadith Nawawi",
        "Sahih al-Bukhari",
        "Sahih Muslim",
        "Riyad as-Salihin",
        "Jami` at-Tirmidhi",
        "Sunan Abi Dawud"
    )

    val topicCategories: List<String> = listOf(
        "All Topics",
        "Faith & Tawheed",
        "Good Manners & Character",
        "Prayer & Worship",
        "Charity & Generosity",
        "Seeking Knowledge",
        "Patience & Gratitude",
        "Repentance & Mercy",
        "Brotherhood & Kindness",
        "Dhikr & Remembrance"
    )

    val authenticHadiths: List<HadithItem> = listOf(
        HadithItem(
            id = "nawawi_01",
            collectionName = "40 Hadith Nawawi",
            hadithNumber = "Hadith 1",
            chapter = "The Book of Intentions",
            narrator = "Narrated by 'Umar bin Al-Khattab (RA)",
            arabicText = "إِنَّمَا الأَعْمَالُ بِالنِّيَّاتِ، وَإِنَّمَا لِكُلِّ امْرِئٍ مَا نَوَى، فَمَنْ كَانَتْ هِجْرَتُهُ إِلَى اللَّهِ وَرَسُولِهِ فَهِجْرَتُهُ إِلَى اللَّهِ وَرَسُولِهِ، وَمَنْ كَانَتْ هِجْرَتُهُ لِدُنْيَا يُصِيبُهَا أَوِ امْرَأَةٍ يَنْكِحُهَا فَهِجْرَتُهُ إِلَى مَا هَاجَرَ إِلَيْهِ.",
            englishTranslation = "Actions are judged by intentions, and every person will get what he intended. So whoever emigrated for the sake of Allah and His Messenger, his emigration is for Allah and His Messenger; and whoever emigrated for worldly gain or to marry a woman, his emigration is for what he emigrated for.",
            urduTranslation = "اعمال کا دارومدار نیتوں پر ہے، اور ہر شخص کے لیے وہی ہے جس کی اس نے نیت کی۔",
            grade = "Sahih (Agreed Upon)",
            topicCategory = "Faith & Tawheed",
            commentary = "This profound Hadith is considered one of the pillars of Islam upon which all actions and sincerity depend."
        ),
        HadithItem(
            id = "nawawi_02",
            collectionName = "40 Hadith Nawawi",
            hadithNumber = "Hadith 2",
            chapter = "Hadith of Jibril (Islam, Iman & Ihsan)",
            narrator = "Narrated by 'Umar bin Al-Khattab (RA)",
            arabicText = "قَالَ: فَأَخْبِرْنِي عَنِ الإِحْسَانِ. قَالَ: «أَنْ تَعْبُدَ اللَّهَ كَأَنَّكَ تَرَاهُ، فَإِنْ لَمْ تَكُنْ تَرَاهُ فَإِنَّهُ يَرَاكَ».",
            englishTranslation = "He asked: 'Tell me about Ihsan (perfection of faith).' The Prophet (ﷺ) replied: 'It is to worship Allah as though you see Him, and even if you do not see Him, surely He sees you.'",
            urduTranslation = "احسان یہ ہے کہ تم اللہ کی عبادت اس طرح کرو گویا تم اسے دیکھ رہے ہو، اور اگر تم اسے نہیں دیکھ رہے تو وہ تمہیں دیکھ رہا ہے۔",
            grade = "Sahih Muslim",
            topicCategory = "Faith & Tawheed",
            commentary = "Ihsan represents the highest spiritual station in Islam: conscious awareness and presence before the Divine Creator."
        ),
        HadithItem(
            id = "bukhari_01",
            collectionName = "Sahih al-Bukhari",
            hadithNumber = "Book 66, Hadith 49",
            chapter = "Virtues of the Quran",
            narrator = "Narrated by 'Uthman bin 'Affan (RA)",
            arabicText = "خَيْرُكُمْ مَنْ تَعَلَّمَ الْقُرْآنَ وَعَلَّمَهُ.",
            englishTranslation = "The best among you are those who learn the Qur'an and teach it to others.",
            urduTranslation = "تم میں سب سے بہتر وہ ہے جو قرآن سیکھے اور اسے دوسروں کو سکھائے۔",
            grade = "Sahih al-Bukhari",
            topicCategory = "Seeking Knowledge",
            commentary = "Learning and disseminating the Holy Quran elevates a believer to the highest ranks of honor and virtue."
        ),
        HadithItem(
            id = "nawawi_13",
            collectionName = "40 Hadith Nawawi",
            hadithNumber = "Hadith 13",
            chapter = "Love for One's Brother",
            narrator = "Narrated by Anas bin Malik (RA)",
            arabicText = "لَا يُؤْمِنُ أَحَدُكُمْ حَتَّى يُحِبَّ لِأَخِيهِ مَا يُحِبُّ لِنَفْسِهِ.",
            englishTranslation = "None of you truly believes until he loves for his brother what he loves for himself.",
            urduTranslation = "تم میں سے کوئی شخص اس وقت تک سچا مومن نہیں ہو سکتا جب تک وہ اپنے بھائی کے لیے وہی پسند نہ کرے جو اپنے لیے پسند کرتا ہے۔",
            grade = "Sahih al-Bukhari & Muslim",
            topicCategory = "Brotherhood & Kindness",
            commentary = "Genuine faith cultivates selfless compassion, empathy, and joy in the well-being and success of fellow human beings."
        ),
        HadithItem(
            id = "bukhari_6018",
            collectionName = "Sahih al-Bukhari",
            hadithNumber = "Book 78, Hadith 49",
            chapter = "Good Manners & Righteousness",
            narrator = "Narrated by 'Abdullah bin 'Amr (RA)",
            arabicText = "إِنَّ مِنْ خِيَارِكُمْ أَحْسَنَكُمْ أَخْلاقًا.",
            englishTranslation = "The best amongst you are those who have the best manners and noble character.",
            urduTranslation = "تم میں سب سے بہترین لوگ وہ ہیں جن کے اخلاق سب سے اچھے ہیں۔",
            grade = "Sahih al-Bukhari",
            topicCategory = "Good Manners & Character",
            commentary = "Good character is the heaviest deed on the Scale of good deeds on the Day of Judgment."
        ),
        HadithItem(
            id = "muslim_2564",
            collectionName = "Sahih Muslim",
            hadithNumber = "Book 45, Hadith 43",
            chapter = "Allah's Mercy & Compassion",
            narrator = "Narrated by Abu Hurairah (RA)",
            arabicText = "إِنَّ اللَّهَ لَا يَنْظُرُ إِلَى صُوَرِكُمْ وَأَمْوَالِكُمْ، وَلَكِنْ يَنْظُرُ إِلَى قُلُوبِكُمْ وَأَعْمَالِكُمْ.",
            englishTranslation = "Verily, Allah does not look at your outward appearances or your wealth, but He looks at your hearts and your deeds.",
            urduTranslation = "اللہ تعالیٰ تمہاری صورتوں اور تمہارے مالوں کو نہیں دیکھتا، بلکہ تمہارے دلوں اور تمہارے اعمال کو دیکھتا ہے۔",
            grade = "Sahih Muslim",
            topicCategory = "Faith & Tawheed",
            commentary = "Inner purity of heart, humility, and sincerity transcend all material possessions and physical status."
        ),
        HadithItem(
            id = "muslim_223",
            collectionName = "Sahih Muslim",
            hadithNumber = "Book 2, Hadith 1",
            chapter = "Purification & Faith",
            narrator = "Narrated by Abu Malik Al-Ash'ari (RA)",
            arabicText = "الطُّهُورُ شَطْرُ الإِيمَانِ، وَالْحَمْدُ لِلَّهِ تَمْلأُ الْمِيزَانَ، وَسُبْحَانَ اللَّهِ وَالْحَمْدُ لِلَّهِ تَمْلآنِ مَا بَيْنَ السَّمَاوَاتِ وَالأَرْضِ.",
            englishTranslation = "Purity is half of faith, and 'Alhamdulillah' (Praise be to Allah) fills the Scale, and 'SubhanAllah' and 'Alhamdulillah' fill the space between the heavens and the earth.",
            urduTranslation = "پاکیزگی نصف ایمان ہے، اور الحمد للہ میزان کو بھر دیتا ہے۔",
            grade = "Sahih Muslim",
            topicCategory = "Prayer & Worship",
            commentary = "Cleanliness in both spiritual devotion and bodily hygiene holds supreme prominence in the life of a Muslim."
        ),
        HadithItem(
            id = "tirmidhi_1956",
            collectionName = "Jami` at-Tirmidhi",
            hadithNumber = "Hadith 1956",
            chapter = "Righteousness & Charity",
            narrator = "Narrated by Abu Dharr (RA)",
            arabicText = "تَبَسُّمُكَ فِي وَجْهِ أَخِيكَ لَكَ صَدَقَةٌ.",
            englishTranslation = "Your smiling in the face of your brother is charity for you.",
            urduTranslation = "اپنے بھائی کے چہرے پر دیکھ کر مسکرانا تمہارے لیے صدقہ ہے۔",
            grade = "Sahih (At-Tirmidhi)",
            topicCategory = "Charity & Generosity",
            commentary = "Charity in Islam extends beyond financial wealth to include kindness, warm smiles, comforting words, and removing harm."
        ),
        HadithItem(
            id = "riyad_55",
            collectionName = "Riyad as-Salihin",
            hadithNumber = "Hadith 55",
            chapter = "The Book of Patience",
            narrator = "Narrated by Suhaib Ar-Rumi (RA)",
            arabicText = "عَجَبًا لأَمْرِ الْمُؤْمِنِ إِنَّ أَمْرَهُ كُلَّهُ خَيْرٌ، وَلَيْسَ ذَاكَ لأَحَدٍ إِلاَّ لِلْمُؤْمِنِ: إِنْ أَصَابَتْهُ سَرَّاءُ شَكَرَ فَكَانَ خَيْرًا لَهُ، وَإِنْ أَصَابَتْهُ ضَرَّاءُ صَبَرَ فَكَانَ خَيْرًا لَهُ.",
            englishTranslation = "How wonderful is the case of a believer; there is good for him in everything! If prosperity attends him, he expresses gratitude to Allah and that is good for him; and if adversity befalls him, he endures it patiently and that is good for him.",
            urduTranslation = "مومن کا معاملہ بھی خوب ہے، اس کے ہر کام میں خیر ہے۔ اگر اسے خوشی پہنچے تو شکر کرتا ہے اور اگر تکلیف پہنچے تو صبر کرتا ہے۔",
            grade = "Sahih Muslim",
            topicCategory = "Patience & Gratitude",
            commentary = "The believer maintains contentment, balance, and unwavering serenity through every turn of destiny."
        ),
        HadithItem(
            id = "nawawi_15",
            collectionName = "40 Hadith Nawawi",
            hadithNumber = "Hadith 15",
            chapter = "Speech and Hospitality",
            narrator = "Narrated by Abu Hurairah (RA)",
            arabicText = "مَنْ كَانَ يُؤْمِنُ بِاللَّهِ وَالْيَوْمِ الآخِرِ فَلْيَقُلْ خَيْرًا أَوْ لِيَصْمُتْ، وَمَنْ كَانَ يُؤْمِنُ بِاللَّهِ وَالْيَوْمِ الآخِرِ فَلْيُكْرِمْ جَارَهُ، وَمَنْ كَانَ يُؤْمِنُ بِاللَّهِ وَالْيَوْمِ الآخِرِ فَلْيُكْرِمْ ضَيْفَهُ.",
            englishTranslation = "Whoever believes in Allah and the Last Day should speak good or remain silent; whoever believes in Allah and the Last Day should honor his neighbor; and whoever believes in Allah and the Last Day should honor his guest.",
            urduTranslation = "جو شخص اللہ اور یوم آخرت پر ایمان رکھتا ہے وہ اچھی بات کہے یا خاموش رہے، اور اپنے پڑوسی اور مہمان کی عزت کرے۔",
            grade = "Sahih al-Bukhari & Muslim",
            topicCategory = "Good Manners & Character",
            commentary = "Guarding the tongue and extending gracious hospitality are direct reflections of sound faith in God."
        ),
        HadithItem(
            id = "muslim_2699",
            collectionName = "Sahih Muslim",
            hadithNumber = "Book 48, Hadith 38",
            chapter = "Virtue of Seeking Knowledge",
            narrator = "Narrated by Abu Hurairah (RA)",
            arabicText = "مَنْ سَلَكَ طَرِيقًا يَلْتَمِسُ فِيهِ عِلْمًا، سَهَّلَ اللَّهُ لَهُ بِهِ طَرِيقًا إِلَى الْجَنَّةِ.",
            englishTranslation = "Whoever treads a path seeking knowledge, Allah will make easy for him a path to Paradise.",
            urduTranslation = "جو شخص علم کی تلاش میں کسی راستے پر چلتا ہے، اللہ اس کے لیے جنت کا راستہ آسان کر دیتا ہے۔",
            grade = "Sahih Muslim",
            topicCategory = "Seeking Knowledge",
            commentary = "Seeking beneficial knowledge transforms every study session into an act of eternal devotion."
        ),
        HadithItem(
            id = "muslim_1631",
            collectionName = "Sahih Muslim",
            hadithNumber = "Book 25, Hadith 20",
            chapter = "The Book of Bequests (Sadaqah Jariyah)",
            narrator = "Narrated by Abu Hurairah (RA)",
            arabicText = "إِذَا مَاتَ الإِنْسَانُ انْقَطَعَ عَنْهُ عَمَلُهُ إِلاَّ مِنْ ثَلاَثَةٍ: إِلاَّ مِنْ صَدَقَةٍ جَارِيَةٍ، أَوْ عِلْمٍ يُنْتَفَعُ بِهِ، أَوْ وَلَدٍ صَالِحٍ يَدْعُو لَهُ.",
            englishTranslation = "When a person dies, all their deeds come to an end except for three: ongoing charity (Sadaqah Jariyah), beneficial knowledge, or a righteous child who prays for them.",
            urduTranslation = "جب انسان فوت ہو جاتا ہے تو اس کے اعمال کا سلسلہ ختم ہو جاتا ہے سوائے تین چیزوں کے: صدقہ جاریہ، نفع بخش علم، یا نیک اولاد جو اس کے لیے دعا کرے۔",
            grade = "Sahih Muslim",
            topicCategory = "Charity & Generosity",
            commentary = "Ongoing righteous works leave enduring blessings that continue replenishing the scales of reward perpetually."
        ),
        HadithItem(
            id = "bukhari_6407",
            collectionName = "Sahih al-Bukhari",
            hadithNumber = "Book 80, Hadith 104",
            chapter = "Virtues of Dhikr",
            narrator = "Narrated by Abu Hurairah (RA)",
            arabicText = "كَلِمَتَانِ خَفِيفَتَانِ عَلَى اللِّسَانِ، ثَقِيلَتَانِ فِي الْمِيزَانِ، حَبِيبَتَانِ إِلَى الرَّحْمَنِ: سُبْحَانَ اللَّهِ وَبِحَمْدِهِ، سُبْحَانَ اللَّهِ الْعَظِيمِ.",
            englishTranslation = "Two words which are light on the tongue, heavy on the Scale, and beloved to the Most Merciful: 'SubhanAllahi wa bihamdihi, SubhanAllahil 'Adheem' (Glory and praise be to Allah, Glory be to Allah the Supreme).",
            urduTranslation = "دو کلمے ایسے ہیں جو زبان پر ہلکے ہیں، میزان میں بھاری ہیں، اور رحمن کو بہت پیارے ہیں: سبحان اللہ وبحمدہ، سبحان اللہ العظیم۔",
            grade = "Sahih al-Bukhari",
            topicCategory = "Dhikr & Remembrance",
            commentary = "Effortless to remember and recite throughout the day, yet immeasurably weighty on the eternal scales of good deeds."
        ),
        HadithItem(
            id = "bukhari_2442",
            collectionName = "Sahih al-Bukhari",
            hadithNumber = "Book 46, Hadith 3",
            chapter = "Helping the Oppressed & Brothers",
            narrator = "Narrated by 'Abdullah bin 'Umar (RA)",
            arabicText = "الْمُسْلِمُ أَخُو الْمُسْلِمِ، لاَ يَظْلِمُهُ وَلاَ يُسْلِمُهُ، وَمَنْ كَانَ فِي حَاجَةِ أَخِيهِ كَانَ اللَّهُ فِي حَاجَتِهِ، وَمَنْ فَرَّجَ عَنْ مُسْلِمٍ كُرْبَةً فَرَّجَ اللَّهُ عَنْهُ كُرْبَةً مِنْ كُرُبَاتِ يَوْمِ الْقِيَامَةِ.",
            englishTranslation = "A Muslim is a brother to another Muslim: he neither wrongs him nor abandons him. Whoever relieves a Muslim of hardship, Allah will relieve him of hardship on the Day of Resurrection.",
            urduTranslation = "مسلمان مسلمان کا بھائی ہے، نہ اس پر ظلم کرتا ہے اور نہ اسے بے یار و مددگار چھوڑتا ہے۔ جو اپنے بھائی کی حاجت میں ہوتا ہے اللہ اس کی حاجت پوری فرماتا ہے۔",
            grade = "Sahih al-Bukhari & Muslim",
            topicCategory = "Brotherhood & Kindness",
            commentary = "Mutual solidarity, compassion, and protecting the vulnerable are sacred responsibilities of the community."
        ),
        HadithItem(
            id = "abudawud_4799",
            collectionName = "Sunan Abi Dawud",
            hadithNumber = "Hadith 4799",
            chapter = "Forgiveness & Controlling Anger",
            narrator = "Narrated by Mu'adh bin Jabal (RA)",
            arabicText = "مَنْ كَظَمَ غَيْظًا وَهُوَ قَادِرٌ عَلَى أَنْ يُنْفِذَهُ، دَعَاهُ اللَّهُ عَزَّ وَجَلَّ عَلَى رُءُوسِ الْخَلاَئِقِ يَوْمَ الْقِيَامَةِ حَتَّى يُخَيِّرَهُ مِنَ الْحُورِ الْعِينِ مَا شَاءَ.",
            englishTranslation = "Whoever restrains anger when he has the power to act upon it, Allah will summon him before all creations on the Day of Resurrection and offer him his choice of reward.",
            urduTranslation = "جو شخص غصہ پی گیا حالانکہ وہ اسے نافذ کرنے پر قادر تھا، اللہ قیامت کے دن تمام مخلوق کے سامنے اسے عزت بخشے گا۔",
            grade = "Hasan (Abu Dawud)",
            topicCategory = "Good Manners & Character",
            commentary = "Patience and emotional mastery in moments of provocation denote true spiritual strength."
        ),
        HadithItem(
            id = "nawawi_18",
            collectionName = "40 Hadith Nawawi",
            hadithNumber = "Hadith 18",
            chapter = "Taqwa & Noble Character",
            narrator = "Narrated by Abu Dharr & Mu'adh (RA)",
            arabicText = "اتَّقِ اللَّهَ حَيْثُمَا كُنْتَ، وَأَتْبِعِ السَّيِّئَةَ الْحَسَنَةَ تَمْحُهَا، وَخَالِقِ النَّاسَ بِخُلُقٍ حَسَنٍ.",
            englishTranslation = "Fear Allah wherever you may be; follow up a bad deed with a good deed and it will wipe it out; and behave towards people with good character.",
            urduTranslation = "جہاں کہیں بھی ہو اللہ سے ڈرو، اور برائی کے بعد نیکی کرو وہ اسے مٹا دے گی، اور لوگوں کے ساتھ حسن اخلاق سے پیش آؤ۔",
            grade = "Hasan (At-Tirmidhi)",
            topicCategory = "Repentance & Mercy",
            commentary = "A comprehensive roadmap for life: duty to Allah (Taqwa), rectifying personal mistakes (Tawbah), and treating all people with kindness."
        )
    )

    val translationEditions: List<TranslationEdition> = listOf(
        // Global / Americas / UK / Australia
        TranslationEdition(
            id = "en.sahih",
            name = "Saheeh International",
            language = "English",
            languageCode = "en",
            translator = "Saheeh International",
            isPopular = true,
            countryOrRegion = "Global / USA / UK"
        ),
        TranslationEdition(
            id = "en.pickthall",
            name = "Pickthall (Classic)",
            language = "English",
            languageCode = "en",
            translator = "Marmaduke Pickthall",
            isPopular = false,
            countryOrRegion = "United Kingdom"
        ),
        TranslationEdition(
            id = "en.yusufali",
            name = "Yusuf Ali (Literary)",
            language = "English",
            languageCode = "en",
            translator = "Abdullah Yusuf Ali",
            isPopular = false,
            countryOrRegion = "Global / South Asia"
        ),
        // Pakistan & India & Bangladesh
        TranslationEdition(
            id = "ur.jalandhry",
            name = "اردو ترجمہ (جالندھری)",
            language = "Urdu",
            languageCode = "ur",
            translator = "Fateh Muhammad Jalandhry",
            isPopular = true,
            countryOrRegion = "Pakistan & India"
        ),
        TranslationEdition(
            id = "ur.ahmedali",
            name = "اردو ترجمہ (احمد علی)",
            language = "Urdu",
            languageCode = "ur",
            translator = "Ahmed Ali",
            isPopular = false,
            countryOrRegion = "Pakistan & India"
        ),
        TranslationEdition(
            id = "hi.hindi",
            name = "हिन्दी अनुवाद (फ़ारूक़ ख़ान)",
            language = "Hindi",
            languageCode = "hi",
            translator = "Muhammad Farooq Khan",
            isPopular = true,
            countryOrRegion = "India"
        ),
        TranslationEdition(
            id = "bn.bengali",
            name = "বাংলা অনুবাদ (মুহিউদ্দীন)",
            language = "Bengali",
            languageCode = "bn",
            translator = "Muhiuddin Khan",
            isPopular = true,
            countryOrRegion = "Bangladesh & India"
        ),
        TranslationEdition(
            id = "ml.abdulhameed",
            name = "മലയാളം (Abdul Hameed)",
            language = "Malayalam",
            languageCode = "ml",
            translator = "Cheriyamundam Abdul Hameed",
            isPopular = false,
            countryOrRegion = "India (Kerala)"
        ),
        TranslationEdition(
            id = "ta.tamil",
            name = "தமிழ் (Jan Turst Foundation)",
            language = "Tamil",
            languageCode = "ta",
            translator = "Jan Turst Foundation",
            isPopular = false,
            countryOrRegion = "India / Sri Lanka / SG"
        ),
        // Southeast Asia
        TranslationEdition(
            id = "id.indonesian",
            name = "Bahasa Indonesia (Kemenag)",
            language = "Indonesian",
            languageCode = "id",
            translator = "Kementerian Agama RI",
            isPopular = true,
            countryOrRegion = "Indonesia"
        ),
        TranslationEdition(
            id = "ms.basmeih",
            name = "Bahasa Melayu (Basmeih)",
            language = "Malay",
            languageCode = "ms",
            translator = "Abdullah Muhammad Basmeih",
            isPopular = true,
            countryOrRegion = "Malaysia / Brunei / SG"
        ),
        TranslationEdition(
            id = "th.thai",
            name = "ภาษาไทย (King Fahd Complex)",
            language = "Thai",
            languageCode = "th",
            translator = "King Fahd Complex",
            isPopular = false,
            countryOrRegion = "Thailand"
        ),
        // Turkey, Iran, Central Asia & Caucasus
        TranslationEdition(
            id = "tr.diyanet",
            name = "Türkçe Meal (Diyanet)",
            language = "Turkish",
            languageCode = "tr",
            translator = "Diyanet İşleri Başkanlığı",
            isPopular = true,
            countryOrRegion = "Turkey"
        ),
        TranslationEdition(
            id = "fa.makarem",
            name = "فارسی (مکارم شیرازی)",
            language = "Persian (Farsi)",
            languageCode = "fa",
            translator = "Naser Makarem Shirazi",
            isPopular = true,
            countryOrRegion = "Iran & Afghanistan"
        ),
        TranslationEdition(
            id = "ku.asan",
            name = "کوردی (Burhan Amin)",
            language = "Kurdish",
            languageCode = "ku",
            translator = "Burhan Muhammad-Amin",
            isPopular = false,
            countryOrRegion = "Kurdistan / Iraq"
        ),
        TranslationEdition(
            id = "az.mammadaliyev",
            name = "Azərbaycan (Məmmədəliyev)",
            language = "Azerbaijani",
            languageCode = "az",
            translator = "Mammadaliyev & Bunyadov",
            isPopular = false,
            countryOrRegion = "Azerbaijan"
        ),
        TranslationEdition(
            id = "uz.sodik",
            name = "O'zbekcha (Muhammad Sodiq)",
            language = "Uzbek",
            languageCode = "uz",
            translator = "Muhammad Sodik Muhammad Yusuf",
            isPopular = false,
            countryOrRegion = "Uzbekistan"
        ),
        // Europe & CIS
        TranslationEdition(
            id = "fr.hamidullah",
            name = "Français (Hamidullah)",
            language = "French",
            languageCode = "fr",
            translator = "Muhammad Hamidullah",
            isPopular = true,
            countryOrRegion = "France / North & West Africa"
        ),
        TranslationEdition(
            id = "de.bubenheim",
            name = "Deutsch (Bubenheim & Elyas)",
            language = "German",
            languageCode = "de",
            translator = "A. S. F. Bubenheim & N. Elyas",
            isPopular = false,
            countryOrRegion = "Germany / Austria / CH"
        ),
        TranslationEdition(
            id = "es.cortes",
            name = "Español (Julio Cortés)",
            language = "Spanish",
            languageCode = "es",
            translator = "Julio Cortés",
            isPopular = true,
            countryOrRegion = "Spain & Latin America"
        ),
        TranslationEdition(
            id = "it.piccardo",
            name = "Italiano (Hamza Piccardo)",
            language = "Italian",
            languageCode = "it",
            translator = "Hamza Roberto Piccardo",
            isPopular = false,
            countryOrRegion = "Italy"
        ),
        TranslationEdition(
            id = "pt.elhayek",
            name = "Português (Samir El-Hayek)",
            language = "Portuguese",
            languageCode = "pt",
            translator = "Samir El-Hayek",
            isPopular = false,
            countryOrRegion = "Portugal & Brazil"
        ),
        TranslationEdition(
            id = "nl.keyzer",
            name = "Nederlands (Keyzer)",
            language = "Dutch",
            languageCode = "nl",
            translator = "Salomo Keyzer",
            isPopular = false,
            countryOrRegion = "Netherlands & Belgium"
        ),
        TranslationEdition(
            id = "sv.bernstrom",
            name = "Svenska (Bernström)",
            language = "Swedish",
            languageCode = "sv",
            translator = "Muhammad Knut Bernström",
            isPopular = false,
            countryOrRegion = "Sweden & Scandinavia"
        ),
        TranslationEdition(
            id = "ru.kuliev",
            name = "Русский перевод (Кулиев)",
            language = "Russian",
            languageCode = "ru",
            translator = "Elmir Kuliev",
            isPopular = true,
            countryOrRegion = "Russia & Central Asia"
        ),
        TranslationEdition(
            id = "bs.korkut",
            name = "Bosanski (Besim Korkut)",
            language = "Bosnian",
            languageCode = "bs",
            translator = "Besim Korkut",
            isPopular = false,
            countryOrRegion = "Bosnia & Herzegovina"
        ),
        TranslationEdition(
            id = "sq.ahmeti",
            name = "Shqip (Sherif Ahmeti)",
            language = "Albanian",
            languageCode = "sq",
            translator = "Sherif Ahmeti",
            isPopular = false,
            countryOrRegion = "Albania & Kosovo"
        ),
        // Africa
        TranslationEdition(
            id = "sw.barwani",
            name = "Kiswahili (Al-Barwani)",
            language = "Swahili",
            languageCode = "sw",
            translator = "Ali Muhsin Al-Barwani",
            isPopular = false,
            countryOrRegion = "Kenya / Tanzania / Uganda"
        ),
        TranslationEdition(
            id = "so.abduh",
            name = "Soomaali (Mahmud Abduh)",
            language = "Somali",
            languageCode = "so",
            translator = "Mahmud Muhammad Abduh",
            isPopular = false,
            countryOrRegion = "Somalia & Horn of Africa"
        ),
        TranslationEdition(
            id = "ha.gummi",
            name = "Hausa (Abubakar Gumi)",
            language = "Hausa",
            languageCode = "ha",
            translator = "Abubakar Mahmud Gumi",
            isPopular = false,
            countryOrRegion = "Nigeria & Niger"
        ),
        // East Asia
        TranslationEdition(
            id = "zh.jian",
            name = "简体中文 (Ma Jian)",
            language = "Chinese",
            languageCode = "zh",
            translator = "Ma Jian",
            isPopular = false,
            countryOrRegion = "China / Taiwan / SG"
        ),
        TranslationEdition(
            id = "ja.japanese",
            name = "日本語 (Japanese)",
            language = "Japanese",
            languageCode = "ja",
            translator = "Saeed Sato / Ryoichi Mita",
            isPopular = false,
            countryOrRegion = "Japan"
        ),
        TranslationEdition(
            id = "ko.korean",
            name = "한국어 (Korean)",
            language = "Korean",
            languageCode = "ko",
            translator = "Korean Translation",
            isPopular = false,
            countryOrRegion = "South Korea"
        )
    )

    val reciters: List<ReciterInfo> = listOf(
        ReciterInfo(
            id = "ar.alafasy",
            name = "Mishary Rashid Alafasy",
            style = "Murattal (Clear & Melodic)",
            country = "Kuwait",
            bitrate = 128,
            badge = "Hafiz & Qari"
        ),
        ReciterInfo(
            id = "ar.abdurrahmaansudais",
            name = "Abdul Rahman Al-Sudais",
            style = "Imam of Masjid al-Haram",
            country = "Saudi Arabia",
            bitrate = 64,
            badge = "Imam Haramain"
        ),
        ReciterInfo(
            id = "ar.mahermuaiqly",
            name = "Maher Al-Muaiqly",
            style = "Imam of Masjid al-Haram",
            country = "Saudi Arabia",
            bitrate = 128,
            badge = "Imam Haramain"
        ),
        ReciterInfo(
            id = "ar.saoodshuraym",
            name = "Sa'ud Al-Shuraim",
            style = "Classic Haramain Murattal",
            country = "Saudi Arabia",
            bitrate = 64,
            badge = "Imam Haramain"
        ),
        ReciterInfo(
            id = "ar.husary",
            name = "Mahmoud Khalil Al-Husary",
            style = "Murattal (Tajweed Reference)",
            country = "Egypt",
            bitrate = 128,
            badge = "Grand Shaykh & Hafiz"
        ),
        ReciterInfo(
            id = "ar.husarymujawwad",
            name = "Mahmoud Al-Husary (Mujawwad)",
            style = "Mujawwad (Slow & Resonant)",
            country = "Egypt",
            bitrate = 128,
            badge = "Master Qari"
        ),
        ReciterInfo(
            id = "ar.minshawi",
            name = "Mohamed Siddiq Al-Minshawi",
            style = "Murattal (Deep & Reverent)",
            country = "Egypt",
            bitrate = 128,
            badge = "Legendary Hafiz"
        ),
        ReciterInfo(
            id = "ar.minshawimujawwad",
            name = "Mohamed Al-Minshawi (Mujawwad)",
            style = "Mujawwad (Classic Egyptian)",
            country = "Egypt",
            bitrate = 64,
            badge = "Legendary Qari"
        ),
        ReciterInfo(
            id = "ar.abdulbasitmurattal",
            name = "Abdul Basit Abdul Samad",
            style = "Murattal (Golden Era)",
            country = "Egypt",
            bitrate = 128,
            badge = "Golden Voice Hafiz"
        ),
        ReciterInfo(
            id = "ar.shaatree",
            name = "Abu Bakr Al-Shatri",
            style = "Murattal (Heartfelt & Calm)",
            country = "Saudi Arabia",
            bitrate = 128,
            badge = "Hafiz & Qari"
        ),
        ReciterInfo(
            id = "ar.hudhaify",
            name = "Ali Al-Hudhaify",
            style = "Murattal (Imam Masjid an-Nabawi)",
            country = "Saudi Arabia",
            bitrate = 128,
            badge = "Imam Madinah"
        ),
        ReciterInfo(
            id = "ar.muhammadayyoub",
            name = "Muhammad Ayyoub",
            style = "Murattal (Madinah Taraweeh)",
            country = "Saudi Arabia",
            bitrate = 128,
            badge = "Imam & Hafiz"
        ),
        ReciterInfo(
            id = "ar.ahmedajamy",
            name = "Ahmed ibn Ali Al-Ajamy",
            style = "Murattal (Emotional & Expressive)",
            country = "Saudi Arabia",
            bitrate = 128,
            badge = "Hafiz & Qari"
        ),
        ReciterInfo(
            id = "ar.muhammadjibreel",
            name = "Muhammad Jibreel",
            style = "Murattal (Warm & Inspiring)",
            country = "Egypt",
            bitrate = 128,
            badge = "Hafiz & Qari"
        ),
        ReciterInfo(
            id = "ar.hanirifai",
            name = "Hani Ar-Rifai",
            style = "Murattal (Soothing & Contemplative)",
            country = "Saudi Arabia",
            bitrate = 128,
            badge = "Hafiz & Qari"
        ),
        ReciterInfo(
            id = "ar.abdullahbasfar",
            name = "Abdullah Basfar",
            style = "Murattal (Measured Teaching)",
            country = "Saudi Arabia",
            bitrate = 64,
            badge = "Hafiz & Teacher"
        )
    )

    fun reciterAudioUrl(reciterId: String, globalAyahNumber: Int): String {
        val cleanId = reciterId.ifBlank { "ar.alafasy" }
        val bitrate = reciters.find { it.id == cleanId }?.bitrate ?: 128
        return "https://cdn.islamic.network/quran/audio/$bitrate/$cleanId/$globalAyahNumber.mp3"
    }

    fun reciterFallbackAudioUrl(reciterId: String, globalAyahNumber: Int): String {
        val cleanId = reciterId.ifBlank { "ar.alafasy" }
        val primary = reciters.find { it.id == cleanId }?.bitrate ?: 128
        val fallback = if (primary == 128) 64 else 128
        return "https://cdn.islamic.network/quran/audio/$fallback/$cleanId/$globalAyahNumber.mp3"
    }

    val donationPlans: List<DonationPlan> = listOf(
        DonationPlan(
            id = "plan_app",
            title = "App & Server Development",
            subtitle = "Keep the Quran app fast, ad-free & free worldwide forever",
            iconName = "server",
            suggestedAmountUsd = 15.0,
            impactDescription = "Covers high-speed audio recitation CDNs, translation API bandwidth, cloud sync infrastructure, and continuous feature updates."
        ),
        DonationPlan(
            id = "plan_quran_dist",
            title = "Global Mushaf Distribution",
            subtitle = "Print and distribute physical Qurans to remote masjids",
            iconName = "book",
            suggestedAmountUsd = 25.0,
            impactDescription = "Provides 5 beautifully bound copies of the Holy Quran to newly established Islamic centers and schools in underserved communities."
        ),
        DonationPlan(
            id = "plan_water",
            title = "Clean Water Well Sadaqah",
            subtitle = "Build perpetual solar-powered water stations",
            iconName = "water",
            suggestedAmountUsd = 50.0,
            impactDescription = "Supplies clean, safe drinking water to dozens of families daily as a lifelong continuous Sadaqah Jariyah in your or your family's name."
        ),
        DonationPlan(
            id = "plan_orphan",
            title = "Orphan Education & Care",
            subtitle = "Sponsor education, nutrition and Hifz for needy orphans",
            iconName = "child",
            suggestedAmountUsd = 100.0,
            impactDescription = "Provides comprehensive schooling, Quran memorization support, daily meals, and medical care for vulnerable children."
        )
    )
}
