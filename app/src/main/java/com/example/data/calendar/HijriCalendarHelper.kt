package com.example.data.calendar

import android.icu.util.Calendar
import android.icu.util.GregorianCalendar
import android.icu.util.IslamicCalendar
import android.os.Build
import com.example.data.model.IslamicEvent
import java.text.SimpleDateFormat
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.chrono.HijrahDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoField
import java.util.Date
import java.util.Locale
import kotlin.math.floor

data class HijriDateInfo(
    val day: Int,
    val monthNumber: Int, // 1..12
    val monthEnglish: String,
    val monthArabic: String,
    val year: Int,
    val formattedEnglish: String,
    val formattedArabic: String,
    val moonPhaseLabel: String,
    val islamicYearProgress: Float
)

object HijriCalendarHelper {

    val hijriMonthsEnglish = listOf(
        "Muharram",
        "Safar",
        "Rabi' al-Awwal",
        "Rabi' al-Thani",
        "Jumada al-Awwal",
        "Jumada al-Thani",
        "Rajab",
        "Sha'ban",
        "Ramadan",
        "Shawwal",
        "Dhu al-Qi'dah",
        "Dhu al-Hijjah"
    )

    val hijriMonthsArabic = listOf(
        "مُحَرَّم",
        "صَفَر",
        "رَبِيع الأَوَّل",
        "رَبِيع الثَّانِي",
        "جُمَادَى الأُولَى",
        "جُمَادَى الآخِرَة",
        "رَجَب",
        "شَعْبَان",
        "رَمَضَان",
        "شَوَّال",
        "ذُو القَعْدَة",
        "ذُو الحِجَّة"
    )

    fun toArabicDigits(value: Int): String {
        val arabicDigits = charArrayOf('٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩')
        return value.toString().map { ch ->
            if (ch.isDigit()) arabicDigits[ch - '0'] else ch
        }.joinToString("")
    }

