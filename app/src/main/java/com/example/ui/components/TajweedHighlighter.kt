package com.example.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle

object TajweedHighlighter {

    // Standard Tajweed palette harmonized for high legibility on light, cream, and dark backgrounds
    private val ColorGhunnah = Color(0xFF0D9488)      // Teal - Ghunnah (Nasalization نّ / مّ)
    private val ColorQalqalah = Color(0xFF2563EB)     // Royal Blue - Qalqalah (ق ط ب ج د + sukun)
    private val ColorMadd = Color(0xFFD97706)         // Amber Gold - Madd / Prolongation (ٓ / ٰ)
    private val ColorTanween = Color(0xFF16A34A)      // Emerald - Tanween / Noon Sakinah rules
    private val ColorLafzAllah = Color(0xFF9333EA)    // Royal Violet - Lafz Al-Jalalah / Shaddah emphasis

    private val qalqalahLetters = setOf('ق', 'ط', 'ب', 'ج', 'د')
    private val sukunChars = setOf('\u0652', '\u06E1') // Arabic sukun & Quranic small high dotless head of khah
    private val maddMarks = setOf('\u0653', '\u0670', '\u06E4') // Maddah above, superscript alef, small high madda
    private val tanweenMarks = setOf('\u064B', '\u064C', '\u064D') // Fathatan, Dammatan, Kasratan
    private val shaddah = '\u0651'

    fun toArabicNumerals(number: Int, useArabicNumerals: Boolean = true): String {
        if (!useArabicNumerals) return number.toString()
        val arabicDigits = charArrayOf('٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩')
        return number.toString().map { ch ->
            if (ch.isDigit()) arabicDigits[ch - '0'] else ch
        }.joinToString("")
    }

    fun highlight(
        arabicText: String,
        enabled: Boolean,
        baseColor: Color,
        isDarkSurface: Boolean = false
    ): AnnotatedString {
        if (!enabled) {
            return AnnotatedString(arabicText)
        }

        val ghunnahColor = if (isDarkSurface) Color(0xFF2DD4BF) else ColorGhunnah
        val qalqalahColor = if (isDarkSurface) Color(0xFF60A5FA) else ColorQalqalah
        val maddColor = if (isDarkSurface) Color(0xFFFBBF24) else ColorMadd
        val tanweenColor = if (isDarkSurface) Color(0xFF4ADE80) else ColorTanween
        val allahColor = if (isDarkSurface) Color(0xFFC084FC) else ColorLafzAllah

        return buildAnnotatedString {
            var i = 0
            while (i < arabicText.length) {
                // Highlight majestic word "الله"
                if (arabicText.startsWith("اللَّهِ", i) ||
                    arabicText.startsWith("اللَّهُ", i) ||
                    arabicText.startsWith("اللَّهَ", i) ||
                    arabicText.startsWith("ٱللَّهِ", i) ||
                    arabicText.startsWith("ٱللَّهُ", i) ||
                    arabicText.startsWith("ٱللَّهَ", i)
                ) {
                    val wordLen = if (arabicText.startsWith("ٱ", i)) 7 else 6
                    val end = (i + wordLen).coerceAtMost(arabicText.length)
                    withStyle(SpanStyle(color = allahColor, fontWeight = FontWeight.SemiBold)) {
                        append(arabicText.substring(i, end))
                    }
                    i = end
                    continue
                }

                val ch = arabicText[i]
                val next = arabicText.getOrNull(i + 1)
                val next2 = arabicText.getOrNull(i + 2)

                when {
                    // Ghunnah on Noon/Meem Mushaddadah
                    (ch == 'ن' || ch == 'م') && (next == shaddah || next2 == shaddah) -> {
                        val end = minOf(i + 3, arabicText.length)
                        withStyle(SpanStyle(color = ghunnahColor)) {
                            append(arabicText.substring(i, end))
                        }
                        i = end
                    }
                    // Qalqalah letter followed by sukun
                    ch in qalqalahLetters && next in sukunChars -> {
                        withStyle(SpanStyle(color = qalqalahColor)) {
                            append(ch)
                            append(next!!)
                        }
                        i += 2
                    }
                    // Noon Sakinah (نْ)
                    ch == 'ن' && next in sukunChars -> {
                        withStyle(SpanStyle(color = tanweenColor)) {
                            append(ch)
                            append(next!!)
                        }
                        i += 2
                    }
                    // Tanween marks
                    ch in tanweenMarks -> {
                        withStyle(SpanStyle(color = tanweenColor)) {
                            append(ch)
                        }
                        i += 1
                    }
                    // Madd prolongation signs
                    ch in maddMarks -> {
                        withStyle(SpanStyle(color = maddColor)) {
                            append(ch)
                        }
                        i += 1
                    }
                    else -> {
                        withStyle(SpanStyle(color = baseColor)) {
                            append(ch)
                        }
                        i += 1
                    }
                }
            }
        }
    }
}
