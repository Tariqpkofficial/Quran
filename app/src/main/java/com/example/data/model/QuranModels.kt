package com.example.data.model

data class Surah(
    val number: Int,
    val nameArabic: String,
    val nameEnglish: String,
    val englishTranslation: String,
    val revelationType: String, // "Meccan" or "Medinan"
    val totalVerses: Int,
    val startJuz: Int,
    val bismillahPre: Boolean = true
)

data class Ayah(
    val numberInSurah: Int,
    val surahNumber: Int,
    val globalNumber: Int,
    val textArabic: String,
    val textEnglish: String,
    val transliteration: String = "",
    val audioUrl: String = "",
    val isBookmarked: Boolean = false
)

data class JuzInfo(
    val number: Int,
    val nameArabic: String,
    val nameEnglish: String,
    val startSurahNumber: Int,
    val startSurahName: String,
    val startAyahNumber: Int
)

data class DuaItem(
    val id: String,
    val title: String,
    val category: String, // e.g. "Rabbana", "Forgiveness", "Guidance", "Protection", "Family"
    val arabicText: String,
    val transliteration: String,
    val englishTranslation: String,
    val surahReference: String,
    val benefit: String = ""
)

data class DhikrItem(
    val id: String,
    val arabicText: String,
    val transliteration: String,
    val englishMeaning: String,
    val defaultTarget: Int = 33,
    val virtue: String = ""
)

data class UserReadingProgress(
    val surahNumber: Int = 1,
    val ayahNumber: Int = 1,
    val surahName: String = "Al-Fatihah",
    val lastReadTimestamp: Long = System.currentTimeMillis(),
    val totalAyahsRead: Int = 0,
    val dailyStreak: Int = 0
)

