package com.example

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.calendar.HijriCalendarHelper
import com.example.data.local.PreferencesManager
import com.example.data.model.AppPreferences
import com.example.data.model.KhatamProgress
import com.example.data.model.WorshipChecklistState
import com.example.ui.viewmodel.QuranViewModel
import com.example.ui.viewmodel.ScreenDestination
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Quran", appName)
    }

    @Test
    fun `hijri calendar conversion produces valid date and formatted strings`() {
        val todayHijri = HijriCalendarHelper.getTodayHijriDate()
        assertTrue(todayHijri.year >= 1445)
        assertTrue(todayHijri.monthNumber in 1..12)
        assertTrue(todayHijri.day in 1..30)
        assertTrue(todayHijri.formattedEnglish.contains("AH"))

        val greg = HijriCalendarHelper.hijriToGregorianFormatted(1447, 9, 1)
        assertTrue("Expected non-error formatted Gregorian date, got $greg", !greg.contains("Invalid"))
    }

    @Test
    fun `preferences manager persists extended settings and worship checklist`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val prefs = PreferencesManager(context)

        val customAppPrefs = AppPreferences(
            selectedCityName = "London, United Kingdom",
            latitude = 51.5074,
            longitude = -0.1278,
            use24HourFormat = true,
            mushafViewMode = true,
            nisabStandard = "Silver (612.36g)",
            hapticStrength = "Strong"
        )
        prefs.saveAppPreferences(customAppPrefs)
        val loadedPrefs = prefs.loadAppPreferences()
        assertEquals("London, United Kingdom", loadedPrefs.selectedCityName)
        assertEquals(true, loadedPrefs.use24HourFormat)
        assertEquals(true, loadedPrefs.mushafViewMode)
        assertEquals("Silver (612.36g)", loadedPrefs.nisabStandard)

        val checklist = WorshipChecklistState(
            dateKey = prefs.todayDateKey(),
            fajr = true,
            dhuhr = true,
            morningAdhkar = true,
            surahMulk = true
        )
        prefs.saveWorshipChecklist(checklist)
        val loadedChecklist = prefs.loadWorshipChecklist()
        assertEquals(2, loadedChecklist.fardCompletedCount)
        assertEquals(4, loadedChecklist.totalCompletedCount)

        val khatam = KhatamProgress(completedJuzs = setOf(1, 2, 30), totalAyahsRead = 624)
        prefs.saveKhatamProgress(khatam)
        assertEquals(setOf(1, 2, 30), prefs.loadKhatamProgress().completedJuzs)
    }

    @Test
    fun `viewModel navigation backstack returns through visited screens`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = QuranViewModel(app)

        assertEquals(ScreenDestination.HOME, vm.currentScreen.value)
        assertFalse(vm.navigateBack())

        vm.navigateTo(ScreenDestination.SETTINGS)
        vm.navigateTo(ScreenDestination.ABOUT_QURAN)
        assertEquals(ScreenDestination.ABOUT_QURAN, vm.currentScreen.value)

        assertTrue(vm.navigateBack())
        assertEquals(ScreenDestination.SETTINGS, vm.currentScreen.value)

        assertTrue(vm.navigateBack())
        assertEquals(ScreenDestination.HOME, vm.currentScreen.value)

        assertFalse(vm.navigateBack())
    }

    @Test
    fun `viewModel jumpToAyah and zakat and khatam and report logic behave cleanly`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = QuranViewModel(app)

        vm.jumpToAyah(2, 255)
        assertEquals(ScreenDestination.READER, vm.currentScreen.value)
        assertEquals(2, vm.selectedSurah.value.number)

        vm.updateZakatInputs(gold = "100abc.0", debts = "-500")
        assertEquals("100.0", vm.zakatGoldGrams.value)
        assertEquals("500", vm.zakatDebts.value)
        val zakat = vm.calculateZakat()
        assertTrue(zakat.netZakatable >= 0.0)
        assertTrue(zakat.zakatPayable >= 0.0)
        assertTrue(zakat.isEligible)

        vm.completeDailyKhatamPortion(0)
        vm.completeDailyKhatamPortion(-5)
        assertEquals(0, vm.khatamProgress.value.totalAyahsRead)
        vm.completeDailyKhatamPortion(12)
        assertEquals(12, vm.khatamProgress.value.totalAyahsRead)
        assertEquals(1, vm.khatamProgress.value.dailyStreak)

        vm.submitReportTicket(
            category = "Arabic Text Typo",
            surahNumber = 1,
            ayahNumber = 1,
            description = "Check report payload",
            email = "   "
        )
        val ticket = vm.reportSuccessTicket.value
        assertEquals("", ticket?.userEmail)
        assertEquals("Prepared", ticket?.status)
    }

    @Test
    fun `viewModel quick manage zen mode playback and instant cache work cleanly`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = QuranViewModel(app)

        // Quick Manage toggle
        assertFalse(vm.showQuickManage.value)
        vm.setQuickManageVisible(true)
        assertTrue(vm.showQuickManage.value)
        vm.setQuickManageVisible(false)
        assertFalse(vm.showQuickManage.value)

        // Zen focus mode toggle
        assertFalse(vm.zenMode.value)
        vm.toggleZenMode()
        assertTrue(vm.zenMode.value)
        vm.setZenMode(false)
        assertFalse(vm.zenMode.value)

        // Direct playback starter updates selected Surah cleanly
        vm.startSurahPlayback(36, 1)
        assertEquals(36, vm.selectedSurah.value.number)

        // Clear all bookmarks does not crash when empty
        vm.clearAllBookmarks()
        assertTrue(vm.bookmarks.value.isEmpty())

        // Repository instant cache returns null for uncached keys
        val repo = com.example.data.repository.QuranRepository(app)
        assertEquals(null, repo.getInstantCachedAyahs(114, "en.sahih", "ar.alafasy"))
    }

    @Test
    fun `global country translations qari voices bitrate fallbacks and reading presets work cleanly`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = QuranViewModel(app)

        // Global translations coverage (>= 30 unique editions across multiple countries/regions)
        val editions = com.example.data.repository.HadithData.translationEditions
        assertTrue("Expected at least 30 global translations, got ${editions.size}", editions.size >= 30)
        assertEquals(editions.size, editions.map { it.id }.distinct().size)
        assertTrue(editions.any { it.id == "zh.jian" })
        assertTrue(editions.any { it.id == "fa.makarem" })
        assertTrue(editions.any { it.id == "sw.barwani" })
        assertTrue(editions.any { it.id == "ta.tamil" })

        // Famous Qari & Hafiz coverage & verified bitrates + fallbacks
        val reciters = com.example.data.repository.HadithData.reciters
        assertEquals(16, reciters.size)
        assertEquals(16, reciters.map { it.id }.distinct().size)
        assertEquals(
            "https://cdn.islamic.network/quran/audio/64/ar.abdurrahmaansudais/1.mp3",
            com.example.data.repository.HadithData.reciterAudioUrl("ar.abdurrahmaansudais", 1)
        )
        assertEquals(
            "https://cdn.islamic.network/quran/audio/128/ar.abdurrahmaansudais/1.mp3",
            com.example.data.repository.HadithData.reciterFallbackAudioUrl("ar.abdurrahmaansudais", 1)
        )
        assertEquals(
            "https://cdn.islamic.network/quran/audio/128/ar.alafasy/255.mp3",
            com.example.data.repository.HadithData.reciterAudioUrl("ar.alafasy", 255)
        )
        assertEquals(
            "https://cdn.islamic.network/quran/audio/64/ar.alafasy/255.mp3",
            com.example.data.repository.HadithData.reciterFallbackAudioUrl("ar.alafasy", 255)
        )

        // 1-tap reading presets
        vm.applyReadingPreset("Easy Large Print")
        assertEquals(34f, vm.readerSettings.value.arabicFontSize)
        assertEquals(18f, vm.readerSettings.value.translationFontSize)
        assertEquals("Relaxed", vm.readerSettings.value.lineSpacingStyle)
        assertTrue(vm.readerSettings.value.showTranslation)
        assertTrue(vm.readerSettings.value.keepScreenOn)
        assertFalse(vm.readerSettings.value.mushafViewMode)

        vm.applyReadingPreset("Pure Mushaf")
        assertTrue(vm.readerSettings.value.mushafViewMode)
        assertTrue(vm.readerSettings.value.tajweedHighlighting)
        assertTrue(vm.readerSettings.value.useArabicNumerals)

        vm.applyReadingPreset("Night Comfort")
        assertEquals("Warm Sepia", vm.appPreferences.value.themeMode)
        assertEquals("Parchment / Cream", vm.readerSettings.value.readingBackgroundTheme)
        assertEquals(28f, vm.readerSettings.value.arabicFontSize)
    }

    @Test
    fun `worship quick mark-all khatam portions hadith filters and prayer alerts behave cleanly`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = QuranViewModel(app)

        // Worship quick mark all 5 fard & reset today
        vm.updateWorshipChecklist {
            copy(fajr = true, dhuhr = true, asr = true, maghrib = true, isha = true)
        }
        assertEquals(5, vm.worshipChecklist.value.fardCompletedCount)
        vm.updateWorshipChecklist {
            copy(
                fajr = false, dhuhr = false, asr = false, maghrib = false, isha = false,
                morningAdhkar = false, duha = false, eveningAdhkar = false, surahMulk = false, tahajjud = false
            )
        }
        assertEquals(0, vm.worshipChecklist.value.totalCompletedCount)

        // Khatam incremental portion logging (+1 Juz = 208 ayahs)
        vm.resetKhatamPlan()
        vm.completeDailyKhatamPortion(208)
        assertEquals(208, vm.khatamProgress.value.totalAyahsRead)

        // Hadith filters set & clear
        vm.setHadithCollection("Sahih al-Bukhari")
        vm.setHadithTopic("Charity")
        vm.setHadithSearchQuery("Allah")
        assertEquals("Sahih al-Bukhari", vm.selectedHadithCollection.value)
        assertEquals("Charity", vm.selectedHadithTopic.value)
        assertEquals("Allah", vm.hadithSearchQuery.value)
        vm.setHadithCollection("All Collections")
        vm.setHadithTopic("All Topics")
        vm.setHadithSearchQuery("")
        assertEquals("All Collections", vm.selectedHadithCollection.value)
        assertEquals("All Topics", vm.selectedHadithTopic.value)
        assertEquals("", vm.hadithSearchQuery.value)

        // Prayer notification toggle persists
        val initialAlert = vm.appPreferences.value.adhanNotificationsEnabled
        vm.updateAppPreferences { copy(adhanNotificationsEnabled = !adhanNotificationsEnabled) }
        assertEquals(!initialAlert, vm.appPreferences.value.adhanNotificationsEnabled)
    }
}
