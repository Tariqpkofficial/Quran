package com.example

import androidx.compose.ui.graphics.Color
import com.example.data.model.KhatamProgress
import com.example.data.model.UserReadingProgress
import com.example.data.prayer.PrayerCalculator
import com.example.data.repository.HadithData
import com.example.data.repository.IslamicToolsData
import com.example.data.repository.QuranAboutData
import com.example.data.repository.QuranData
import com.example.ui.components.TajweedHighlighter
import com.example.ui.viewmodel.QuranViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun quranCatalog_all114SurahsHaveExactMetadataAnd6236TotalVerses() {
        val surahs = QuranData.surahs
        assertEquals("Quran must contain 114 Surahs", 114, surahs.size)

        surahs.forEachIndexed { index, surah ->
            assertEquals("Sequential Surah number mismatch", index + 1, surah.number)
            assertTrue("Surah ${surah.number} missing Arabic name", surah.nameArabic.isNotBlank())
            assertTrue("Surah ${surah.number} missing English name", surah.nameEnglish.isNotBlank())
            assertTrue("Surah ${surah.number} invalid verse count", surah.totalVerses >= 3)
            assertTrue("Surah ${surah.number} invalid revelationType", surah.revelationType in setOf("Meccan", "Medinan"))
            assertTrue("Surah ${surah.number} invalid startJuz", surah.startJuz in 1..30)

            val expectedBismillah = (surah.number != 1 && surah.number != 9)
            assertEquals(
                "Surah ${surah.number} (${surah.nameEnglish}) bismillahPre mismatch",
                expectedBismillah,
                surah.bismillahPre
            )
        }

        val totalVerses = surahs.sumOf { it.totalVerses }
        assertEquals("Total verses across 114 Surahs must equal 6,236", QuranData.TOTAL_QURAN_AYAHS, totalVerses)

        // Spot check canonical Surah verse counts & global boundaries
        assertEquals(7, surahs[0].totalVerses)     // Al-Fatihah
        assertEquals(286, surahs[1].totalVerses)   // Al-Baqarah
        assertEquals(129, surahs[8].totalVerses)   // At-Tawbah
        assertEquals(83, surahs[35].totalVerses)   // Ya-Sin
        assertEquals(78, surahs[54].totalVerses)   // Ar-Rahman
        assertEquals(30, surahs[66].totalVerses)   // Al-Mulk
        assertEquals(4, surahs[111].totalVerses)   // Al-Ikhlas
        assertEquals(5, surahs[112].totalVerses)   // Al-Falaq
        assertEquals(6, surahs[113].totalVerses)   // An-Nas

        assertEquals(1, QuranData.globalAyahNumber(1, 1))
        assertEquals(8, QuranData.globalAyahNumber(2, 1))
        assertEquals(6222, QuranData.globalAyahNumber(112, 1))
        assertEquals(6226, QuranData.globalAyahNumber(113, 1))
        assertEquals(6231, QuranData.globalAyahNumber(114, 1))
        assertEquals(6236, QuranData.globalAyahNumber(114, 6))
    }

    @Test
    fun quranJuzList_all30JuzAreValidAndStrictlyAscending() {
        val juzList = QuranData.juzList
        assertEquals(30, juzList.size)

        var previousGlobal = 0
        juzList.forEachIndexed { idx, juz ->
            assertEquals(idx + 1, juz.number)
            val surah = QuranData.surahs.find { it.number == juz.startSurahNumber }
            assertTrue("Juz ${juz.number} references invalid Surah ${juz.startSurahNumber}", surah != null)
            assertTrue(
                "Juz ${juz.number} startAyah ${juz.startAyahNumber} out of range for Surah ${surah!!.nameEnglish} (${surah.totalVerses})",
                juz.startAyahNumber in 1..surah.totalVerses
            )
            val globalStart = QuranData.globalAyahNumber(juz.startSurahNumber, juz.startAyahNumber)
            assertTrue("Juz ${juz.number} must start after Juz ${juz.number - 1}", globalStart > previousGlobal)
            previousGlobal = globalStart
        }
    }

    @Test
    fun builtinOfflineSurahs_haveExactGlobalNumbersAndAuthenticText() {
        val builtinNumbers = listOf(1, 36, 55, 67, 93, 94, 97, 103, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114)
        for (surahNum in builtinNumbers) {
            val ayahs = QuranData.getBuiltinSurahAyahs(surahNum)
            assertTrue("Expected non-empty built-in ayahs for Surah $surahNum", ayahs.isNotEmpty())
            ayahs.forEachIndexed { idx, ayah ->
                assertEquals(idx + 1, ayah.numberInSurah)
                assertEquals(surahNum, ayah.surahNumber)
                assertEquals(
                    "Global Ayah mismatch at Surah $surahNum:${ayah.numberInSurah}",
                    QuranData.globalAyahNumber(surahNum, ayah.numberInSurah),
                    ayah.globalNumber
                )
                assertTrue(ayah.textArabic.isNotBlank())
                assertTrue(ayah.textEnglish.isNotBlank())
                assertTrue(ayah.transliteration.isNotBlank())
                assertFalse(
                    "Built-in Ayah must not contain placeholder text",
                    ayah.textArabic.contains("آية كريمة مباركة من سورة")
                )
            }
        }
        // Uncached long Surah offline should cleanly return empty rather than synthetic placeholder text
        assertTrue(QuranData.getBuiltinSurahAyahs(2).isEmpty())
    }

    @Test
    fun bismillahStripping_handlesUthmaniAndStandardWithoutAlteringFatihah() {
        // Surah 1 Ayah 1 IS Bismillah and must remain intact
        val fatihah1 = QuranData.stripLeadingBismillah(1, 1, "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ")
        assertEquals("بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ", fatihah1)

        // Surah 112 Ayah 1 prefixed by Uthmani Bismillah (with Alef Wasla) must be stripped
        val ikhlas1Uthmani = QuranData.stripLeadingBismillah(112, 1, "\uFEFFبِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ قُلْ هُوَ ٱللَّهُ أَحَدٌ")
        assertEquals("قُلْ هُوَ ٱللَّهُ أَحَدٌ", ikhlas1Uthmani)

        // Standard Arabic Bismillah prefix must also be stripped
        val nas1Standard = QuranData.stripLeadingBismillah(114, 1, "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ قُلْ أَعُوذُ بِرَبِّ النَّاسِ")
        assertEquals("قُلْ أَعُوذُ بِرَبِّ النَّاسِ", nas1Standard)

        // Surah 95 Uthmani API includes Shadda on initial Ba (بِّسْمِ) — must still strip cleanly
        val tin1WithShadda = QuranData.stripLeadingBismillah(95, 1, "بِّسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ وَٱلتِّينِ وَٱلزَّيْتُونِ")
        assertEquals("وَٱلتِّينِ وَٱلزَّيْتُونِ", tin1WithShadda)

        // Tatweel variant must also strip cleanly
        val yasin1Tatweel = QuranData.stripLeadingBismillah(36, 1, "بِسْمِ ٱللَّهِ ٱلرَّحْمَـٰنِ ٱلرَّحِيمِ يسٓ")
        assertEquals("يسٓ", yasin1Tatweel)

        // Surah 27 Ayah 30 contains internal Bismillah and must never be altered
        val naml30 = "إِنَّهُۥ مِن سُلَيْمَٰنَ وَإِنَّهُۥ بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ"
        assertEquals(naml30, QuranData.stripLeadingBismillah(27, 30, naml30))
    }

    @Test
    fun islamicCatalogs_asmaUlHusnaDuasHadithsEditionsRecitersAreComplete() {
        assertEquals(99, IslamicToolsData.allahNames.size)
        IslamicToolsData.allahNames.forEachIndexed { idx, item ->
            assertEquals(idx + 1, item.number)
            assertTrue(item.arabicText.isNotBlank())
            assertTrue(item.transliteration.isNotBlank())
            assertTrue(item.englishMeaning.isNotBlank())
        }

        assertEquals(10, QuranData.authenticDuas.size)
        assertTrue(QuranData.authenticDuas.all { it.arabicText.isNotBlank() && it.surahReference.isNotBlank() })

        assertTrue(HadithData.authenticHadiths.size >= 15)
        assertTrue(HadithData.authenticHadiths.all { it.arabicText.isNotBlank() && it.englishTranslation.isNotBlank() })
        assertTrue(HadithData.translationEditions.size >= 10)
        assertTrue(HadithData.reciters.size >= 5)
    }

    @Test
    fun qiblaBearing_fromLondonAndNewYork_isAccurate() {
        val londonQibla = PrayerCalculator.calculateQiblaDirection(51.5074, -0.1278)
        assertTrue("Expected London Qibla ~119 deg, got $londonQibla", londonQibla in 115f..123f)

        val nycQibla = PrayerCalculator.calculateQiblaDirection(40.7128, -74.0060)
        assertTrue("Expected NYC Qibla ~58.5 deg, got $nycQibla", nycQibla in 55f..62f)
    }

    @Test
    fun prayerTimes_hanafiAsrIsLaterThanShafiiAsr() {
        val shafii = PrayerCalculator.getTodayPrayerTimes(
            latitude = 24.8607,
            longitude = 67.0011,
            calculationMethod = "University of Islamic Sciences, Karachi",
            asrJuristicMethod = "Standard (Shafi'i, Maliki, Hanbali)",
            timeZoneId = "Asia/Karachi",
            use24HourFormat = true
        )
        val hanafi = PrayerCalculator.getTodayPrayerTimes(
            latitude = 24.8607,
            longitude = 67.0011,
            calculationMethod = "University of Islamic Sciences, Karachi",
            asrJuristicMethod = "Hanafi (Shadow Length 2x)",
            timeZoneId = "Asia/Karachi",
            use24HourFormat = true
        )

        assertEquals(6, shafii.size)
        assertEquals(6, hanafi.size)
        val shafiiAsr = shafii.first { it.name == "Asr" }.timestampMillis
        val hanafiAsr = hanafi.first { it.name == "Asr" }.timestampMillis
        assertTrue("Hanafi Asr ($hanafiAsr) should be later than Shafi'i Asr ($shafiiAsr)", hanafiAsr > shafiiAsr)
    }

    @Test
    fun prayerTimes_differentMethodsProduceDifferentFajrOrIsha() {
        val mwl = PrayerCalculator.getTodayPrayerTimes(
            latitude = 41.0082,
            longitude = 28.9784,
            calculationMethod = "Muslim World League (MWL)",
            timeZoneId = "Europe/Istanbul",
            use24HourFormat = true
        )
        val isna = PrayerCalculator.getTodayPrayerTimes(
            latitude = 41.0082,
            longitude = 28.9784,
            calculationMethod = "Islamic Society of North America (ISNA)",
            timeZoneId = "Europe/Istanbul",
            use24HourFormat = true
        )

        val mwlFajr = mwl.first { it.name == "Fajr" }.timeFormatted
        val isnaFajr = isna.first { it.name == "Fajr" }.timeFormatted
        assertNotEquals("MWL (18°) and ISNA (15°) should produce distinct Fajr times", mwlFajr, isnaFajr)
    }

    @Test
    fun tajweedHighlighter_preservesTextAndAddsColorSpans() {
        val sample = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ"
        val highlighted = TajweedHighlighter.highlight(
            arabicText = sample,
            enabled = true,
            baseColor = Color.Black
        )
        assertEquals(sample, highlighted.text)
        assertTrue(highlighted.spanStyles.isNotEmpty())
    }

    @Test
    fun arabicNumeralsConversion_worksCorrectly() {
        assertEquals("١٢٣", TajweedHighlighter.toArabicNumerals(123, true))
        assertEquals("123", TajweedHighlighter.toArabicNumerals(123, false))
    }

    @Test
    fun aboutQuranData_manzilsSajdahsMuqattaatAndHighlightsAreExact() {
        // 7 Manzils cover Surahs 1..114 contiguously
        assertEquals(7, QuranAboutData.manzilList.size)
        val coveredSurahs = QuranAboutData.manzilList.flatMap { (it.startSurah..it.endSurah).toList() }
        assertEquals((1..114).toList(), coveredSurahs)

        // 15 Sajdah verses point to valid Surahs and Ayah numbers
        assertEquals(15, QuranAboutData.sajdahVerses.size)
        QuranAboutData.sajdahVerses.forEach { sajdah ->
            val surah = QuranData.surahs.find { it.number == sajdah.surahNumber }!!
            assertTrue("Sajdah Surah ${sajdah.surahNumber} name mismatch", surah.nameEnglish == sajdah.surahName)
            assertTrue(
                "Sajdah ${sajdah.surahNumber}:${sajdah.ayahNumber} exceeds totalVerses ${surah.totalVerses}",
                sajdah.ayahNumber in 1..surah.totalVerses
            )
        }

        // 29 Muqatta'at Surahs are unique and valid
        val muqattaatSurahs = QuranAboutData.muqattaatGroups.flatMap { it.surahNumbers }
        assertEquals(29, muqattaatSurahs.size)
        assertEquals(29, muqattaatSurahs.distinct().size)
        assertTrue(muqattaatSurahs.all { it in 1..114 })

        // Titles, milestones, and highlights reference valid Surahs & Ayahs
        QuranAboutData.quranTitles.forEach { t ->
            val surah = QuranData.surahs.first { it.number == t.surahNumber }
            assertTrue(t.ayahNumber in 1..surah.totalVerses)
        }
        QuranAboutData.historyMilestones.forEach { m ->
            val surah = QuranData.surahs.first { it.number == m.surahNumber }
            assertTrue(m.ayahNumber in 1..surah.totalVerses)
        }
        QuranAboutData.notableHighlights.forEach { h ->
            val surah = QuranData.surahs.first { it.number == h.surahNumber }
            assertTrue(h.ayahNumber in 1..surah.totalVerses)
        }
    }

    @Test
    fun sanitizeDecimalInput_stripsInvalidCharactersAndDuplicateDots() {
        assertEquals("", QuranViewModel.sanitizeDecimalInput(""))
        assertEquals("0.", QuranViewModel.sanitizeDecimalInput("."))
        assertEquals("0.5", QuranViewModel.sanitizeDecimalInput(".5"))
        assertEquals("12.34", QuranViewModel.sanitizeDecimalInput("12.34"))
        assertEquals("12.34", QuranViewModel.sanitizeDecimalInput("12..3.4"))
        assertEquals("50.25", QuranViewModel.sanitizeDecimalInput("-50abc.25"))
    }

    @Test
    fun defaultProgressModels_startAtZeroWithoutHardcodedStreaks() {
        val reading = UserReadingProgress()
        val khatam = KhatamProgress()
        assertEquals(0, reading.dailyStreak)
        assertEquals(0, reading.totalAyahsRead)
        assertEquals(0, khatam.dailyStreak)
        assertEquals(0, khatam.totalAyahsRead)
    }
}
