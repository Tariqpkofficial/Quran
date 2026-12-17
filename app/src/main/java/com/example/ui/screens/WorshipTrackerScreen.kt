package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.WbTwilight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.EasyControlsIconAction
import com.example.ui.theme.IslamicGold
import com.example.ui.viewmodel.QuranViewModel
import com.example.ui.viewmodel.ScreenDestination

@Composable
fun WorshipTrackerScreen(
    viewModel: QuranViewModel,
    modifier: Modifier = Modifier
) {
    val checklist by viewModel.worshipChecklist.collectAsState()
    val progress = checklist.totalCompletedCount / 10f

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("worship_tracker_screen")
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { viewModel.navigateBack() },
                    modifier = Modifier.testTag("worship_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Daily Worship Tracker",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "مُتَابَعَةُ العِبَادَاتِ • ${checklist.dateKey}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                EasyControlsIconAction(
                    onClick = { viewModel.setQuickManageVisible(true) },
                    testTag = "worship_easy_controls_button"
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 840.dp)
                .align(Alignment.CenterHorizontally)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Daily Summary Ring Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, IslamicGold.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                                    MaterialTheme.colorScheme.surface
                                )
                            )
                        )
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Today's Ibadah Score",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${checklist.fardCompletedCount}/5 Fard Salah",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${checklist.totalCompletedCount}/10 daily acts completed",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Box(contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(
                            progress = { progress },
                            modifier = Modifier.size(76.dp),
                            color = MaterialTheme.colorScheme.primary,
                            strokeWidth = 8.dp,
                            trackColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                        )
                        Text(
                            text = "${(progress * 100).toInt()}%",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // 1-Tap Quick Worship Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = checklist.fardCompletedCount == 5,
                    onClick = {
                        viewModel.updateWorshipChecklist {
                            copy(
                                fajr = true,
                                dhuhr = true,
                                asr = true,
                                maghrib = true,
                                isha = true
                            )
                        }
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = { Text("Mark All 5 Fard Done", style = MaterialTheme.typography.labelSmall) },
                    modifier = Modifier.testTag("worship_mark_all_fard_chip")
                )
                FilterChip(
                    selected = false,
                    onClick = {
                        viewModel.updateWorshipChecklist {
                            copy(
                                fajr = false,
                                dhuhr = false,
                                asr = false,
                                maghrib = false,
                                isha = false,
                                morningAdhkar = false,
                                duha = false,
                                eveningAdhkar = false,
                                surahMulk = false,
                                tahajjud = false
                            )
                        }
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = { Text("Reset Today", style = MaterialTheme.typography.labelSmall) },
                    modifier = Modifier.testTag("worship_reset_today_chip")
                )
            }

            // 1. Five Daily Obligatory Prayers
            Text(
                text = "1. Five Obligatory Prayers (Fard)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    WorshipToggleRow(
                        title = "Fajr (الفجر)",
                        subtitle = "2 Sunnah + 2 Fard before sunrise",
                        icon = Icons.Filled.WbTwilight,
                        checked = checklist.fajr,
                        testTag = "worship_fajr",
                        onToggle = { viewModel.updateWorshipChecklist { copy(fajr = !fajr) } }
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    WorshipToggleRow(
                        title = "Dhuhr (الظهر)",
                        subtitle = "4 Sunnah + 4 Fard + 2 Sunnah",
                        icon = Icons.Filled.WbSunny,
                        checked = checklist.dhuhr,
                        testTag = "worship_dhuhr",
                        onToggle = { viewModel.updateWorshipChecklist { copy(dhuhr = !dhuhr) } }
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    WorshipToggleRow(
                        title = "Asr (العصر)",
                        subtitle = "4 Fard afternoon prayer",
                        icon = Icons.Filled.WbSunny,
                        checked = checklist.asr,
                        testTag = "worship_asr",
                        onToggle = { viewModel.updateWorshipChecklist { copy(asr = !asr) } }
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    WorshipToggleRow(
                        title = "Maghrib (المغرب)",
                        subtitle = "3 Fard + 2 Sunnah at sunset",
                        icon = Icons.Filled.WbTwilight,
                        checked = checklist.maghrib,
                        testTag = "worship_maghrib",
                        onToggle = { viewModel.updateWorshipChecklist { copy(maghrib = !maghrib) } }
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    WorshipToggleRow(
                        title = "Isha (العشاء)",
                        subtitle = "4 Fard + 2 Sunnah + Witr",
                        icon = Icons.Filled.NightsStay,
                        checked = checklist.isha,
                        testTag = "worship_isha",
                        onToggle = { viewModel.updateWorshipChecklist { copy(isha = !isha) } }
                    )
                }
            }

            // 2. Daily Sunnahs & Adhkar
            Text(
                text = "2. Daily Sunnahs, Adhkar & Quran",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    WorshipToggleRow(
                        title = "Morning Adhkar (أذكار الصباح)",
                        subtitle = "Fortress of the believer after Fajr",
                        icon = Icons.Filled.WbSunny,
                        checked = checklist.morningAdhkar,
                        testTag = "worship_morning_adhkar",
                        onToggle = { viewModel.updateWorshipChecklist { copy(morningAdhkar = !morningAdhkar) } }
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    WorshipToggleRow(
                        title = "Salat al-Duha (صلاة الضحى)",
                        subtitle = "Voluntary morning charity prayer (2-8 rak'ahs)",
                        icon = Icons.Filled.WbSunny,
                        checked = checklist.duha,
                        testTag = "worship_duha",
                        onToggle = { viewModel.updateWorshipChecklist { copy(duha = !duha) } }
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    WorshipToggleRow(
                        title = "Evening Adhkar (أذكار المساء)",
                        subtitle = "Remembrance after Asr or Maghrib",
                        icon = Icons.Filled.WbTwilight,
                        checked = checklist.eveningAdhkar,
                        testTag = "worship_evening_adhkar",
                        onToggle = { viewModel.updateWorshipChecklist { copy(eveningAdhkar = !eveningAdhkar) } }
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    WorshipToggleRow(
                        title = "Surah Al-Mulk (سورة الملك)",
                        subtitle = "Tap to mark read (or read Surah 67 directly)",
                        icon = Icons.Filled.MenuBook,
                        checked = checklist.surahMulk,
                        testTag = "worship_surah_mulk",
                        onToggle = { viewModel.updateWorshipChecklist { copy(surahMulk = !surahMulk) } }
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                    WorshipToggleRow(
                        title = "Tahajjud / Qiyam al-Layl",
                        subtitle = "Pre-dawn night vigil prayer",
                        icon = Icons.Filled.Bedtime,
                        checked = checklist.tahajjud,
                        testTag = "worship_tahajjud",
                        onToggle = { viewModel.updateWorshipChecklist { copy(tahajjud = !tahajjud) } }
                    )
                }
            }

            // Quick open Surah Al-Mulk shortcut
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .clickable { viewModel.jumpToAyah(67, 1) }
                    .testTag("worship_open_mulk_button"),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Filled.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Open Surah Al-Mulk (Chapter 67) to Read →",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .clickable { viewModel.navigateTo(ScreenDestination.DUAS) }
                    .testTag("worship_open_duas_button"),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Filled.WbSunny, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Open Morning & Evening Duas →",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
private fun WorshipToggleRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    checked: Boolean,
    testTag: String,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggle)
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(
                    if (checked) MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                    else MaterialTheme.colorScheme.surfaceVariant
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(
            imageVector = if (checked) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
            contentDescription = if (checked) "Completed" else "Pending",
            tint = if (checked) Color(0xFF2E7D32) else MaterialTheme.colorScheme.outline,
            modifier = Modifier.size(26.dp)
        )
    }
}