    fun getTodayHijriDate(offsetDays: Int = 0): HijriDateInfo {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val localDate = LocalDate.now().plusDays(offsetDays.toLong())
            val hijrah = HijrahDate.from(localDate)
            return buildHijriDateInfo(
                day = hijrah.get(ChronoField.DAY_OF_MONTH),
                monthNumber = hijrah.get(ChronoField.MONTH_OF_YEAR),
                year = hijrah.get(ChronoField.YEAR)
            )
        }
        val gregCal = GregorianCalendar()
        gregCal.add(Calendar.DAY_OF_MONTH, offsetDays)
        return gregorianToHijri(gregCal.time)
    }

    fun gregorianToHijri(date: Date): HijriDateInfo {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val localDate = Instant.ofEpochMilli(date.time)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
            val hijrah = HijrahDate.from(localDate)
            return buildHijriDateInfo(
                day = hijrah.get(ChronoField.DAY_OF_MONTH),
                monthNumber = hijrah.get(ChronoField.MONTH_OF_YEAR),
                year = hijrah.get(ChronoField.YEAR)
            )
        }

        val cal = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            IslamicCalendar().apply {
                calculationType = IslamicCalendar.CalculationType.ISLAMIC_UMALQURA
                time = date
            }
        } else {
            IslamicCalendar().apply { time = date }
        }

        val day = cal.get(Calendar.DAY_OF_MONTH)
        val monthIdx = cal.get(Calendar.MONTH).coerceIn(0, 11)
        val year = cal.get(Calendar.YEAR)

        if (year >= 1300) {
            return buildHijriDateInfo(day = day, monthNumber = monthIdx + 1, year = year)
        }

        // Pure Tabular Kuwaiti fallback if ICU fails on older OEM devices
        val greg = java.util.GregorianCalendar().apply { time = date }
        return tabularGregorianToHijri(
            greg.get(java.util.Calendar.YEAR),
            greg.get(java.util.Calendar.MONTH) + 1,
            greg.get(java.util.Calendar.DAY_OF_MONTH)
        )
    }

    private fun buildHijriDateInfo(day: Int, monthNumber: Int, year: Int): HijriDateInfo {
        val monthIdx = (monthNumber - 1).coerceIn(0, 11)
        val monthEn = hijriMonthsEnglish[monthIdx]
        val monthAr = hijriMonthsArabic[monthIdx]

        val moonPhase = when (day) {
            in 1..2 -> "New Crescent Moon (Hilal)"
            in 3..6 -> "Waxing Crescent Moon"
            in 7..9 -> "First Quarter Moon"
            in 10..13 -> "Waxing Gibbous Moon"
            in 14..16 -> "Full Illuminated Moon (Badr)"
            in 17..21 -> "Waning Gibbous Moon"
            in 22..25 -> "Last Quarter Moon"
            else -> "Waning Crescent Moon"
        }

        val dayOfYear = (monthIdx * 29.53f + day).coerceIn(1f, 354f)
        val progress = (dayOfYear / 354f).coerceIn(0f, 1f)

        return HijriDateInfo(
            day = day,
            monthNumber = monthIdx + 1,
            monthEnglish = monthEn,
            monthArabic = monthAr,
            year = year,
            formattedEnglish = "$day $monthEn $year AH",
            formattedArabic = "${toArabicDigits(day)} $monthAr ${toArabicDigits(year)} هـ",
            moonPhaseLabel = moonPhase,
            islamicYearProgress = progress
        )
    }

    private fun tabularGregorianToHijri(year: Int, month: Int, day: Int): HijriDateInfo {
        val m = if (month <= 2) month + 12 else month
        val y = if (month <= 2) year - 1 else year
        val a = y / 100
        val b = 2 - a + a / 4
        val jd = floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524
        val l = jd - 1948440 + 10632
        val n = floor((l - 1) / 10631)
        val l2 = l - 10631 * n + 354
        val j = (floor((10985 - l2) / 5316) * floor((50 * l2) / 17719)) +
            (floor(l2 / 5670) * floor((43 * l2) / 15238))
        val l3 = l2 - floor((30 - j) / 15) * floor((17719 * j) / 50) -
            floor(j / 16) * floor((15238 * j) / 43) + 29
        val hMonth = floor((24.0 * l3) / 709.0).toInt().coerceIn(1, 12)
        val hDay = (l3 - floor((709.0 * hMonth) / 24.0)).toInt().coerceIn(1, 30)
        val hYear = (30 * n + j - 30).toInt()
        return buildHijriDateInfo(day = hDay, monthNumber = hMonth, year = hYear)
    }

    fun hijriToGregorianFormatted(hijriYear: Int, hijriMonth1Based: Int, hijriDay: Int): String {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val safeMonth = hijriMonth1Based.coerceIn(1, 12)
                val firstOfMonth = HijrahDate.of(hijriYear, safeMonth, 1)
                val safeDay = hijriDay.coerceIn(1, firstOfMonth.lengthOfMonth())
                val hijrah = HijrahDate.of(hijriYear, safeMonth, safeDay)
                val localDate = LocalDate.from(hijrah)
                val fmt = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy", Locale.getDefault())
                return localDate.format(fmt)
            }
            val hijriCal = IslamicCalendar().apply {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    calculationType = IslamicCalendar.CalculationType.ISLAMIC_UMALQURA
                }
                set(Calendar.YEAR, hijriYear)
                set(Calendar.MONTH, (hijriMonth1Based - 1).coerceIn(0, 11))
                set(Calendar.DAY_OF_MONTH, hijriDay.coerceIn(1, 30))
            }
            val fmt = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault())
            fmt.format(hijriCal.time)
        } catch (e: Exception) {
            "Invalid Hijri Date"
        }
    }

    fun gregorianYmdToHijri(year: Int, month1Based: Int, day: Int): HijriDateInfo? {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val safeMonth = month1Based.coerceIn(1, 12)
                val first = LocalDate.of(year, safeMonth, 1)
                val safeDay = day.coerceIn(1, first.lengthOfMonth())
                val hijrah = HijrahDate.from(LocalDate.of(year, safeMonth, safeDay))
                return buildHijriDateInfo(
                    day = hijrah.get(ChronoField.DAY_OF_MONTH),
                    monthNumber = hijrah.get(ChronoField.MONTH_OF_YEAR),
                    year = hijrah.get(ChronoField.YEAR)
                )
            }
            val greg = GregorianCalendar(year, (month1Based - 1).coerceIn(0, 11), day.coerceIn(1, 31))
            gregorianToHijri(greg.time)
        } catch (e: Exception) {
            null
        }
    }

    fun enrichEventsWithLiveCountdown(events: List<IslamicEvent>, offsetDays: Int = 0): List<IslamicEvent> {
        val todayHijri = getTodayHijriDate(offsetDays)
        val todayApproxDay = (todayHijri.monthNumber - 1) * 29.53 + todayHijri.day

        return events.map { event ->
            val targetMonthDay = parseMonthDay(event.hijriDate)
            if (targetMonthDay != null) {
                val targetApproxDay = (targetMonthDay.first - 1) * 29.53 + targetMonthDay.second
                var diff = (targetApproxDay - todayApproxDay).toInt()
                if (diff < 0) diff += 354
                event.copy(daysUntil = diff)
            } else {
                event
            }
        }.sortedBy { it.daysUntil }
    }

    private fun parseMonthDay(hijriStr: String): Pair<Int, Int>? {
        val parts = hijriStr.split(" ", limit = 2)
        val day = parts.firstOrNull()?.toIntOrNull() ?: return null
        val monthPart = parts.getOrNull(1) ?: return null
        val monthIdx = hijriMonthsEnglish.indexOfFirst {
            monthPart.contains(it.take(5), ignoreCase = true)
        }
        return if (monthIdx >= 0) Pair(monthIdx + 1, day) else null
    }
}
