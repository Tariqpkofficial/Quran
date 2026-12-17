package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.Ayah
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.IslamicGoldLight

@Composable
fun AyahShareDialog(
    ayah: Ayah,
    surahName: String,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var includeArabic by remember { mutableStateOf(true) }
    var includeTranslation by remember { mutableStateOf(true) }
    var includeTranslit by remember { mutableStateOf(ayah.transliteration.isNotEmpty()) }
    var cardStyle by remember { mutableStateOf("Emerald") } // "Emerald", "Parchment", "Midnight"

    val shareableText = buildString {
        if (includeArabic) {
            append("${ayah.textArabic}\n\n")
        }
        if (includeTranslit && ayah.transliteration.isNotEmpty()) {
            append("${ayah.transliteration}\n\n")
        }
        if (includeTranslation && ayah.textEnglish.isNotEmpty()) {
            append("\"${ayah.textEnglish}\"\n\n")
        }
        append("— Surah $surahName (${ayah.surahNumber}:${ayah.numberInSurah})\n")
        append("Shared via Quran Kareem")
    }.trim()

    val previewGradient = when (cardStyle) {
        "Parchment" -> Brush.verticalGradient(listOf(Color(0xFFFFFBF0), Color(0xFFF5EBD6)))
        "Midnight" -> Brush.verticalGradient(listOf(Color(0xFF0A192F), Color(0xFF061121)))
        else -> Brush.verticalGradient(listOf(Color(0xFF064E3B), Color(0xFF032D22)))
    }
    val previewPrimaryColor = when (cardStyle) {
        "Parchment" -> Color(0xFF5D3A00)
        else -> Color.White
    }
    val previewAccentColor = when (cardStyle) {
        "Parchment" -> Color(0xFF926300)
        else -> IslamicGoldLight
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp)
                .testTag("ayah_share_dialog"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Share Noble Verse",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Theme Style Selector
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Emerald", "Parchment", "Midnight").forEach { style ->
                        FilterChip(
                            selected = cardStyle == style,
                            onClick = { cardStyle = style },
                            label = { Text(style, style = MaterialTheme.typography.labelSmall) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Decorated Visual Verse Card Preview
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(previewGradient)
                        .border(1.2.dp, IslamicGold.copy(alpha = 0.6f), RoundedCornerShape(18.dp))
                        .padding(18.dp)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "SURAH ${surahName.uppercase()} • ${ayah.surahNumber}:${ayah.numberInSurah}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = previewAccentColor,
                            letterSpacing = 1.sp
                        )
                        if (includeArabic) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = ayah.textArabic,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontFamily = AmiriFontFamily,
                                    fontSize = 22.sp,
                                    lineHeight = 36.sp
                                ),
                                fontWeight = FontWeight.Bold,
                                color = previewPrimaryColor,
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        if (includeTranslit && ayah.transliteration.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = ayah.transliteration,
                                style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                color = previewAccentColor
                            )
                        }
                        if (includeTranslation && ayah.textEnglish.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "\"${ayah.textEnglish}\"",
                                style = MaterialTheme.typography.bodyMedium,
                                color = previewPrimaryColor.copy(alpha = 0.9f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Content Toggles
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = includeArabic,
                        onClick = { if (includeTranslation || !includeArabic) includeArabic = !includeArabic },
                        label = { Text("Arabic", style = MaterialTheme.typography.labelSmall) }
                    )
                    FilterChip(
                        selected = includeTranslation,
                        onClick = { if (includeArabic || !includeTranslation) includeTranslation = !includeTranslation },
                        label = { Text("Translation", style = MaterialTheme.typography.labelSmall) }
                    )
                    if (ayah.transliteration.isNotEmpty()) {
                        FilterChip(
                            selected = includeTranslit,
                            onClick = { includeTranslit = !includeTranslit },
                            label = { Text("Translit", style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            val clip = ClipData.newPlainText("Quran Ayah", shareableText)
                            clipboard.setPrimaryClip(clip)
                            Toast.makeText(context, "Ayah copied to clipboard!", Toast.LENGTH_SHORT).show()
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Copy")
                    }

                    Button(
                        onClick = {
                            val sendIntent = Intent().apply {
                                action = Intent.ACTION_SEND
                                putExtra(Intent.EXTRA_TEXT, shareableText)
                                type = "text/plain"
                            }
                            val shareIntent = Intent.createChooser(sendIntent, "Share Ayah via")
                            context.startActivity(shareIntent)
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Share")
                    }
                }
            }
        }
    }
}
