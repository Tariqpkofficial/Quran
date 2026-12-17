package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Ayah
import com.example.data.model.ReaderSettings
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.getArabicFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AyahCard(
    ayah: Ayah,
    isPlaying: Boolean,
    isBookmarked: Boolean,
    savedNote: String = "",
    settings: ReaderSettings,
    onPlayAudio: () -> Unit,
    onToggleBookmark: () -> Unit,
    onOpenTafsir: () -> Unit = {},
    onOpenNote: () -> Unit = {},
    onOpenShare: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val baseCardBg = when (settings.readingBackgroundTheme) {
        "Parchment / Cream" -> Color(0xFFFFFBF0)
        "Soft Mint" -> Color(0xFFF2FAF4)
        "Pure Black OLED" -> Color(0xFF0D0D0D)
        "Night Dark" -> Color(0xFF1E2124)
        else -> MaterialTheme.colorScheme.surface
    }

    val isDarkCard = settings.readingBackgroundTheme == "Pure Black OLED" ||
        settings.readingBackgroundTheme == "Night Dark"

    val cardTextColor = when (settings.readingBackgroundTheme) {
        "Pure Black OLED", "Night Dark" -> Color(0xFFF5F5F5)
        "Parchment / Cream", "Soft Mint" -> Color(0xFF1F2421)
        else -> MaterialTheme.colorScheme.onSurface
    }

    val cardBgColor by animateColorAsState(
        targetValue = if (isPlaying) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
        } else {
            baseCardBg
        },
        label = "card_bg"
    )

    val lineMultiplier = when (settings.lineSpacingStyle) {
        "Compact" -> 1.65f
        "Relaxed" -> 2.35f
        else -> 1.95f
    }

    val cardBorder = if (isPlaying) {
        androidx.compose.foundation.BorderStroke(1.5.dp, IslamicGold.copy(alpha = 0.85f))
    } else {
        androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.14f))
    }

    val highlightedArabic = remember(ayah.textArabic, settings.tajweedHighlighting, cardTextColor, isDarkCard) {
        TajweedHighlighter.highlight(
            arabicText = ayah.textArabic,
            enabled = settings.tajweedHighlighting,
            baseColor = cardTextColor,
            isDarkSurface = isDarkCard
        )
    }

    val badgeLabel = remember(ayah.numberInSurah, settings.useArabicNumerals) {
        TajweedHighlighter.toArabicNumerals(ayah.numberInSurah, settings.useArabicNumerals)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .testTag("ayah_card_${ayah.numberInSurah}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = cardBgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isPlaying) 4.dp else 1.dp),
        border = cardBorder
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header: Verse number Rub-el-Hizb badge & Action buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RubElHizbBadge(
                    number = badgeLabel,
                    size = 38.dp,
                    isHighlighted = isPlaying,
                    accentColor = IslamicGold,
                    primaryColor = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.width(8.dp))

                // Actions row (Play, Tafsir, Note, Bookmark, Copy, Share) with full 48dp touch targets
                FlowRow(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.End,
                    verticalArrangement = Arrangement.Center
                ) {
                    IconButton(
                        onClick = onPlayAudio,
                        modifier = Modifier.testTag("play_ayah_${ayah.numberInSurah}")
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                            contentDescription = if (isPlaying) "Stop audio" else "Play verse",
                            tint = if (isPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    IconButton(
                        onClick = onOpenTafsir,
                        modifier = Modifier.testTag("tafsir_ayah_${ayah.numberInSurah}")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MenuBook,
                            contentDescription = "Read Tafsir",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(19.dp)
                        )
                    }

                    IconButton(
                        onClick = onOpenNote,
                        modifier = Modifier.testTag("note_ayah_${ayah.numberInSurah}")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.EditNote,
                            contentDescription = "Add Note",
                            tint = if (savedNote.isNotEmpty()) IslamicGold else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier.testTag("bookmark_ayah_${ayah.numberInSurah}")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Bookmark",
                            tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            val clip = ClipData.newPlainText(
                                "Quran Verse",
                                "${ayah.textArabic}\n\n${ayah.textEnglish}\n(Surah ${ayah.surahNumber}:${ayah.numberInSurah})"
                            )
                            clipboard.setPrimaryClip(clip)
                            Toast.makeText(context, "Ayah copied to clipboard", Toast.LENGTH_SHORT).show()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ContentCopy,
                            contentDescription = "Copy text",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    IconButton(
                        onClick = onOpenShare,
                        modifier = Modifier.testTag("share_ayah_${ayah.numberInSurah}")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = "Share verse",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Arabic Text with live Tajweed colorization when enabled
            Text(
                text = highlightedArabic,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = getArabicFontFamily(settings.arabicFontStyle),
                    fontSize = settings.arabicFontSize.sp,
                    lineHeight = (settings.arabicFontSize * lineMultiplier).sp,
                    fontWeight = if (settings.arabicFontStyle.contains("Indo", ignoreCase = true)) FontWeight.SemiBold else FontWeight.Normal,
                    letterSpacing = 0.5.sp
                ),
                textAlign = TextAlign.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            )

            // Transliteration
            if (settings.showTransliteration && ayah.transliteration.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                val translitColor = if (isDarkCard) Color(0xFF80CBC4) else MaterialTheme.colorScheme.primary
                Text(
                    text = ayah.transliteration,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = settings.transliterationFontSize.sp,
                        fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.Medium,
                        lineHeight = (settings.transliterationFontSize * 1.5).sp,
                        color = translitColor
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Translation
            if (settings.showTranslation) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = ayah.textEnglish,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = settings.translationFontSize.sp,
                        lineHeight = (settings.translationFontSize * 1.55).sp,
                        color = cardTextColor.copy(alpha = 0.92f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Saved Reflection Note Pill
            if (savedNote.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = IslamicGold.copy(alpha = 0.14f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, IslamicGold.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.EditNote,
                            contentDescription = "Note",
                            tint = IslamicGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = savedNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = cardTextColor.copy(alpha = 0.9f)
                        )
                    }
                }
            }
        }
    }
}
