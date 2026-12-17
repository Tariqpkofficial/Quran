package com.example.data.local

import android.content.Context
import android.content.SharedPreferences
import com.example.data.model.AppPreferences
import com.example.data.model.BookmarkItem
import com.example.data.model.DhikrItem
import com.example.data.model.KhatamProgress
import com.example.data.model.ReaderSettings
import com.example.data.model.WorshipChecklistState
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PreferencesManager(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("quran_app_prefs", Context.MODE_PRIVATE)

    fun loadAppPreferences(): AppPreferences {
        return AppPreferences(
            calculationMethod = prefs.getString(KEY_CALC_METHOD, "Muslim World League (MWL)") ?: "Muslim World League (MWL)",
            asrJuristicMethod = prefs.getString(KEY_ASR_METHOD, "Standard (Shafi'i, Maliki, Hanbali)") ?: "Standard (Shafi'i, Maliki, Hanbali)",
            adhanNotificationsEnabled = prefs.getBoolean(KEY_NOTIFICATIONS, true),
            arabicFontStyle = prefs.getString(KEY_ARABIC_FONT, "Uthmani Script (Medina Mushaf)") ?: "Uthmani Script (Medina Mushaf)",
            themeMode = prefs.getString(KEY_THEME_MODE, "System Default") ?: "System Default",
            accentColor = prefs.getString(KEY_ACCENT_COLOR, "Emerald Green") ?: "Emerald Green",
            arabicFontSize = prefs.getFloat(KEY_ARABIC_FONT_SIZE, 26f),
            translationFontSize = prefs.getFloat(KEY_TRANS_FONT_SIZE, 14f),
            transliterationFontSize = prefs.getFloat(KEY_TRANSLIT_FONT_SIZE, 13f),
            lineSpacingStyle = prefs.getString(KEY_LINE_SPACING, "Standard") ?: "Standard",
            tajweedHighlighting = prefs.getBoolean(KEY_TAJWEED, true),
            hapticFeedback = prefs.getBoolean(KEY_HAPTIC, true),
            soundFeedback = prefs.getBoolean(KEY_SOUND, true),
            selectedCityName = prefs.getString(KEY_CITY_NAME, "Makkah, Saudi Arabia") ?: "Makkah, Saudi Arabia",
            latitude = prefs.getString(KEY_LATITUDE, "21.4225")?.toDoubleOrNull() ?: 21.4225,
            longitude = prefs.getString(KEY_LONGITUDE, "39.8262")?.toDoubleOrNull() ?: 39.8262,
            timeZoneId = prefs.getString(KEY_TIMEZONE_ID, "Asia/Riyadh") ?: "Asia/Riyadh",
            use24HourFormat = prefs.getBoolean(KEY_USE_24H, false),
            keepScreenOn = prefs.getBoolean(KEY_KEEP_SCREEN_ON, false),
            useArabicNumerals = prefs.getBoolean(KEY_ARABIC_NUMERALS, true),
            autoPlayNextSurah = prefs.getBoolean(KEY_AUTO_NEXT_SURAH, false),
            defaultPlaybackSpeed = prefs.getFloat(KEY_PLAYBACK_SPEED, 1.0f),
            hapticStrength = prefs.getString(KEY_HAPTIC_STRENGTH, "Medium") ?: "Medium",
            mushafViewMode = prefs.getBoolean(KEY_MUSHAF_MODE, false),
            nisabStandard = prefs.getString(KEY_NISAB_STANDARD, "Gold (87.48g)") ?: "Gold (87.48g)",
            tasbihTheme = prefs.getString(KEY_TASBIH_THEME, "Emerald Gold") ?: "Emerald Gold"
        )
    }

    fun saveAppPreferences(preferences: AppPreferences) {
        prefs.edit().apply {
            putString(KEY_CALC_METHOD, preferences.calculationMethod)
            putString(KEY_ASR_METHOD, preferences.asrJuristicMethod)
            putBoolean(KEY_NOTIFICATIONS, preferences.adhanNotificationsEnabled)
            putString(KEY_ARABIC_FONT, preferences.arabicFontStyle)
            putString(KEY_THEME_MODE, preferences.themeMode)
            putString(KEY_ACCENT_COLOR, preferences.accentColor)
            putFloat(KEY_ARABIC_FONT_SIZE, preferences.arabicFontSize)
            putFloat(KEY_TRANS_FONT_SIZE, preferences.translationFontSize)
            putFloat(KEY_TRANSLIT_FONT_SIZE, preferences.transliterationFontSize)
            putString(KEY_LINE_SPACING, preferences.lineSpacingStyle)
            putBoolean(KEY_TAJWEED, preferences.tajweedHighlighting)
            putBoolean(KEY_HAPTIC, preferences.hapticFeedback)
            putBoolean(KEY_SOUND, preferences.soundFeedback)
            putString(KEY_CITY_NAME, preferences.selectedCityName)
            putString(KEY_LATITUDE, preferences.latitude.toString())
            putString(KEY_LONGITUDE, preferences.longitude.toString())
            putString(KEY_TIMEZONE_ID, preferences.timeZoneId)
            putBoolean(KEY_USE_24H, preferences.use24HourFormat)
            putBoolean(KEY_KEEP_SCREEN_ON, preferences.keepScreenOn)
            putBoolean(KEY_ARABIC_NUMERALS, preferences.useArabicNumerals)
            putBoolean(KEY_AUTO_NEXT_SURAH, preferences.autoPlayNextSurah)
            putFloat(KEY_PLAYBACK_SPEED, preferences.defaultPlaybackSpeed)
            putString(KEY_HAPTIC_STRENGTH, preferences.hapticStrength)
            putBoolean(KEY_MUSHAF_MODE, preferences.mushafViewMode)
            putString(KEY_NISAB_STANDARD, preferences.nisabStandard)
            putString(KEY_TASBIH_THEME, preferences.tasbihTheme)
            apply()
        }
    }

    fun loadReaderSettings(): ReaderSettings {
        return ReaderSettings(
            arabicFontSize = prefs.getFloat(KEY_ARABIC_FONT_SIZE, 26f),
            translationFontSize = prefs.getFloat(KEY_TRANS_FONT_SIZE, 14f),
            transliterationFontSize = prefs.getFloat(KEY_TRANSLIT_FONT_SIZE, 13f),
            arabicFontStyle = prefs.getString(KEY_ARABIC_FONT, "Uthmani Script (Medina Mushaf)") ?: "Uthmani Script (Medina Mushaf)",
            showTranslation = prefs.getBoolean(KEY_SHOW_TRANSLATION, true),
            showTransliteration = prefs.getBoolean(KEY_SHOW_TRANSLITERATION, true),
            translationEditionId = prefs.getString(KEY_TRANS_EDITION_ID, "en.sahih") ?: "en.sahih",
            translationName = prefs.getString(KEY_TRANS_NAME, "English - Saheeh International") ?: "English - Saheeh International",
            reciterName = prefs.getString(KEY_RECITER_NAME, "Mishary Rashid Alafasy") ?: "Mishary Rashid Alafasy",
            reciterId = prefs.getString(KEY_RECITER_ID, "ar.alafasy") ?: "ar.alafasy",
            autoScrollWithAudio = prefs.getBoolean(KEY_AUTO_SCROLL, true),
            nightModeParchment = prefs.getBoolean(KEY_PARCHMENT, false),
            lineSpacingStyle = prefs.getString(KEY_LINE_SPACING, "Standard") ?: "Standard",
            tajweedHighlighting = prefs.getBoolean(KEY_TAJWEED, true),
            readingBackgroundTheme = prefs.getString(KEY_READER_BG, "Default") ?: "Default",
            mushafViewMode = prefs.getBoolean(KEY_MUSHAF_MODE, false),
            keepScreenOn = prefs.getBoolean(KEY_KEEP_SCREEN_ON, false),
            useArabicNumerals = prefs.getBoolean(KEY_ARABIC_NUMERALS, true),
            autoPlayNextSurah = prefs.getBoolean(KEY_AUTO_NEXT_SURAH, false)
        )
    }

    fun saveReaderSettings(settings: ReaderSettings) {
        prefs.edit().apply {
            putFloat(KEY_ARABIC_FONT_SIZE, settings.arabicFontSize)
            putFloat(KEY_TRANS_FONT_SIZE, settings.translationFontSize)
            putFloat(KEY_TRANSLIT_FONT_SIZE, settings.transliterationFontSize)
            putString(KEY_ARABIC_FONT, settings.arabicFontStyle)
            putBoolean(KEY_SHOW_TRANSLATION, settings.showTranslation)
            putBoolean(KEY_SHOW_TRANSLITERATION, settings.showTransliteration)
            putString(KEY_TRANS_EDITION_ID, settings.translationEditionId)
            putString(KEY_TRANS_NAME, settings.translationName)
            putString(KEY_RECITER_NAME, settings.reciterName)
            putString(KEY_RECITER_ID, settings.reciterId)
            putBoolean(KEY_AUTO_SCROLL, settings.autoScrollWithAudio)
            putBoolean(KEY_PARCHMENT, settings.nightModeParchment)
            putString(KEY_LINE_SPACING, settings.lineSpacingStyle)
            putBoolean(KEY_TAJWEED, settings.tajweedHighlighting)
            putString(KEY_READER_BG, settings.readingBackgroundTheme)
            putBoolean(KEY_MUSHAF_MODE, settings.mushafViewMode)
            putBoolean(KEY_KEEP_SCREEN_ON, settings.keepScreenOn)
            putBoolean(KEY_ARABIC_NUMERALS, settings.useArabicNumerals)
            putBoolean(KEY_AUTO_NEXT_SURAH, settings.autoPlayNextSurah)
            apply()
        }
    }

    fun loadKhatamProgress(): KhatamProgress {
        val rawJuz = prefs.getStringSet(KEY_KHATAM_COMPLETED_JUZS, emptySet()) ?: emptySet()
        val juzSet = rawJuz.mapNotNull { it.toIntOrNull() }.toSet()
        return KhatamProgress(
            targetDays = prefs.getInt(KEY_KHATAM_TARGET_DAYS, 30),
            currentDay = prefs.getInt(KEY_KHATAM_CURRENT_DAY, 1),
            totalAyahsRead = prefs.getInt(KEY_KHATAM_AYAHS_READ, 0),
            totalAyahsGoal = 6236,
            dailyStreak = prefs.getInt(KEY_KHATAM_STREAK, 0),
            lastCompletedDate = prefs.getString(KEY_KHATAM_LAST_DATE, "") ?: "",
            completedJuzs = juzSet
        )
    }

    fun saveKhatamProgress(progress: KhatamProgress) {
        prefs.edit().apply {
            putInt(KEY_KHATAM_TARGET_DAYS, progress.targetDays)
            putInt(KEY_KHATAM_CURRENT_DAY, progress.currentDay)
            putInt(KEY_KHATAM_AYAHS_READ, progress.totalAyahsRead)
            putInt(KEY_KHATAM_STREAK, progress.dailyStreak)
            putString(KEY_KHATAM_LAST_DATE, progress.lastCompletedDate)
            putStringSet(KEY_KHATAM_COMPLETED_JUZS, progress.completedJuzs.map { it.toString() }.toSet())
            apply()
        }
    }

    fun loadCustomDhikrs(): List<DhikrItem> {
        val json = prefs.getString(KEY_CUSTOM_DHIKRS, null) ?: return emptyList()
        return try {
            val array = JSONArray(json)
            (0 until array.length()).map { i ->
                val obj = array.getJSONObject(i)
                DhikrItem(
                    id = obj.getString("id"),
                    arabicText = obj.getString("arabicText"),
                    transliteration = obj.getString("transliteration"),
                    englishMeaning = obj.getString("englishMeaning"),
                    defaultTarget = obj.optInt("defaultTarget", 33),
                    virtue = obj.optString("virtue", "Custom user remembrance")
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveCustomDhikrs(dhikrs: List<DhikrItem>) {
        val array = JSONArray()
        dhikrs.forEach { d ->
            val obj = JSONObject().apply {
                put("id", d.id)
                put("arabicText", d.arabicText)
                put("transliteration", d.transliteration)
                put("englishMeaning", d.englishMeaning)
                put("defaultTarget", d.defaultTarget)
                put("virtue", d.virtue)
            }
            array.put(obj)
        }
        prefs.edit().putString(KEY_CUSTOM_DHIKRS, array.toString()).apply()
    }

    fun loadBookmarkedDuas(): Set<String> {
        return prefs.getStringSet(KEY_BOOKMARKED_DUAS, emptySet()) ?: emptySet()
    }

    fun saveBookmarkedDuas(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_BOOKMARKED_DUAS, ids).apply()
    }

    fun loadBookmarkedNames(): Set<Int> {
        val raw = prefs.getStringSet(KEY_BOOKMARKED_NAMES, setOf("1", "2", "5", "88")) ?: setOf("1", "2", "5", "88")
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun saveBookmarkedNames(ids: Set<Int>) {
        prefs.edit().putStringSet(KEY_BOOKMARKED_NAMES, ids.map { it.toString() }.toSet()).apply()
    }

    fun loadHadithBookmarks(): Set<String> {
        return prefs.getStringSet(KEY_BOOKMARKED_HADITHS, setOf("nawawi_01", "bukhari_01"))
            ?: setOf("nawawi_01", "bukhari_01")
    }

    fun saveHadithBookmarks(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_BOOKMARKED_HADITHS, ids).apply()
    }

    fun todayDateKey(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }

    fun loadWorshipChecklist(dateKey: String = todayDateKey()): WorshipChecklistState {
        val raw = prefs.getString("${KEY_WORSHIP_PREFIX}_$dateKey", null)
        if (raw.isNullOrBlank()) return WorshipChecklistState(dateKey = dateKey)
        return try {
            val obj = JSONObject(raw)
            WorshipChecklistState(
                dateKey = dateKey,
                fajr = obj.optBoolean("fajr", false),
                dhuhr = obj.optBoolean("dhuhr", false),
                asr = obj.optBoolean("asr", false),
                maghrib = obj.optBoolean("maghrib", false),
                isha = obj.optBoolean("isha", false),
                tahajjud = obj.optBoolean("tahajjud", false),
                duha = obj.optBoolean("duha", false),
                morningAdhkar = obj.optBoolean("morningAdhkar", false),
                eveningAdhkar = obj.optBoolean("eveningAdhkar", false),
                surahMulk = obj.optBoolean("surahMulk", false)
            )
        } catch (e: Exception) {
            WorshipChecklistState(dateKey = dateKey)
        }
    }

    fun saveWorshipChecklist(state: WorshipChecklistState) {
        val obj = JSONObject().apply {
            put("fajr", state.fajr)
            put("dhuhr", state.dhuhr)
            put("asr", state.asr)
            put("maghrib", state.maghrib)
            put("isha", state.isha)
            put("tahajjud", state.tahajjud)
            put("duha", state.duha)
            put("morningAdhkar", state.morningAdhkar)
            put("eveningAdhkar", state.eveningAdhkar)
            put("surahMulk", state.surahMulk)
        }
        prefs.edit().putString("${KEY_WORSHIP_PREFIX}_${state.dateKey}", obj.toString()).apply()
    }

    fun exportBackupJson(bookmarks: List<BookmarkItem>, khatam: KhatamProgress, prefsModel: AppPreferences): String {
        val root = JSONObject()
        root.put("exportedAt", System.currentTimeMillis())
        root.put("app", "Quran Kareem & Islamic Companion")
        root.put("version", "4.0.0")

        val prefsObj = JSONObject().apply {
            put("themeMode", prefsModel.themeMode)
            put("accentColor", prefsModel.accentColor)
            put("city", prefsModel.selectedCityName)
            put("latitude", prefsModel.latitude)
            put("longitude", prefsModel.longitude)
            put("calculationMethod", prefsModel.calculationMethod)
            put("asrMethod", prefsModel.asrJuristicMethod)
            put("arabicFontSize", prefsModel.arabicFontSize.toDouble())
            put("translationFontSize", prefsModel.translationFontSize.toDouble())
        }
        root.put("preferences", prefsObj)

        val khatamObj = JSONObject().apply {
            put("targetDays", khatam.targetDays)
            put("currentDay", khatam.currentDay)
            put("totalAyahsRead", khatam.totalAyahsRead)
            put("dailyStreak", khatam.dailyStreak)
            put("completedJuzs", JSONArray(khatam.completedJuzs.toList()))
        }
        root.put("khatam", khatamObj)

        val bookmarksArray = JSONArray()
        bookmarks.forEach { b ->
            bookmarksArray.put(JSONObject().apply {
                put("id", b.id)
                put("surahNumber", b.surahNumber)
                put("surahName", b.surahName)
                put("ayahNumber", b.ayahNumber)
                put("note", b.note)
            })
        }
        root.put("bookmarks", bookmarksArray)
        return root.toString(2)
    }

    companion object {
        private const val KEY_CALC_METHOD = "calc_method"
        private const val KEY_ASR_METHOD = "asr_method"
        private const val KEY_NOTIFICATIONS = "notifications"
        private const val KEY_ARABIC_FONT = "arabic_font"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_ACCENT_COLOR = "accent_color"
        private const val KEY_ARABIC_FONT_SIZE = "arabic_font_size"
        private const val KEY_TRANS_FONT_SIZE = "trans_font_size"
        private const val KEY_TRANSLIT_FONT_SIZE = "translit_font_size"
        private const val KEY_LINE_SPACING = "line_spacing"
        private const val KEY_TAJWEED = "tajweed"
        private const val KEY_HAPTIC = "haptic"
        private const val KEY_SOUND = "sound"
        private const val KEY_CITY_NAME = "city_name"
        private const val KEY_LATITUDE = "city_latitude"
        private const val KEY_LONGITUDE = "city_longitude"
        private const val KEY_TIMEZONE_ID = "city_timezone"
        private const val KEY_USE_24H = "use_24h_format"
        private const val KEY_KEEP_SCREEN_ON = "keep_screen_on"
        private const val KEY_ARABIC_NUMERALS = "use_arabic_numerals"
        private const val KEY_AUTO_NEXT_SURAH = "auto_next_surah"
        private const val KEY_PLAYBACK_SPEED = "default_playback_speed"
        private const val KEY_HAPTIC_STRENGTH = "haptic_strength"
        private const val KEY_MUSHAF_MODE = "mushaf_view_mode"
        private const val KEY_NISAB_STANDARD = "nisab_standard"
        private const val KEY_TASBIH_THEME = "tasbih_theme"
        private const val KEY_SHOW_TRANSLATION = "show_translation"
        private const val KEY_SHOW_TRANSLITERATION = "show_transliteration"
        private const val KEY_TRANS_EDITION_ID = "trans_edition_id"
        private const val KEY_TRANS_NAME = "trans_name"
        private const val KEY_RECITER_NAME = "reciter_name"
        private const val KEY_RECITER_ID = "reciter_id"
        private const val KEY_AUTO_SCROLL = "auto_scroll"
        private const val KEY_PARCHMENT = "parchment"
        private const val KEY_READER_BG = "reader_bg"
        private const val KEY_KHATAM_TARGET_DAYS = "khatam_target_days"
        private const val KEY_KHATAM_CURRENT_DAY = "khatam_current_day"
        private const val KEY_KHATAM_AYAHS_READ = "khatam_ayahs_read"
        private const val KEY_KHATAM_STREAK = "khatam_streak"
        private const val KEY_KHATAM_LAST_DATE = "khatam_last_date"
        private const val KEY_KHATAM_COMPLETED_JUZS = "khatam_completed_juzs"
        private const val KEY_CUSTOM_DHIKRS = "custom_dhikrs_json"
        private const val KEY_BOOKMARKED_DUAS = "bookmarked_duas"
        private const val KEY_BOOKMARKED_NAMES = "bookmarked_names"
        private const val KEY_BOOKMARKED_HADITHS = "bookmarked_hadiths"
        private const val KEY_WORSHIP_PREFIX = "worship_checklist"
    }
}
