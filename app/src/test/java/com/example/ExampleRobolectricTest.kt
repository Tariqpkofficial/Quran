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
}
