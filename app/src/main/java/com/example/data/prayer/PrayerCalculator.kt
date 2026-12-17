package com.example.data.prayer

import com.example.data.model.CityCoordinates
import com.example.data.model.PrayerTime
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import kotlin.math.PI
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin
import kotlin.math.tan

object PrayerCalculator {

    private val MAKKAH_LAT = Math.toRadians(21.4225)
    private val MAKKAH_LNG = Math.toRadians(39.8262)

    val presetCities: List<CityCoordinates> = listOf(
        CityCoordinates("Makkah", "Saudi Arabia", 21.4225, 39.8262, "Asia/Riyadh"),
        CityCoordinates("Madinah", "Saudi Arabia", 24.4672, 39.6111, "Asia/Riyadh"),
        CityCoordinates("Riyadh", "Saudi Arabia", 24.7136, 46.6753, "Asia/Riyadh"),
        CityCoordinates("Dubai", "UAE", 25.2048, 55.2708, "Asia/Dubai"),
        CityCoordinates("Doha", "Qatar", 25.2854, 51.5310, "Asia/Qatar"),
        CityCoordinates("Cairo", "Egypt", 30.0444, 31.2357, "Africa/Cairo"),
        CityCoordinates("Istanbul", "Turkey", 41.0082, 28.9784, "Europe/Istanbul"),
        CityCoordinates("Karachi", "Pakistan", 24.8607, 67.0011, "Asia/Karachi"),
        CityCoordinates("Lahore", "Pakistan", 31.5204, 74.3587, "Asia/Karachi"),
        CityCoordinates("Islamabad", "Pakistan", 33.6844, 73.0479, "Asia/Karachi"),
        CityCoordinates("Dhaka", "Bangladesh", 23.8103, 90.4125, "Asia/Dhaka"),
        CityCoordinates("Jakarta", "Indonesia", -6.2088, 106.8456, "Asia/Jakarta"),
        CityCoordinates("Kuala Lumpur", "Malaysia", 3.1390, 101.6869, "Asia/Kuala_Lumpur"),
        CityCoordinates("Singapore", "Singapore", 1.3521, 103.8198, "Asia/Singapore"),
        CityCoordinates("London", "United Kingdom", 51.5074, -0.1278, "Europe/London"),
        CityCoordinates("Paris", "France", 48.8566, 2.3522, "Europe/Paris"),
        CityCoordinates("New York", "USA", 40.7128, -74.0060, "America/New_York"),
        CityCoordinates("Chicago", "USA", 41.8781, -87.6298, "America/Chicago"),
        CityCoordinates("Toronto", "Canada", 43.6532, -79.3832, "America/Toronto"),
        CityCoordinates("Sydney", "Australia", -33.8688, 151.2093, "Australia/Sydney")
    )

    fun calculateQiblaDirection(userLat: Double = 21.4225, userLng: Double = 39.8262): Float {
        // Near Kaaba directly
        if (kotlin.math.abs(userLat - 21.4225) < 0.01 && kotlin.math.abs(userLng - 39.8262) < 0.01) {
            return 0f
        }
        val lat1 = Math.toRadians(userLat)
        val lng1 = Math.toRadians(userLng)
        val dLng = MAKKAH_LNG - lng1

        val y = sin(dLng) * cos(MAKKAH_LAT)
        val x = cos(lat1) * sin(MAKKAH_LAT) - sin(lat1) * cos(MAKKAH_LAT) * cos(dLng)
        val bearing = Math.toDegrees(atan2(y, x))
        return ((bearing + 360.0) % 360.0).toFloat()
    }

    private data class MethodAngles(
        val fajrAngle: Double,
        val ishaAngle: Double,
        val ishaIntervalMinutes: Int? = null
    )

    private fun getMethodAngles(calculationMethod: String): MethodAngles {
        return when {
            calculationMethod.contains("ISNA", ignoreCase = true) -> MethodAngles(15.0, 15.0)
            calculationMethod.contains("Umm al-Qura", ignoreCase = true) -> MethodAngles(18.5, 0.0, 90)
            calculationMethod.contains("Egyptian", ignoreCase = true) -> MethodAngles(19.5, 17.5)
            calculationMethod.contains("Karachi", ignoreCase = true) -> MethodAngles(18.0, 18.0)
            calculationMethod.contains("Tehran", ignoreCase = true) -> MethodAngles(17.7, 14.0)
            calculationMethod.contains("Gulf", ignoreCase = true) -> MethodAngles(19.5, 0.0, 90)
            else -> MethodAngles(18.0, 17.0) // MWL
        }
    }

    fun getTodayPrayerTimes(
        latitude: Double = 21.4225,
        longitude: Double = 39.8262,
        calculationMethod: String = "Muslim World League (MWL)",
        asrJuristicMethod: String = "Standard (Shafi'i, Maliki, Hanbali)",
        timeZoneId: String = TimeZone.getDefault().id,
        use24HourFormat: Boolean = false
    ): List<PrayerTime> {
        val tz = TimeZone.getTimeZone(timeZoneId.ifBlank { TimeZone.getDefault().id })
        val cal = Calendar.getInstance(tz)
        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH) + 1
        val day = cal.get(Calendar.DAY_OF_MONTH)

        val currentMinutes = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
        val tzOffsetHours = tz.getOffset(cal.timeInMillis) / (1000.0 * 3600.0)

        // Julian Date calculation
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = floor(y / 100.0)
        val b = 2 - a + floor(a / 4.0)
        val jd = floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5

