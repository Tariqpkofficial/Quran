package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.calendar.HijriCalendarHelper
import com.example.data.firebase.AuthUserState
import com.example.data.firebase.FirebaseAuthManager
import com.example.data.local.PreferencesManager
import com.example.data.model.AllahName
import com.example.data.model.AppPreferences
import com.example.data.model.Ayah
import com.example.data.model.AyahTafsir
import com.example.data.model.BookmarkItem
import com.example.data.model.CityCoordinates
import com.example.data.model.DhikrItem
import com.example.data.model.DonationPlan
import com.example.data.model.DuaItem
import com.example.data.model.HadithItem
import com.example.data.model.IslamicEvent
import com.example.data.model.JuzInfo
import com.example.data.model.KhatamProgress
import com.example.data.model.PrayerTime
import com.example.data.model.QuranSearchResult
import com.example.data.model.ReaderSettings
import com.example.data.model.ReciterInfo
import com.example.data.model.ReportTicket
import com.example.data.model.Surah
import com.example.data.model.TajweedRule
import com.example.data.model.TranslationEdition
import com.example.data.model.UserReadingProgress
import com.example.data.model.WorshipChecklistState
import com.example.data.model.ZakatCalculationResult
import com.example.data.prayer.PrayerCalculator
import com.example.data.repository.HadithData
import com.example.data.repository.IslamicToolsData
import com.example.data.repository.QuranData
import com.example.data.repository.QuranRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

enum class ScreenDestination {
    HOME,
    READER,
    HADITH,
    TASBIH,
    PRAYER_DUA,
    DUAS,
    PRAYER_TIMES,
    ASMA_UL_HUSNA,
    ZAKAT_CALCULATOR,
    ISLAMIC_CALENDAR,
    KHATAM_PLANNER,
    WORSHIP_TRACKER,
    ABOUT_QURAN,
    DONATION,
    CONTACT,
    REPORT,
    FEEDBACK,
    PROFILE_SYNC,
    SETTINGS
}

class QuranViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = QuranRepository(application)
    private val authManager = FirebaseAuthManager(application)
    private val preferencesManager = PreferencesManager(application)

    // Navigation & Current Screen with Backstack History
    private val _currentScreen = MutableStateFlow(ScreenDestination.HOME)
    val currentScreen: StateFlow<ScreenDestination> = _currentScreen.asStateFlow()
    private val navigationBackStack = ArrayDeque<ScreenDestination>()

    fun navigateTo(screen: ScreenDestination) {
        val current = _currentScreen.value
        if (current == screen) return
        if (screen == ScreenDestination.HOME) {
            navigationBackStack.clear()
        } else {
            navigationBackStack.remove(screen)
            navigationBackStack.addLast(current)
            if (navigationBackStack.size > 20) {
                navigationBackStack.removeFirst()
            }
        }
        _currentScreen.value = screen
    }

    fun navigateBack(): Boolean {
        val previous = if (navigationBackStack.isNotEmpty()) {
            navigationBackStack.removeLast()
        } else if (_currentScreen.value != ScreenDestination.HOME) {
            ScreenDestination.HOME
        } else {
            return false
        }
        _currentScreen.value = previous
        return true
    }

    // Global Quick Manage Hub & Zen Focus Mode state
    private val _showQuickManage = MutableStateFlow(false)
    val showQuickManage: StateFlow<Boolean> = _showQuickManage.asStateFlow()

    fun setQuickManageVisible(visible: Boolean) {
        _showQuickManage.value = visible
    }

    private val _zenMode = MutableStateFlow(false)
    val zenMode: StateFlow<Boolean> = _zenMode.asStateFlow()

    fun setZenMode(enabled: Boolean) {
        _zenMode.value = enabled
    }

    fun toggleZenMode() {
        _zenMode.value = !_zenMode.value
    }

    // App & Reader Preferences State (Persisted) — loaded early so PrayerCalculator can use them
    private val _appPreferences = MutableStateFlow(preferencesManager.loadAppPreferences())
    val appPreferences: StateFlow<AppPreferences> = _appPreferences.asStateFlow()

    private val _readerSettings = MutableStateFlow(preferencesManager.loadReaderSettings())
    val readerSettings: StateFlow<ReaderSettings> = _readerSettings.asStateFlow()

    // Search query & Global Verse Search
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchScope = MutableStateFlow("Surahs") // "Surahs" or "Verses"
    val searchScope: StateFlow<String> = _searchScope.asStateFlow()

    private val _surahFilter = MutableStateFlow("All") // "All", "Meccan", "Medinan", "Juz Amma"
    val surahFilter: StateFlow<String> = _surahFilter.asStateFlow()

    private val _verseSearchResults = MutableStateFlow<List<QuranSearchResult>>(emptyList())
    val verseSearchResults: StateFlow<List<QuranSearchResult>> = _verseSearchResults.asStateFlow()

    private val _isSearchingVerses = MutableStateFlow(false)
    val isSearchingVerses: StateFlow<Boolean> = _isSearchingVerses.asStateFlow()

    private var verseSearchJob: Job? = null

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
        if (_searchScope.value == "Verses") {
            triggerVerseSearch(query)
        }
    }

    fun setSearchScope(scope: String) {
        _searchScope.value = scope
        if (scope == "Verses" && _searchQuery.value.trim().length >= 2) {
            triggerVerseSearch(_searchQuery.value)
        }
    }

    fun setSurahFilter(filter: String) {
        _surahFilter.value = filter
    }

    private fun triggerVerseSearch(query: String) {
        verseSearchJob?.cancel()
        if (query.trim().length < 2) {
            _verseSearchResults.value = emptyList()
            _isSearchingVerses.value = false
            return
        }
        verseSearchJob = viewModelScope.launch {
            delay(350)
            _isSearchingVerses.value = true
            _verseSearchResults.value = repository.searchQuranVerses(
                query = query,
                editionId = _readerSettings.value.translationEditionId
            )
            _isSearchingVerses.value = false
        }
    }

    // Tab in Home (0: Surahs, 1: Juz, 2: Bookmarks)
    private val _homeTab = MutableStateFlow(0)
    val homeTab: StateFlow<Int> = _homeTab.asStateFlow()

    fun setHomeTab(index: Int) {
        _homeTab.value = index
    }

    // Surahs & Juz Data
    val surahs: List<Surah> = repository.getAllSurahs()
    val juzList: List<JuzInfo> = QuranData.juzList
    val dhikrs: List<DhikrItem> = QuranData.authenticDhikrs
    val duas: List<DuaItem> = QuranData.authenticDuas

    // Translations, Reciters & Cities Catalogues
    val translationEditions: List<TranslationEdition> = HadithData.translationEditions
    val reciters: List<ReciterInfo> = HadithData.reciters
    val donationPlans: List<DonationPlan> = HadithData.donationPlans
    val presetCities: List<CityCoordinates> = PrayerCalculator.presetCities

    // Islamic Tools Catalogues
    val allahNames: List<AllahName> = IslamicToolsData.allahNames
    val islamicEvents: List<IslamicEvent> = IslamicToolsData.islamicEvents
    val tajweedRules: List<TajweedRule> = IslamicToolsData.tajweedRules

    // Asma-ul-Husna State (Persisted bookmarks)
    private val _asmaSearchQuery = MutableStateFlow("")
    val asmaSearchQuery: StateFlow<String> = _asmaSearchQuery.asStateFlow()

    private val _selectedAsmaCategory = MutableStateFlow("All")
    val selectedAsmaCategory: StateFlow<String> = _selectedAsmaCategory.asStateFlow()

    private val _bookmarkedNames = MutableStateFlow(preferencesManager.loadBookmarkedNames())
    val bookmarkedNames: StateFlow<Set<Int>> = _bookmarkedNames.asStateFlow()

    fun setAsmaSearchQuery(query: String) {
        _asmaSearchQuery.value = query
    }

    fun setAsmaCategory(category: String) {
        _selectedAsmaCategory.value = category
    }

    fun toggleAsmaBookmark(nameNumber: Int) {
        val current = _bookmarkedNames.value.toMutableSet()
        if (current.contains(nameNumber)) current.remove(nameNumber) else current.add(nameNumber)
        _bookmarkedNames.value = current
        preferencesManager.saveBookmarkedNames(current)
    }

    // Islamic Calendar & Moon Offset
    private val _hijriOffsetDays = MutableStateFlow(0)
    val hijriOffsetDays: StateFlow<Int> = _hijriOffsetDays.asStateFlow()

    fun setHijriOffset(offset: Int) {
        _hijriOffsetDays.value = offset
    }

    fun getLiveIslamicEvents(): List<IslamicEvent> {
        return HijriCalendarHelper.enrichEventsWithLiveCountdown(islamicEvents, _hijriOffsetDays.value)
    }

    // Daily Worship & Salah Checklist State (Persisted)
    private val _worshipChecklist = MutableStateFlow(preferencesManager.loadWorshipChecklist())
    val worshipChecklist: StateFlow<WorshipChecklistState> = _worshipChecklist.asStateFlow()

    fun updateWorshipChecklist(update: WorshipChecklistState.() -> WorshipChecklistState) {
        val updated = _worshipChecklist.value.update()
        _worshipChecklist.value = updated
        preferencesManager.saveWorshipChecklist(updated)
        if (_appPreferences.value.hapticFeedback) vibrateHaptic()
    }

    // Zakat Calculator State
    private val _zakatGoldGrams = MutableStateFlow("0")
    val zakatGoldGrams: StateFlow<String> = _zakatGoldGrams.asStateFlow()

    private val _zakatGoldKarat = MutableStateFlow(24) // 24, 22, 18
    val zakatGoldKarat: StateFlow<Int> = _zakatGoldKarat.asStateFlow()

    private val _zakatSilverGrams = MutableStateFlow("0")
    val zakatSilverGrams: StateFlow<String> = _zakatSilverGrams.asStateFlow()

    private val _zakatCash = MutableStateFlow("0")
    val zakatCash: StateFlow<String> = _zakatCash.asStateFlow()

    private val _zakatInvestments = MutableStateFlow("0")
    val zakatInvestments: StateFlow<String> = _zakatInvestments.asStateFlow()

    private val _zakatDebts = MutableStateFlow("0")
    val zakatDebts: StateFlow<String> = _zakatDebts.asStateFlow()

    private val _zakatCurrency = MutableStateFlow("USD")
    val zakatCurrency: StateFlow<String> = _zakatCurrency.asStateFlow()

    private val _zakatCustomGoldRate = MutableStateFlow("")
    val zakatCustomGoldRate: StateFlow<String> = _zakatCustomGoldRate.asStateFlow()

    private val _zakatCustomSilverRate = MutableStateFlow("")
    val zakatCustomSilverRate: StateFlow<String> = _zakatCustomSilverRate.asStateFlow()

    fun updateZakatInputs(
        gold: String = _zakatGoldGrams.value,
        karat: Int = _zakatGoldKarat.value,
        silver: String = _zakatSilverGrams.value,
        cash: String = _zakatCash.value,
        investments: String = _zakatInvestments.value,
        debts: String = _zakatDebts.value,
        currency: String = _zakatCurrency.value,
        customGoldRate: String = _zakatCustomGoldRate.value,
        customSilverRate: String = _zakatCustomSilverRate.value
    ) {
        _zakatGoldGrams.value = sanitizeDecimalInput(gold)
        _zakatGoldKarat.value = karat
        _zakatSilverGrams.value = sanitizeDecimalInput(silver)
        _zakatCash.value = sanitizeDecimalInput(cash)
        _zakatInvestments.value = sanitizeDecimalInput(investments)
        _zakatDebts.value = sanitizeDecimalInput(debts)
        _zakatCurrency.value = currency
        _zakatCustomGoldRate.value = sanitizeDecimalInput(customGoldRate)
        _zakatCustomSilverRate.value = sanitizeDecimalInput(customSilverRate)
    }

    fun setZakatNisabStandard(standard: String) {
        updateAppPreferences { copy(nisabStandard = standard) }
    }

    fun calculateZakat(): ZakatCalculationResult {
        val currencyMultiplier = when (_zakatCurrency.value) {
            "EUR" -> 0.92
            "GBP" -> 0.79
            "SAR" -> 3.75
            "AED" -> 3.67
            "PKR" -> 279.0
            "IDR" -> 15800.0
            "TRY" -> 34.0
            else -> 1.0
        }

        val base24kGoldPerGramLocal = _zakatCustomGoldRate.value.toDoubleOrNull()?.takeIf { it > 0.0 }
            ?: (85.0 * currencyMultiplier)

        val karatPurityFactor = when (_zakatGoldKarat.value) {
            24 -> 1.0
            22 -> 22.0 / 24.0
            else -> 18.0 / 24.0
        }
        val effectiveGoldRate = base24kGoldPerGramLocal * karatPurityFactor

        val effectiveSilverRate = _zakatCustomSilverRate.value.toDoubleOrNull()?.takeIf { it > 0.0 }
            ?: (1.05 * currencyMultiplier)

        val goldGrams = (_zakatGoldGrams.value.toDoubleOrNull() ?: 0.0).coerceAtLeast(0.0)
        val silverGrams = (_zakatSilverGrams.value.toDoubleOrNull() ?: 0.0).coerceAtLeast(0.0)
        val cashVal = (_zakatCash.value.toDoubleOrNull() ?: 0.0).coerceAtLeast(0.0)
        val investVal = (_zakatInvestments.value.toDoubleOrNull() ?: 0.0).coerceAtLeast(0.0)
        val debtVal = (_zakatDebts.value.toDoubleOrNull() ?: 0.0).coerceAtLeast(0.0)

        val goldValue = goldGrams * effectiveGoldRate
        val silverValue = silverGrams * effectiveSilverRate
        val cashAndInvest = cashVal + investVal
        val totalAssets = goldValue + silverValue + cashAndInvest
        val netZakatable = (totalAssets - debtVal).coerceAtLeast(0.0)

        val useSilverNisab = _appPreferences.value.nisabStandard.contains("Silver", ignoreCase = true)
        val nisabThreshold = if (useSilverNisab) {
            612.36 * effectiveSilverRate
        } else {
            87.48 * base24kGoldPerGramLocal
        }

        val isEligible = netZakatable >= nisabThreshold && netZakatable > 0.0
        val zakatPayable = if (isEligible) netZakatable * 0.025 else 0.0

        return ZakatCalculationResult(
            totalAssets = totalAssets,
            totalLiabilities = debtVal,
            netZakatable = netZakatable,
            nisabThreshold = nisabThreshold,
            isEligible = isEligible,
            zakatPayable = zakatPayable,
            currency = _zakatCurrency.value,
            nisabStandardLabel = _appPreferences.value.nisabStandard,
            goldValue = goldValue,
            silverValue = silverValue,
            cashAndInvestments = cashAndInvest
        )
    }

    // Khatam Planner State
    private val _khatamProgress = MutableStateFlow(preferencesManager.loadKhatamProgress())
    val khatamProgress: StateFlow<KhatamProgress> = _khatamProgress.asStateFlow()

    fun setKhatamTargetDays(days: Int) {
        val updated = _khatamProgress.value.copy(targetDays = days)
        _khatamProgress.value = updated
        preferencesManager.saveKhatamProgress(updated)
    }

    fun completeDailyKhatamPortion(ayahCount: Int = 208) {
        if (ayahCount <= 0) return
        val current = _khatamProgress.value
        val newRead = (current.totalAyahsRead + ayahCount).coerceAtMost(current.totalAyahsGoal)
        val newDay = (current.currentDay + 1).coerceAtMost(current.targetDays)
        val newStreak = current.dailyStreak + 1
        val updated = current.copy(
            totalAyahsRead = newRead,
            currentDay = newDay,
            dailyStreak = newStreak,
            lastCompletedDate = preferencesManager.todayDateKey()
        )
        _khatamProgress.value = updated
        preferencesManager.saveKhatamProgress(updated)
    }

    fun toggleKhatamJuz(juzNumber: Int) {
        val current = _khatamProgress.value
        val mutable = current.completedJuzs.toMutableSet()
        val ayahsPerJuz = 6236 / 30
        val delta = if (mutable.contains(juzNumber)) {
            mutable.remove(juzNumber)
            -ayahsPerJuz
        } else {
            mutable.add(juzNumber)
            ayahsPerJuz
        }
        val newRead = (current.totalAyahsRead + delta).coerceIn(0, current.totalAyahsGoal)
        val updated = current.copy(
            completedJuzs = mutable,
            totalAyahsRead = newRead
        )
        _khatamProgress.value = updated
        preferencesManager.saveKhatamProgress(updated)
    }

    fun resetKhatamPlan() {
        val updated = KhatamProgress(totalAyahsRead = 0, dailyStreak = 0, currentDay = 1, completedJuzs = emptySet())
        _khatamProgress.value = updated
        preferencesManager.saveKhatamProgress(updated)
    }

    fun updateAppPreferences(update: AppPreferences.() -> AppPreferences) {
        val newPrefs = _appPreferences.value.update()
        _appPreferences.value = newPrefs
        preferencesManager.saveAppPreferences(newPrefs)

        val newReaderSettings = _readerSettings.value.copy(
            arabicFontSize = newPrefs.arabicFontSize,
            translationFontSize = newPrefs.translationFontSize,
            transliterationFontSize = newPrefs.transliterationFontSize,
            arabicFontStyle = newPrefs.arabicFontStyle,
            lineSpacingStyle = newPrefs.lineSpacingStyle,
            tajweedHighlighting = newPrefs.tajweedHighlighting,
            keepScreenOn = newPrefs.keepScreenOn,
            useArabicNumerals = newPrefs.useArabicNumerals,
            autoPlayNextSurah = newPrefs.autoPlayNextSurah,
            mushafViewMode = newPrefs.mushafViewMode
        )
        _readerSettings.value = newReaderSettings
        preferencesManager.saveReaderSettings(newReaderSettings)
        _playbackSpeed.value = newPrefs.defaultPlaybackSpeed
        refreshPrayerAndQibla()
    }

    fun updateReaderSettings(update: ReaderSettings.() -> ReaderSettings) {
        val oldEdition = _readerSettings.value.translationEditionId
        val oldReciter = _readerSettings.value.reciterId

        val newSettings = _readerSettings.value.update()
        _readerSettings.value = newSettings
        preferencesManager.saveReaderSettings(newSettings)

        val newPrefs = _appPreferences.value.copy(
            arabicFontSize = newSettings.arabicFontSize,
            translationFontSize = newSettings.translationFontSize,
            transliterationFontSize = newSettings.transliterationFontSize,
            arabicFontStyle = newSettings.arabicFontStyle,
            lineSpacingStyle = newSettings.lineSpacingStyle,
            tajweedHighlighting = newSettings.tajweedHighlighting,
            keepScreenOn = newSettings.keepScreenOn,
            useArabicNumerals = newSettings.useArabicNumerals,
            autoPlayNextSurah = newSettings.autoPlayNextSurah,
            mushafViewMode = newSettings.mushafViewMode
        )
        _appPreferences.value = newPrefs
        preferencesManager.saveAppPreferences(newPrefs)

        if (oldEdition != newSettings.translationEditionId || oldReciter != newSettings.reciterId) {
            reloadCurrentSurahAyahs()
        }
    }

    fun selectCity(city: CityCoordinates) {
        updateAppPreferences {
            copy(
                selectedCityName = "${city.name}, ${city.country}",
                latitude = city.latitude,
                longitude = city.longitude,
                timeZoneId = city.timeZoneId
            )
        }
    }

    fun setCustomCoordinates(label: String, lat: Double, lng: Double) {
        updateAppPreferences {
            copy(
                selectedCityName = label.ifBlank { "Custom Location" },
                latitude = lat.coerceIn(-85.0, 85.0),
                longitude = lng.coerceIn(-180.0, 180.0)
            )
        }
    }

    fun setThemeMode(mode: String) = updateAppPreferences { copy(themeMode = mode) }
    fun setAccentColor(accent: String) = updateAppPreferences { copy(accentColor = accent) }
    fun setArabicFontSize(size: Float) = updateAppPreferences { copy(arabicFontSize = size) }
    fun setTranslationFontSize(size: Float) = updateAppPreferences { copy(translationFontSize = size) }
    fun setTransliterationFontSize(size: Float) = updateAppPreferences { copy(transliterationFontSize = size) }
    fun setArabicFontStyle(fontStyle: String) = updateAppPreferences { copy(arabicFontStyle = fontStyle) }
    fun setLineSpacingStyle(style: String) = updateAppPreferences { copy(lineSpacingStyle = style) }

    fun applyReadingPreset(presetName: String) {
        when (presetName) {
            "Easy Large Print" -> {
                updateReaderSettings {
                    copy(
                        arabicFontSize = 34f,
                        translationFontSize = 18f,
                        transliterationFontSize = 15f,
                        lineSpacingStyle = "Relaxed",
                        showTranslation = true,
                        mushafViewMode = false,
                        keepScreenOn = true
                    )
                }
            }
            "Study & Tafsir" -> {
                updateReaderSettings {
                    copy(
                        arabicFontSize = 26f,
                        translationFontSize = 15f,
                        transliterationFontSize = 13f,
                        lineSpacingStyle = "Standard",
                        showTranslation = true,
                        showTransliteration = true,
                        tajweedHighlighting = true,
                        mushafViewMode = false
                    )
                }
            }
            "Pure Mushaf" -> {
                updateReaderSettings {
                    copy(
                        arabicFontSize = 28f,
                        lineSpacingStyle = "Relaxed",
                        mushafViewMode = true,
                        tajweedHighlighting = true,
                        useArabicNumerals = true
                    )
                }
            }
            "Night Comfort" -> {
                setThemeMode("Warm Sepia")
                updateReaderSettings {
                    copy(
                        readingBackgroundTheme = "Parchment / Cream",
                        arabicFontSize = 28f,
                        translationFontSize = 15f,
                        lineSpacingStyle = "Relaxed"
                    )
                }
            }
        }
    }

    fun resetCustomizationDefaults() {
        val defaultPrefs = AppPreferences()
        val defaultReader = ReaderSettings()
        _appPreferences.value = defaultPrefs
        _readerSettings.value = defaultReader
        preferencesManager.saveAppPreferences(defaultPrefs)
        preferencesManager.saveReaderSettings(defaultReader)
        refreshPrayerAndQibla()
    }

    // Playback Speed, Repeat & Sleep Timer
    private val _playbackSpeed = MutableStateFlow(_appPreferences.value.defaultPlaybackSpeed)
    val playbackSpeed: StateFlow<Float> = _playbackSpeed.asStateFlow()

    private val _repeatAyahMode = MutableStateFlow(false)
    val repeatAyahMode: StateFlow<Boolean> = _repeatAyahMode.asStateFlow()

    private val _sleepTimerMinutes = MutableStateFlow<Int?>(null)
    val sleepTimerMinutes: StateFlow<Int?> = _sleepTimerMinutes.asStateFlow()

    private val _sleepRemainingSeconds = MutableStateFlow<Int?>(null)
    val sleepRemainingSeconds: StateFlow<Int?> = _sleepRemainingSeconds.asStateFlow()

    private val _sleepAtSurahEnd = MutableStateFlow(false)
    val sleepAtSurahEnd: StateFlow<Boolean> = _sleepAtSurahEnd.asStateFlow()

    private var sleepTimerJob: Job? = null

    fun setPlaybackSpeed(speed: Float) {
        _playbackSpeed.value = speed
        _appPreferences.value = _appPreferences.value.copy(defaultPlaybackSpeed = speed)
        preferencesManager.saveAppPreferences(_appPreferences.value)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            try {
                mediaPlayer?.let { player ->
                    if (player.isPlaying) {
                        val params: PlaybackParams = player.playbackParams
                        player.playbackParams = params.setSpeed(speed)
                    }
                }
            } catch (_: Exception) {
            }
        }
    }

    fun toggleRepeatAyahMode() {
        _repeatAyahMode.value = !_repeatAyahMode.value
    }

    fun setSleepTimer(minutes: Int?) {
        sleepTimerJob?.cancel()
        _sleepAtSurahEnd.value = false
        _sleepTimerMinutes.value = minutes
        if (minutes == null || minutes <= 0) {
            _sleepRemainingSeconds.value = null
            return
        }
        val totalSecs = minutes * 60
        _sleepRemainingSeconds.value = totalSecs
        sleepTimerJob = viewModelScope.launch {
            var remaining = totalSecs
            while (remaining > 0) {
                delay(1000)
                remaining--
                _sleepRemainingSeconds.value = remaining
            }
            stopAudio()
            _sleepTimerMinutes.value = null
            _sleepRemainingSeconds.value = null
        }
    }

    fun setSleepAtEndOfSurah(enabled: Boolean) {
        sleepTimerJob?.cancel()
        _sleepTimerMinutes.value = null
        _sleepRemainingSeconds.value = null
        _sleepAtSurahEnd.value = enabled
    }

    // Persisted Custom Dhikrs List
    private val _customDhikrs = MutableStateFlow(preferencesManager.loadCustomDhikrs())
    val customDhikrs: StateFlow<List<DhikrItem>> = _customDhikrs.asStateFlow()

    fun addCustomDhikr(arabic: String, transliteration: String, meaning: String, target: Int = 33) {
        val newDhikr = DhikrItem(
            id = "custom_${UUID.randomUUID().toString().take(6)}",
            arabicText = arabic,
            transliteration = transliteration,
            englishMeaning = meaning,
            defaultTarget = target,
            virtue = "Custom user remembrance"
        )
        val updated = _customDhikrs.value + newDhikr
        _customDhikrs.value = updated
        preferencesManager.saveCustomDhikrs(updated)
        _selectedDhikr.value = newDhikr
        _tasbihTarget.value = target
        _tasbihCount.value = 0
    }

    fun deleteCustomDhikr(id: String) {
        val updated = _customDhikrs.value.filterNot { it.id == id }
        _customDhikrs.value = updated
        preferencesManager.saveCustomDhikrs(updated)
        if (_selectedDhikr.value.id == id) {
            selectDhikr(dhikrs.first())
        }
    }

    fun selectDhikr(dhikr: DhikrItem) {
        _selectedDhikr.value = dhikr
        _tasbihTarget.value = dhikr.defaultTarget
        _tasbihCount.value = 0
    }

    // Hadith Collection state (persisted bookmarks)
    val allHadiths: List<HadithItem> = HadithData.authenticHadiths
    val hadithCollections: List<String> = HadithData.collections
    val hadithTopicCategories: List<String> = HadithData.topicCategories

    private val _selectedHadithCollection = MutableStateFlow("All Collections")
    val selectedHadithCollection: StateFlow<String> = _selectedHadithCollection.asStateFlow()

    private val _selectedHadithTopic = MutableStateFlow("All Topics")
    val selectedHadithTopic: StateFlow<String> = _selectedHadithTopic.asStateFlow()

    private val _hadithSearchQuery = MutableStateFlow("")
    val hadithSearchQuery: StateFlow<String> = _hadithSearchQuery.asStateFlow()

    private val _hadithBookmarks = MutableStateFlow(preferencesManager.loadHadithBookmarks())
    val hadithBookmarks: StateFlow<Set<String>> = _hadithBookmarks.asStateFlow()

    fun setHadithCollection(collection: String) { _selectedHadithCollection.value = collection }
    fun setHadithTopic(topic: String) { _selectedHadithTopic.value = topic }
    fun setHadithSearchQuery(query: String) { _hadithSearchQuery.value = query }

    fun toggleHadithBookmark(hadithId: String) {
        val current = _hadithBookmarks.value.toMutableSet()
        if (current.contains(hadithId)) current.remove(hadithId) else current.add(hadithId)
        _hadithBookmarks.value = current
        preferencesManager.saveHadithBookmarks(current)
    }

    // Selected Surah, Ayahs & Tafsir
    private val _selectedSurah = MutableStateFlow(surahs.first())
    val selectedSurah: StateFlow<Surah> = _selectedSurah.asStateFlow()

    private val _ayahs = MutableStateFlow<List<Ayah>>(emptyList())
    val ayahs: StateFlow<List<Ayah>> = _ayahs.asStateFlow()

    private val _isLoadingAyahs = MutableStateFlow(false)
    val isLoadingAyahs: StateFlow<Boolean> = _isLoadingAyahs.asStateFlow()

    private val _selectedTafsir = MutableStateFlow<AyahTafsir?>(null)
    val selectedTafsir: StateFlow<AyahTafsir?> = _selectedTafsir.asStateFlow()

    private val _isLoadingTafsir = MutableStateFlow(false)
    val isLoadingTafsir: StateFlow<Boolean> = _isLoadingTafsir.asStateFlow()

    fun loadTafsirForAyah(surahNumber: Int, ayahNumber: Int) {
        viewModelScope.launch {
            _isLoadingTafsir.value = true
            _selectedTafsir.value = AyahTafsir(surahNumber, ayahNumber, "", "", "Loading...")
            val result = repository.getAyahTafsir(surahNumber, ayahNumber)
            _selectedTafsir.value = result
            _isLoadingTafsir.value = false
        }
    }

    fun dismissTafsir() {
        _selectedTafsir.value = null
        _isLoadingTafsir.value = false
    }

    // Offline Cache Management
    val cachedSurahsCount: StateFlow<Int> = repository.cachedSurahsCountFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    private val _isPrefetching = MutableStateFlow(false)
    val isPrefetching: StateFlow<Boolean> = _isPrefetching.asStateFlow()

    private val _prefetchProgress = MutableStateFlow<Pair<Int, Int>?>(null)
    val prefetchProgress: StateFlow<Pair<Int, Int>?> = _prefetchProgress.asStateFlow()

    fun prefetchJuzAmma(onComplete: (Int) -> Unit = {}) {
        if (_isPrefetching.value) return
        viewModelScope.launch {
            _isPrefetching.value = true
            val list = listOf(1) + (78..114).toList()
            _prefetchProgress.value = 0 to list.size
            val count = repository.prefetchSurahs(
                surahNumbers = list,
                editionId = _readerSettings.value.translationEditionId,
                reciterId = _readerSettings.value.reciterId,
                onProgress = { done, total -> _prefetchProgress.value = done to total }
            )
            _isPrefetching.value = false
            _prefetchProgress.value = null
            onComplete(count)
        }
    }

    fun prefetchFullQuran(onComplete: (Int) -> Unit = {}) {
        if (_isPrefetching.value) return
        viewModelScope.launch {
            _isPrefetching.value = true
            val list = (1..114).toList()
            _prefetchProgress.value = 0 to list.size
            val count = repository.prefetchSurahs(
                surahNumbers = list,
                editionId = _readerSettings.value.translationEditionId,
                reciterId = _readerSettings.value.reciterId,
                onProgress = { done, total -> _prefetchProgress.value = done to total }
            )
            _isPrefetching.value = false
            _prefetchProgress.value = null
            onComplete(count)
        }
    }

    fun clearOfflineCache(onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            repository.clearAllCache()
            onComplete()
        }
    }

    fun exportBackupJson(): String {
        return preferencesManager.exportBackupJson(
            bookmarks = bookmarks.value,
            khatam = khatamProgress.value,
            prefsModel = appPreferences.value
        )
    }

    // Translation and Reciter Selection
    fun setTranslationEdition(edition: TranslationEdition) {
        updateReaderSettings {
            copy(
                translationEditionId = edition.id,
                translationName = "${edition.language} (${edition.name})"
            )
        }
    }

    fun setReciter(reciter: ReciterInfo) {
        updateReaderSettings {
            copy(
                reciterId = reciter.id,
                reciterName = reciter.name
            )
        }
    }

    fun reloadCurrentSurahAyahs() {
        val surahNum = _selectedSurah.value.number
        viewModelScope.launch {
            _isLoadingAyahs.value = true
            stopAudio()
            val list = repository.getAyahsForSurah(
                surahNumber = surahNum,
                editionId = _readerSettings.value.translationEditionId,
                reciterId = _readerSettings.value.reciterId
            )
            _ayahs.value = list
            _isLoadingAyahs.value = false
        }
    }

    // Bookmarks Flow
    val bookmarks: StateFlow<List<BookmarkItem>> = repository.bookmarksFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Reading Progress Flow
    val readingProgress: StateFlow<UserReadingProgress> = repository.readingProgressFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserReadingProgress()
    )

    // Tasbih State
    private val _selectedDhikr = MutableStateFlow(dhikrs.first())
    val selectedDhikr: StateFlow<DhikrItem> = _selectedDhikr.asStateFlow()

    private val _tasbihCount = MutableStateFlow(0)
    val tasbihCount: StateFlow<Int> = _tasbihCount.asStateFlow()

    private val _tasbihTarget = MutableStateFlow(33)
    val tasbihTarget: StateFlow<Int> = _tasbihTarget.asStateFlow()

    val totalTasbihCount: StateFlow<Int> = repository.totalTasbihCountFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    // Prayer & Duas
    private val _prayerTimes = MutableStateFlow(computeCurrentPrayerTimes())
    val prayerTimes: StateFlow<List<PrayerTime>> = _prayerTimes.asStateFlow()

    private val _qiblaBearing = MutableStateFlow(
        PrayerCalculator.calculateQiblaDirection(_appPreferences.value.latitude, _appPreferences.value.longitude)
    )
    val qiblaBearing: StateFlow<Float> = _qiblaBearing.asStateFlow()

    private val _selectedDuaCategory = MutableStateFlow("All")
    val selectedDuaCategory: StateFlow<String> = _selectedDuaCategory.asStateFlow()

    private val _bookmarkedDuas = MutableStateFlow(preferencesManager.loadBookmarkedDuas())
    val bookmarkedDuas: StateFlow<Set<String>> = _bookmarkedDuas.asStateFlow()

    fun setDuaCategory(category: String) {
        _selectedDuaCategory.value = category
    }

    fun toggleDuaBookmark(duaId: String) {
        val current = _bookmarkedDuas.value.toMutableSet()
        if (current.contains(duaId)) current.remove(duaId) else current.add(duaId)
        _bookmarkedDuas.value = current
        preferencesManager.saveBookmarkedDuas(current)
    }

    private fun computeCurrentPrayerTimes(): List<PrayerTime> {
        val prefs = _appPreferences.value
        return PrayerCalculator.getTodayPrayerTimes(
            latitude = prefs.latitude,
            longitude = prefs.longitude,
            calculationMethod = prefs.calculationMethod,
            asrJuristicMethod = prefs.asrJuristicMethod,
            timeZoneId = prefs.timeZoneId,
            use24HourFormat = prefs.use24HourFormat
        )
    }

    fun refreshPrayerAndQibla() {
        val prefs = _appPreferences.value
        _prayerTimes.value = computeCurrentPrayerTimes()
        _qiblaBearing.value = PrayerCalculator.calculateQiblaDirection(prefs.latitude, prefs.longitude)
    }

    // Report, Feedback, Donation States
    private val _reportSuccessTicket = MutableStateFlow<ReportTicket?>(null)
    val reportSuccessTicket: StateFlow<ReportTicket?> = _reportSuccessTicket.asStateFlow()

    private val _feedbackSuccess = MutableStateFlow(false)
    val feedbackSuccess: StateFlow<Boolean> = _feedbackSuccess.asStateFlow()

    private val _donationSuccess = MutableStateFlow(false)
    val donationSuccess: StateFlow<Boolean> = _donationSuccess.asStateFlow()

    private val _lastDonationAmount = MutableStateFlow(0.0)
    val lastDonationAmount: StateFlow<Double> = _lastDonationAmount.asStateFlow()

    fun submitReportTicket(
        category: String,
        surahNumber: Int?,
        ayahNumber: Int?,
        description: String,
        email: String
    ) {
        val ticket = ReportTicket(
            id = "TKT-${UUID.randomUUID().toString().take(8).uppercase()}",
            category = category,
            surahNumber = surahNumber,
            ayahNumber = ayahNumber,
            description = description,
            userEmail = email.trim(),
            deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}",
            androidVersion = "Android ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})",
            timestamp = System.currentTimeMillis(),
            status = "Prepared"
        )
        _reportSuccessTicket.value = ticket
    }

    fun submitFeedback(overallRating: Int, category: String, comments: String, email: String) {
        _feedbackSuccess.value = true
    }

    fun processDonation(amount: Double, planTitle: String) {
        _lastDonationAmount.value = amount
        _donationSuccess.value = true
    }

    fun dismissReportDialog() { _reportSuccessTicket.value = null }
    fun dismissFeedbackDialog() { _feedbackSuccess.value = false }
    fun dismissDonationDialog() { _donationSuccess.value = false }

    // Auth State
    val authUserState: StateFlow<AuthUserState> = authManager.userState

    // Audio Playback
    private var mediaPlayer: MediaPlayer? = null
    private val _isPlayingAudio = MutableStateFlow(false)
    val isPlayingAudio: StateFlow<Boolean> = _isPlayingAudio.asStateFlow()

    private val _currentPlayingAyahIndex = MutableStateFlow<Int?>(null)
    val currentPlayingAyahIndex: StateFlow<Int?> = _currentPlayingAyahIndex.asStateFlow()

    private val _isAudioBuffering = MutableStateFlow(false)
    val isAudioBuffering: StateFlow<Boolean> = _isAudioBuffering.asStateFlow()

    private val _targetScrollAyahNumber = MutableStateFlow<Int?>(null)
    val targetScrollAyahNumber: StateFlow<Int?> = _targetScrollAyahNumber.asStateFlow()

    fun clearTargetScrollAyah() {
        _targetScrollAyahNumber.value = null
    }

    init {
        openSurah(1, 1, recordProgress = false)
    }

    private var openSurahJob: Job? = null
    private var adjacentPrefetchJob: Job? = null

    fun openSurah(surahNumber: Int, targetAyahNumber: Int = 1, recordProgress: Boolean = true) {
        val surah = surahs.find { it.number == surahNumber } ?: surahs.first()
        _selectedSurah.value = surah
        _targetScrollAyahNumber.value = if (targetAyahNumber > 1) targetAyahNumber else null

        val editionId = _readerSettings.value.translationEditionId
        val reciterId = _readerSettings.value.reciterId
        val instant = repository.getInstantCachedAyahs(surahNumber, editionId, reciterId)
        openSurahJob?.cancel()
        openSurahJob = viewModelScope.launch {
            stopAudio()
            if (instant != null && instant.isNotEmpty()) {
                _ayahs.value = instant
                _isLoadingAyahs.value = false
            } else {
                _isLoadingAyahs.value = true
                val list = repository.getAyahsForSurah(
                    surahNumber = surahNumber,
                    editionId = editionId,
                    reciterId = reciterId
                )
                _ayahs.value = list
                _isLoadingAyahs.value = false
            }
            if (recordProgress) {
                repository.saveReadingProgress(surahNumber, targetAyahNumber, surah.nameEnglish)
            }
            prefetchAdjacentSurahs(surahNumber)
        }
    }

    private fun prefetchAdjacentSurahs(surahNumber: Int) {
        adjacentPrefetchJob?.cancel()
        val neighbors = buildList {
            if (surahNumber < 114) add(surahNumber + 1)
            if (surahNumber > 1) add(surahNumber - 1)
        }
        if (neighbors.isEmpty()) return
        adjacentPrefetchJob = viewModelScope.launch {
            repository.prefetchSurahs(
                surahNumbers = neighbors,
                editionId = _readerSettings.value.translationEditionId,
                reciterId = _readerSettings.value.reciterId
            )
        }
    }

    fun startSurahPlayback(surahNumber: Int, ayahNumber: Int = 1) {
        val surah = surahs.find { it.number == surahNumber } ?: surahs.first()
        _selectedSurah.value = surah
        _targetScrollAyahNumber.value = if (ayahNumber > 1) ayahNumber else null
        openSurahJob?.cancel()
        openSurahJob = viewModelScope.launch {
            val editionId = _readerSettings.value.translationEditionId
            val reciterId = _readerSettings.value.reciterId
            val instant = repository.getInstantCachedAyahs(surahNumber, editionId, reciterId)
            val list = if (instant != null && instant.isNotEmpty()) {
                instant
            } else {
                _isLoadingAyahs.value = true
                val loaded = repository.getAyahsForSurah(surahNumber, editionId, reciterId)
                _isLoadingAyahs.value = false
                loaded
            }
            _ayahs.value = list
            repository.saveReadingProgress(surahNumber, ayahNumber, surah.nameEnglish)
            if (list.isNotEmpty()) {
                val idx = (ayahNumber - 1).coerceIn(0, list.lastIndex)
                playAyahAudio(idx)
            }
            prefetchAdjacentSurahs(surahNumber)
        }
    }

    fun openJuz(juz: JuzInfo) {
        openSurah(juz.startSurahNumber, juz.startAyahNumber)
        navigateTo(ScreenDestination.READER)
    }

    fun toggleBookmark(ayah: Ayah, note: String = "") {
        viewModelScope.launch {
            repository.toggleBookmark(ayah, _selectedSurah.value.nameEnglish, note)
        }
    }

    fun saveAyahNote(ayah: Ayah, note: String) {
        viewModelScope.launch {
            repository.saveBookmarkNote(ayah, _selectedSurah.value.nameEnglish, note)
        }
    }

    fun updateBookmarkNote(id: String, note: String) {
        viewModelScope.launch {
            repository.updateBookmarkNoteById(id, note)
        }
    }

    fun deleteBookmark(id: String) {
        viewModelScope.launch {
            repository.removeBookmark(id)
        }
    }

    fun clearAllBookmarks() {
        viewModelScope.launch {
            repository.clearAllBookmarks()
        }
    }

    // Audio Playback controls
    fun playAyahAudio(index: Int, useFallbackBitrate: Boolean = false) {
        val list = _ayahs.value
        if (index < 0 || index >= list.size) {
            stopAudio()
            return
        }

        val ayah = list[index]
        _currentPlayingAyahIndex.value = index
        _isAudioBuffering.value = true

        stopMediaPlayer()

        try {
            val reciterId = _readerSettings.value.reciterId.ifBlank { "ar.alafasy" }
            val audioUrl = if (useFallbackBitrate) {
                HadithData.reciterFallbackAudioUrl(reciterId, ayah.globalNumber)
            } else if (ayah.audioUrl.isNotEmpty() && ayah.audioUrl.contains("/$reciterId/")) {
                ayah.audioUrl
            } else {
                HadithData.reciterAudioUrl(reciterId, ayah.globalNumber)
            }

            mediaPlayer = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(audioUrl)
                setOnPreparedListener { mp ->
                    _isAudioBuffering.value = false
                    _isPlayingAudio.value = true
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && _playbackSpeed.value != 1.0f) {
                        try {
                            mp.playbackParams = mp.playbackParams.setSpeed(_playbackSpeed.value)
                        } catch (_: Exception) {
                        }
                    }
                    mp.start()
                    if (index + 1 < list.size) {
                        val nextAyah = list[index + 1]
                        val nextUrl = HadithData.reciterAudioUrl(reciterId, nextAyah.globalNumber)
                        viewModelScope.launch {
                            repository.warmAudioConnection(nextUrl)
                        }
                    }
                }
                setOnCompletionListener {
                    if (_repeatAyahMode.value) {
                        playAyahAudio(index)
                    } else if (index + 1 < list.size) {
                        playAyahAudio(index + 1)
                    } else if (_sleepAtSurahEnd.value) {
                        _sleepAtSurahEnd.value = false
                        stopAudio()
                    } else if (_readerSettings.value.autoPlayNextSurah && _selectedSurah.value.number < 114) {
                        val nextSurahNum = _selectedSurah.value.number + 1
                        openSurahAndPlay(nextSurahNum)
                    } else {
                        stopAudio()
                    }
                }
                setOnErrorListener { _, _, _ ->
                    if (!useFallbackBitrate) {
                        playAyahAudio(index, useFallbackBitrate = true)
                    } else {
                        _isAudioBuffering.value = false
                        _isPlayingAudio.value = false
                        _currentPlayingAyahIndex.value = null
                    }
                    true
                }
                prepareAsync()
            }
        } catch (e: Exception) {
            _isAudioBuffering.value = false
            _isPlayingAudio.value = false
            _currentPlayingAyahIndex.value = null
        }
    }

    private fun openSurahAndPlay(surahNumber: Int) {
        val surah = surahs.find { it.number == surahNumber } ?: return
        _selectedSurah.value = surah
        viewModelScope.launch {
            _isLoadingAyahs.value = true
            stopMediaPlayer()
            val list = repository.getAyahsForSurah(
                surahNumber = surahNumber,
                editionId = _readerSettings.value.translationEditionId,
                reciterId = _readerSettings.value.reciterId
            )
            _ayahs.value = list
            _isLoadingAyahs.value = false
            repository.saveReadingProgress(surahNumber, 1, surah.nameEnglish)
            if (list.isNotEmpty()) {
                playAyahAudio(0)
            }
        }
    }

    fun togglePlayPauseCurrentSurah() {
        if (_isPlayingAudio.value) {
            pauseAudio()
        } else {
            val player = mediaPlayer
            if (player != null && _currentPlayingAyahIndex.value != null && !_isAudioBuffering.value) {
                try {
                    player.start()
                    _isPlayingAudio.value = true
                    return
                } catch (_: Exception) {
                }
            }
            val idx = _currentPlayingAyahIndex.value ?: 0
            playAyahAudio(idx)
        }
    }

    fun pauseAudio() {
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.pause()
                _isPlayingAudio.value = false
            }
        }
    }

    fun playNextAyah() {
        val current = _currentPlayingAyahIndex.value ?: 0
        if (current + 1 < _ayahs.value.size) {
            playAyahAudio(current + 1)
        }
    }

    fun playPreviousAyah() {
        val current = _currentPlayingAyahIndex.value ?: 0
        if (current > 0) {
            playAyahAudio(current - 1)
        }
    }

    fun jumpToAyah(surahNumber: Int, ayahNumber: Int) {
        openSurah(surahNumber, ayahNumber)
        navigateTo(ScreenDestination.READER)
    }

    fun stopAudio() {
        sleepTimerJob?.cancel()
        _sleepTimerMinutes.value = null
        _sleepRemainingSeconds.value = null
        stopMediaPlayer()
        _isPlayingAudio.value = false
        _currentPlayingAyahIndex.value = null
        _isAudioBuffering.value = false
    }

    private fun stopMediaPlayer() {
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
        } catch (_: Exception) {
        } finally {
            mediaPlayer = null
        }
    }

    // Tasbih controls
    fun incrementTasbih() {
        _tasbihCount.value += 1
        if (_appPreferences.value.hapticFeedback) {
            val isMilestone = _tasbihTarget.value > 0 && _tasbihCount.value % _tasbihTarget.value == 0
            vibrateHaptic(isMilestone)
        }
        viewModelScope.launch {
            repository.logTasbihCount(_selectedDhikr.value.id, 1)
        }
    }

    fun resetTasbih() {
        _tasbihCount.value = 0
    }

    fun setTasbihTarget(target: Int) {
        _tasbihTarget.value = target
    }

    private fun vibrateHaptic(isMilestone: Boolean = false) {
        try {
            val durationMs = when (_appPreferences.value.hapticStrength) {
                "Light" -> if (isMilestone) 65L else 18L
                "Strong" -> if (isMilestone) 120L else 55L
                else -> if (isMilestone) 90L else 32L
            }
            val context = getApplication<Application>()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                vibratorManager?.defaultVibrator?.vibrate(
                    VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE)
                )
            } else {
                @Suppress("DEPRECATION")
                val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vibrator?.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
                } else {
                    @Suppress("DEPRECATION")
                    vibrator?.vibrate(durationMs)
                }
            }
        } catch (_: Exception) {
        }
    }

    // Firebase Auth & Cloud Sync
    fun signInWithGoogle() {
        viewModelScope.launch {
            authManager.signInWithGoogle()
            syncWithCloud()
        }
    }

    fun signOut() {
        viewModelScope.launch {
            authManager.signOut()
        }
    }

    fun syncWithCloud() {
        viewModelScope.launch {
            authManager.syncDataToCloud(
                bookmarks = bookmarks.value,
                progress = readingProgress.value,
                tasbihTotal = totalTasbihCount.value
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        sleepTimerJob?.cancel()
        stopMediaPlayer()
    }

    companion object {
        fun sanitizeDecimalInput(input: String): String {
            if (input.isEmpty()) return ""
            val sb = StringBuilder()
            var seenDot = false
            for (ch in input) {
                if (ch.isDigit()) {
                    sb.append(ch)
                } else if (ch == '.' && !seenDot) {
                    if (sb.isEmpty()) sb.append('0')
                    sb.append('.')
                    seenDot = true
                }
            }
            return sb.toString()
        }
    }
}