data class BookmarkItem(
    val id: String = "",
    val surahNumber: Int,
    val surahName: String,
    val ayahNumber: Int,
    val arabicSnippet: String,
    val translationSnippet: String,
    val note: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

data class ReaderSettings(
    val arabicFontSize: Float = 26f,
    val translationFontSize: Float = 14f,
    val transliterationFontSize: Float = 13f,
    val arabicFontStyle: String = "Uthmani Script (Medina Mushaf)",
    val showTranslation: Boolean = true,
    val showTransliteration: Boolean = true,
    val translationEditionId: String = "en.sahih",
    val translationName: String = "English - Saheeh International",
    val reciterName: String = "Mishary Rashid Alafasy",
    val reciterId: String = "ar.alafasy",
    val autoScrollWithAudio: Boolean = true,
    val nightModeParchment: Boolean = false,
    val lineSpacingStyle: String = "Standard", // "Compact", "Standard", "Relaxed"
    val tajweedHighlighting: Boolean = true,
    val readingBackgroundTheme: String = "Default", // "Default", "Parchment / Cream", "Soft Mint", "Pure Black OLED", "Night Dark"
    val mushafViewMode: Boolean = false,
    val keepScreenOn: Boolean = false,
    val useArabicNumerals: Boolean = true,
    val autoPlayNextSurah: Boolean = false
)

data class PrayerTime(
    val name: String,
    val arabicName: String,
    val timeFormatted: String,
    val timestampMillis: Long,
    val isNext: Boolean = false
)

data class CityCoordinates(
    val name: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    val timeZoneId: String
)

data class AyahTafsir(
    val surahNumber: Int,
    val ayahNumber: Int,
    val arabicTafsir: String,
    val englishTafsir: String,
    val sourceName: String = "Tafsir Al-Jalalayn & Al-Muyassar"
)

data class QuranSearchResult(
    val surahNumber: Int,
    val surahName: String,
    val ayahNumber: Int,
    val arabicText: String,
    val translationText: String
)

data class WorshipChecklistState(
    val dateKey: String,
    val fajr: Boolean = false,
    val dhuhr: Boolean = false,
    val asr: Boolean = false,
    val maghrib: Boolean = false,
    val isha: Boolean = false,
    val tahajjud: Boolean = false,
    val duha: Boolean = false,
    val morningAdhkar: Boolean = false,
    val eveningAdhkar: Boolean = false,
    val surahMulk: Boolean = false
) {
    val fardCompletedCount: Int
        get() = listOf(fajr, dhuhr, asr, maghrib, isha).count { it }

    val totalCompletedCount: Int
        get() = listOf(fajr, dhuhr, asr, maghrib, isha, tahajjud, duha, morningAdhkar, eveningAdhkar, surahMulk).count { it }
}

data class HadithItem(
    val id: String,
    val collectionName: String, // e.g. "Sahih al-Bukhari", "Sahih Muslim", "40 Hadith Nawawi"
    val hadithNumber: String,
    val chapter: String,
    val narrator: String,
    val arabicText: String,
    val englishTranslation: String,
    val urduTranslation: String = "",
    val grade: String = "Sahih",
    val topicCategory: String = "Faith",
    val commentary: String = "",
    val isBookmarked: Boolean = false
)

data class TranslationEdition(
    val id: String,
    val name: String,
    val language: String,
    val languageCode: String,
    val translator: String,
    val isPopular: Boolean = false,
    val countryOrRegion: String = "Global"
)

data class ReciterInfo(
    val id: String,
    val name: String,
    val style: String,
    val country: String,
    val bitrate: Int = 128,
    val badge: String = "Hafiz & Qari"
)

data class ReportTicket(
    val id: String,
    val category: String,
    val surahNumber: Int? = null,
    val ayahNumber: Int? = null,
    val description: String,
    val userEmail: String,
    val deviceModel: String,
    val androidVersion: String,
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "Submitted"
)

data class FeedbackEntry(
    val id: String,
    val overallRating: Int,
    val category: String,
    val comments: String,
    val userEmail: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

data class DonationPlan(
    val id: String,
    val title: String,
    val subtitle: String,
    val iconName: String,
    val suggestedAmountUsd: Double,
    val impactDescription: String
)

data class AllahName(
    val number: Int,
    val arabicText: String,
    val transliteration: String,
    val englishMeaning: String,
    val explanation: String,
    val category: String = "Majesty"
)

data class IslamicEvent(
    val id: String,
    val name: String,
    val arabicName: String,
    val hijriDate: String,
    val description: String,
    val daysUntil: Int,
    val category: String
)

data class TajweedRule(
    val name: String,
    val arabicName: String,
    val description: String,
    val exampleArabic: String,
    val exampleSurah: String,
    val colorHex: String
)

data class ZakatCalculationResult(
    val totalAssets: Double,
    val totalLiabilities: Double,
    val netZakatable: Double,
    val nisabThreshold: Double,
    val isEligible: Boolean,
    val zakatPayable: Double,
    val currency: String = "USD",
    val nisabStandardLabel: String = "Gold (87.48g)",
    val goldValue: Double = 0.0,
    val silverValue: Double = 0.0,
    val cashAndInvestments: Double = 0.0
)

data class KhatamProgress(
    val targetDays: Int = 30,
    val currentDay: Int = 1,
    val totalAyahsRead: Int = 0,
    val totalAyahsGoal: Int = 6236,
    val dailyStreak: Int = 0,
    val lastCompletedDate: String = "",
    val completedJuzs: Set<Int> = emptySet()
)

data class AppPreferences(
    val calculationMethod: String = "Muslim World League (MWL)",
    val asrJuristicMethod: String = "Standard (Shafi'i, Maliki, Hanbali)",
    val adhanNotificationsEnabled: Boolean = true,
    val arabicFontStyle: String = "Uthmani Script (Medina Mushaf)",
    val themeMode: String = "System Default", // "System Default", "Light Mode", "Dark Mode", "AMOLED Black", "Warm Sepia"
    val accentColor: String = "Emerald Green", // "Emerald Green", "Desert Gold", "Royal Midnight Blue", "Natural Earth", "Ruby Crimson"
    val arabicFontSize: Float = 26f,
    val translationFontSize: Float = 14f,
    val transliterationFontSize: Float = 13f,
    val lineSpacingStyle: String = "Standard",
    val tajweedHighlighting: Boolean = true,
    val hapticFeedback: Boolean = true,
    val soundFeedback: Boolean = true,
    val selectedCityName: String = "Makkah, Saudi Arabia",
    val latitude: Double = 21.4225,
    val longitude: Double = 39.8262,
    val timeZoneId: String = "Asia/Riyadh",
    val use24HourFormat: Boolean = false,
    val keepScreenOn: Boolean = false,
    val useArabicNumerals: Boolean = true,
    val autoPlayNextSurah: Boolean = false,
    val defaultPlaybackSpeed: Float = 1.0f,
    val hapticStrength: String = "Medium", // "Light", "Medium", "Strong"
    val mushafViewMode: Boolean = false,
    val nisabStandard: String = "Gold (87.48g)", // "Gold (87.48g)", "Silver (612.36g)"
    val tasbihTheme: String = "Emerald Gold" // "Emerald Gold", "Royal Sapphire", "Amber Pearl", "Obsidian"
)