        // Sun declination & equation of time (NOAA / PrayTimes standard)
        val d = jd - 2451545.0
        val g = fixAngle(357.529 + 0.98560028 * d)
        val q = fixAngle(280.459 + 0.98564736 * d)
        val l = fixAngle(q + 1.915 * sinDeg(g) + 0.020 * sinDeg(2 * g))
        val e = 23.439 - 0.00000036 * d
        val ra = atan2Deg(cosDeg(e) * sinDeg(l), cosDeg(l)) / 15.0
        val eqt = q / 15.0 - fixHour(ra)
        val decl = asinDeg(sinDeg(e) * sinDeg(l))

        // Mid-day (Solar Noon) in hours
        val dhuhrHour = fixHour(12.0 + tzOffsetHours - longitude / 15.0 - eqt)

        val angles = getMethodAngles(calculationMethod)
        val sunriseAngle = 0.833 // standard atmospheric refraction + sun disc

        val sunriseDiff = sunAngleHourOffset(latitude, decl, sunriseAngle)
        val sunriseHour = dhuhrHour - sunriseDiff
        val maghribHour = dhuhrHour + sunriseDiff

        val fajrDiff = sunAngleHourOffset(latitude, decl, angles.fajrAngle)
        val fajrHour = dhuhrHour - fajrDiff

        val asrShadowFactor = if (asrJuristicMethod.contains("Hanafi", ignoreCase = true)) 2.0 else 1.0
        val asrAltitude = atanDeg(1.0 / (asrShadowFactor + tanDeg(kotlin.math.abs(latitude - decl))))
        val asrDiff = sunAngleHourOffset(latitude, decl, -asrAltitude)
        val asrHour = dhuhrHour + asrDiff

        val ishaHour = if (angles.ishaIntervalMinutes != null) {
            maghribHour + angles.ishaIntervalMinutes / 60.0
        } else {
            dhuhrHour + sunAngleHourOffset(latitude, decl, angles.ishaAngle)
        }

        val rawTimes = listOf(
            Triple("Fajr", "الفجر", hoursToMinutes(fajrHour)),
            Triple("Sunrise", "الشروق", hoursToMinutes(sunriseHour)),
            Triple("Dhuhr", "الظهر", hoursToMinutes(dhuhrHour)),
            Triple("Asr", "العصر", hoursToMinutes(asrHour)),
            Triple("Maghrib", "المغرب", hoursToMinutes(maghribHour)),
            Triple("Isha", "العشاء", hoursToMinutes(ishaHour))
        )

        var nextFound = false
        val list = mutableListOf<PrayerTime>()
        val timePattern = if (use24HourFormat) "HH:mm" else "hh:mm a"
        val format = SimpleDateFormat(timePattern, Locale.getDefault()).apply {
            timeZone = tz
        }

        for (pt in rawTimes) {
            val ptMin = pt.third.coerceIn(0, 23 * 60 + 59)
            val isNext = !nextFound && ptMin > currentMinutes
            if (isNext) nextFound = true

            val ptCal = Calendar.getInstance(tz).apply {
                set(Calendar.HOUR_OF_DAY, ptMin / 60)
                set(Calendar.MINUTE, ptMin % 60)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }

            list.add(
                PrayerTime(
                    name = pt.first,
                    arabicName = pt.second,
                    timeFormatted = format.format(ptCal.time),
                    timestampMillis = ptCal.timeInMillis,
                    isNext = isNext
                )
            )
        }

        if (!nextFound && list.isNotEmpty()) {
            list[0] = list[0].copy(isNext = true)
        }

        return list
    }

    fun getNextPrayerCountdown(prayers: List<PrayerTime> = getTodayPrayerTimes()): String {
        val next = prayers.find { it.isNext } ?: prayers.firstOrNull() ?: return "--"
        val now = System.currentTimeMillis()
        var diff = next.timestampMillis - now
        if (diff < 0) {
            diff += 24L * 60L * 60L * 1000L
        }
        val hours = (diff / (1000L * 60L * 60L)) % 24
        val minutes = (diff / (1000L * 60L)) % 60
        return if (hours > 0) "${hours}h ${minutes}m" else "${minutes}m"
    }

    private fun sunAngleHourOffset(lat: Double, decl: Double, angle: Double): Double {
        val num = -sinDeg(angle) - sinDeg(lat) * sinDeg(decl)
        val den = cosDeg(lat) * cosDeg(decl)
        val cosVal = (num / den).coerceIn(-0.999, 0.999)
        return acosDeg(cosVal) / 15.0
    }

    private fun hoursToMinutes(hours: Double): Int {
        val normalized = fixHour(hours)
        return kotlin.math.round(normalized * 60.0).toInt()
    }

    private fun fixAngle(a: Double): Double {
        var r = a - 360.0 * floor(a / 360.0)
        if (r < 0) r += 360.0
        return r
    }

    private fun fixHour(h: Double): Double {
        var r = h - 24.0 * floor(h / 24.0)
        if (r < 0) r += 24.0
        return r
    }

    private fun sinDeg(d: Double) = sin(d * PI / 180.0)
    private fun cosDeg(d: Double) = cos(d * PI / 180.0)
    private fun tanDeg(d: Double) = tan(d * PI / 180.0)
    private fun asinDeg(x: Double) = asin(x.coerceIn(-1.0, 1.0)) * 180.0 / PI
    private fun acosDeg(x: Double) = acos(x.coerceIn(-1.0, 1.0)) * 180.0 / PI
    private fun atanDeg(x: Double) = atan(x) * 180.0 / PI
    private fun atan2Deg(y: Double, x: Double) = atan2(y, x) * 180.0 / PI
}
