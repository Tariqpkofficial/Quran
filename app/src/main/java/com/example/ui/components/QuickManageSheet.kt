package com.example.ui.components

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.AppPreferences
import com.example.data.model.ReaderSettings
import com.example.data.repository.HadithData
import com.example.ui.theme.BluePrimaryLight
import com.example.ui.theme.EarthPrimaryLight
import com.example.ui.theme.EmeraldPrimaryLight
import com.example.ui.theme.GoldPrimaryLight
import com.example.ui.theme.RubyPrimaryLight
import com.example.ui.viewmodel.ScreenDestination

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuickManageSheet(
    preferences: AppPreferences,
    readerSettings: ReaderSettings,
    cachedSurahsCount: Int,
    isPrefetching: Boolean,
    prefetchProgress: Pair<Int, Int>?,
    onSetThemeMode: (String) -> Unit,
    onSetAccentColor: (String) -> Unit,
    onUpdateReaderSettings: (ReaderSettings.() -> ReaderSettings) -> Unit,
    onDownloadJuzAmma: ((Int) -> Unit) -> Unit,
    onDownloadFullQuran: ((Int) -> Unit) -> Unit,
    onClearCache: (() -> Unit) -> Unit,
    onNavigate: (ScreenDestination) -> Unit,
    onDismiss: () -> Unit,
    onApplyPreset: (String) -> Unit = {}
) {
    val context = LocalContext.current
    var showCountryPicker by remember { mutableStateOf(false) }
    var showReciterPicker by remember { mutableStateOf(false) }

    val themeModes = listOf(
        "System Default",
        "Light Mode",
        "Dark Mode",
        "AMOLED Black",
        "Warm Sepia"
    )
    val accents = listOf(
        "Emerald Green" to EmeraldPrimaryLight,
        "Desert Gold" to GoldPrimaryLight,
        "Royal Midnight Blue" to BluePrimaryLight,
        "Natural Earth" to EarthPrimaryLight,
        "Ruby Crimson" to RubyPrimaryLight
    )
    val presets = listOf(
        "Easy Large Print" to "Big text, clear spacing, easy eyes",
        "Study & Tafsir" to "Arabic + meaning + phonetic",
        "Pure Mushaf" to "Continuous classic book view",
        "Night Comfort" to "Warm cream & gentle brightness"
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .widthIn(max = 580.dp)
                .heightIn(max = 700.dp)
                .testTag("quick_manage_dialog"),
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Tune,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Easy Control Center",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "1-tap presets, countries, Qari voices & all tools",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("quick_manage_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Close Easy Control Center",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

                // 0. 1-Tap Easy Experience Presets
                Text(
                    text = "1-Tap Reading Modes (Easiest Setup)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    presets.forEach { (title, desc) ->
                        Surface(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable {
                                    onApplyPreset(title)
                                    Toast.makeText(context, "$title mode applied", Toast.LENGTH_SHORT).show()
                                }
                                .testTag("preset_${title.lowercase().replace(" ", "_")}"),
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                        ) {
                            Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)) {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = desc,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))

                // 1. Country Translation & Famous Qari/Hafiz Cards
                Text(
                    text = "Language & Reciter (Worldwide)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { showCountryPicker = true }
                        .testTag("quick_pick_country_translation"),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Public,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Country & Translation (${HadithData.translationEditions.size})",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = readerSettings.translationName,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            imageVector = Icons.Filled.ChevronRight,
                            contentDescription = "Choose Language",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { showReciterPicker = true }
                        .testTag("quick_pick_reciter"),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.RecordVoiceOver,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Qari & Hafiz Voice (${HadithData.reciters.size} Voices)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = readerSettings.reciterName,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            imageVector = Icons.Filled.ChevronRight,
                            contentDescription = "Choose Qari",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))

                // 2. Theme & Accent Colors
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Palette,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Theme & Accent Color",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    themeModes.forEach { mode ->
                        val selected = preferences.themeMode.equals(mode, ignoreCase = true)
                        FilterChip(
                            selected = selected,
                            onClick = { onSetThemeMode(mode) },
                            label = { Text(mode, style = MaterialTheme.typography.labelSmall) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    accents.forEach { (name, color) ->
                        val selected = preferences.accentColor.equals(name, ignoreCase = true)
                        Box(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(color)
                                .border(
                                    width = if (selected) 3.dp else 1.dp,
                                    color = if (selected) MaterialTheme.colorScheme.onSurface else Color.White.copy(alpha = 0.5f),
                                    shape = CircleShape
                                )
                                .clickable { onSetAccentColor(name) }
                                .testTag("quick_accent_${name.lowercase().replace(" ", "_")}"),
                            contentAlignment = Alignment.Center
                        ) {
                            if (selected) {
                                Icon(
                                    imageVector = Icons.Filled.Check,
                                    contentDescription = "$name selected",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))

                // 3. Reading Font Size & Quick View Toggles
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.FormatSize,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Reading Size & Layout",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SizeStepperCard(
                        label = "Arabic",
                        valueText = "${readerSettings.arabicFontSize.toInt()}sp",
                        onDecrease = {
                            onUpdateReaderSettings {
                                copy(arabicFontSize = (arabicFontSize - 2f).coerceAtLeast(18f))
                            }
                        },
                        onIncrease = {
                            onUpdateReaderSettings {
                                copy(arabicFontSize = (arabicFontSize + 2f).coerceAtMost(42f))
                            }
                        },
                        modifier = Modifier.weight(1f),
                        testTagPrefix = "quick_arabic_size"
                    )
                    SizeStepperCard(
                        label = "Translation",
                        valueText = "${readerSettings.translationFontSize.toInt()}sp",
                        onDecrease = {
                            onUpdateReaderSettings {
                                copy(translationFontSize = (translationFontSize - 1f).coerceAtLeast(12f))
                            }
                        },
                        onIncrease = {
                            onUpdateReaderSettings {
                                copy(translationFontSize = (translationFontSize + 1f).coerceAtMost(28f))
                            }
                        },
                        modifier = Modifier.weight(1f),
                        testTagPrefix = "quick_translation_size"
                    )
                }

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = readerSettings.mushafViewMode,
                        onClick = { onUpdateReaderSettings { copy(mushafViewMode = !mushafViewMode) } },
                        label = { Text("Mushaf Page") }
                    )
                    FilterChip(
                        selected = readerSettings.tajweedHighlighting,
                        onClick = { onUpdateReaderSettings { copy(tajweedHighlighting = !tajweedHighlighting) } },
                        label = { Text("Tajweed Colors") }
                    )
                    FilterChip(
                        selected = readerSettings.showTranslation,
                        onClick = { onUpdateReaderSettings { copy(showTranslation = !showTranslation) } },
                        label = { Text("Translation") }
                    )
                    FilterChip(
                        selected = readerSettings.showTransliteration,
                        onClick = { onUpdateReaderSettings { copy(showTransliteration = !showTransliteration) } },
                        label = { Text("Transliteration") }
                    )
                    FilterChip(
                        selected = readerSettings.autoPlayNextSurah,
                        onClick = { onUpdateReaderSettings { copy(autoPlayNextSurah = !autoPlayNextSurah) } },
                        label = { Text("Auto-Next Surah") }
                    )
                    FilterChip(
                        selected = readerSettings.keepScreenOn,
                        onClick = { onUpdateReaderSettings { copy(keepScreenOn = !keepScreenOn) } },
                        label = { Text("Keep Screen On") }
                    )
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))

                // 4. Fast Offline Storage Manager
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Offline Quran Download",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "$cachedSurahsCount / 114 cached",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        if (isPrefetching && prefetchProgress != null) {
                            val (done, total) = prefetchProgress
                            val fraction = if (total > 0) done.toFloat() / total.toFloat() else 0f
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                LinearProgressIndicator(
                                    progress = { fraction.coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(3.dp))
                                )
                                Text(
                                    text = "Caching $done of $total Surahs in parallel...",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    onDownloadJuzAmma { count ->
                                        Toast.makeText(
                                            context,
                                            "Saved $count Surahs (Al-Fatihah + Juz Amma)",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                },
                                enabled = !isPrefetching,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("quick_download_juz_amma_button"),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CloudDownload,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Juz Amma", maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }

                            OutlinedButton(
                                onClick = {
                                    onDownloadFullQuran { count ->
                                        Toast.makeText(
                                            context,
                                            "Downloaded $count of 114 Surahs offline",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                },
                                enabled = !isPrefetching,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("quick_download_full_quran_button"),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Full 114", maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }

                            IconButton(
                                onClick = {
                                    onClearCache {
                                        Toast.makeText(context, "Offline cache cleared", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                enabled = !isPrefetching && cachedSurahsCount > 0,
                                modifier = Modifier.testTag("quick_clear_cache_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.DeleteSweep,
                                    contentDescription = "Clear Offline Cache"
                                )
                            }
                        }
                    }
                }

                // 5. Complete Easy App Directory (All Tools & Pages in 1 Tap)
                Text(
                    text = "All App Tools & Features (1-Tap Open)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                val allFeatures = listOf(
                    Triple("Read Quran", Icons.Filled.AutoStories, ScreenDestination.READER),
                    Triple("Khatam 30-Day Plan", Icons.Filled.AutoAwesome, ScreenDestination.KHATAM_PLANNER),
                    Triple("Salah & Worship Log", Icons.Filled.Checklist, ScreenDestination.WORSHIP_TRACKER),
                    Triple("Digital Tasbih", Icons.Filled.TouchApp, ScreenDestination.TASBIH),
                    Triple("Prayer Times & Qibla", Icons.Filled.Explore, ScreenDestination.PRAYER_DUA),
                    Triple("99 Names of Allah", Icons.Filled.Star, ScreenDestination.ASMA_UL_HUSNA),
                    Triple("Authentic Hadith", Icons.Filled.MenuBook, ScreenDestination.HADITH),
                    Triple("Zakat Calculator", Icons.Filled.Calculate, ScreenDestination.ZAKAT_CALCULATOR),
                    Triple("Hijri Calendar", Icons.Filled.CalendarMonth, ScreenDestination.ISLAMIC_CALENDAR),
                    Triple("About the Quran", Icons.Filled.Info, ScreenDestination.ABOUT_QURAN),
                    Triple("Cloud Sync & Backup", Icons.Filled.CloudSync, ScreenDestination.PROFILE_SYNC),
                    Triple("All App Settings", Icons.Filled.Settings, ScreenDestination.SETTINGS),
                    Triple("Sadaqah & Support", Icons.Filled.Favorite, ScreenDestination.DONATION),
                    Triple("Send Feedback", Icons.Filled.Feedback, ScreenDestination.FEEDBACK),
                    Triple("Report Verse Typo", Icons.Filled.BugReport, ScreenDestination.REPORT),
                    Triple("Contact & Help", Icons.Filled.SupportAgent, ScreenDestination.CONTACT)
                )

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    allFeatures.forEach { (label, icon, dest) ->
                        QuickShortcutChip(
                            label = label,
                            icon = icon,
                            onClick = {
                                onDismiss()
                                onNavigate(dest)
                            }
                        )
                    }
                }
            }
        }
    }

    if (showCountryPicker) {
        TranslationCountryPickerDialog(
            editions = HadithData.translationEditions,
            selectedEditionId = readerSettings.translationEditionId,
            onSelectEdition = { edition ->
                onUpdateReaderSettings {
                    copy(
                        translationEditionId = edition.id,
                        translationName = "${edition.language} (${edition.name})"
                    )
                }
            },
            onDismiss = { showCountryPicker = false }
        )
    }

    if (showReciterPicker) {
        ReciterPickerDialog(
            reciters = HadithData.reciters,
            selectedReciterId = readerSettings.reciterId,
            onSelectReciter = { reciter ->
                onUpdateReaderSettings {
                    copy(
                        reciterId = reciter.id,
                        reciterName = reciter.name
                    )
                }
            },
            onDismiss = { showReciterPicker = false }
        )
    }
}

@Composable
private fun SizeStepperCard(
    label: String,
    valueText: String,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit,
    modifier: Modifier = Modifier,
    testTagPrefix: String
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "$label ($valueText)",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(
                    onClick = onDecrease,
                    modifier = Modifier.testTag("${testTagPrefix}_dec")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Remove,
                        contentDescription = "Decrease $label size"
                    )
                }
                IconButton(
                    onClick = onIncrease,
                    modifier = Modifier.testTag("${testTagPrefix}_inc")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Increase $label size"
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickShortcutChip(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
