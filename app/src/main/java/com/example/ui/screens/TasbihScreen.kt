package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Vibration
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DhikrItem
import com.example.ui.components.CustomDhikrDialog
import com.example.ui.components.EasyScreenTopBar
import com.example.ui.components.TasbihCounterView
import com.example.ui.viewmodel.QuranViewModel

@Composable
fun TasbihScreen(
    viewModel: QuranViewModel,
    modifier: Modifier = Modifier
) {
    val selectedDhikr by viewModel.selectedDhikr.collectAsState()
    val count by viewModel.tasbihCount.collectAsState()
    val target by viewModel.tasbihTarget.collectAsState()
    val totalCount by viewModel.totalTasbihCount.collectAsState()
    val customDhikrs by viewModel.customDhikrs.collectAsState()
    val preferences by viewModel.appPreferences.collectAsState()

    val allDhikrs = viewModel.dhikrs + customDhikrs
    val beadThemes = listOf("Emerald Gold", "Royal Sapphire", "Amber Pearl", "Obsidian")

    var showCustomDhikrDialog by remember { mutableStateOf(false) }

    val sunnahPresets = remember(allDhikrs) {
        listOf(
            Triple("SubhanAllah (33)", "SubhanAllah", 33),
            Triple("Alhamdulillah (33)", "Alhamdulillah", 33),
            Triple("Allahu Akbar (34)", "Allahu Akbar", 34),
            Triple("Astaghfirullah (100)", "Astaghfirullah", 100)
        )
    }

    Column(modifier = modifier.fillMaxSize()) {
        EasyScreenTopBar(
            title = "Digital Tasbih",
            subtitle = "Dhikr counter & Sunnah presets",
            onOpenEasyControls = { viewModel.setQuickManageVisible(true) },
            easyControlsTestTag = "tasbih_easy_controls_button"
        )

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 840.dp)
                    .align(Alignment.TopCenter)
                    .testTag("tasbih_screen"),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1-Tap Sunnah Tasbih Presets & Haptic Toggle
                item {
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "1-Tap Sunnah Presets",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Total: $totalCount",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        sunnahPresets.forEach { (label, keyword, presetTarget) ->
                            val isActive = selectedDhikr.transliteration.contains(keyword, ignoreCase = true) && target == presetTarget
                            FilterChip(
                                selected = isActive,
                                onClick = {
                                    val match = allDhikrs.find { it.transliteration.contains(keyword, ignoreCase = true) }
                                        ?: allDhikrs.first()
                                    viewModel.selectDhikr(match)
                                    viewModel.setTasbihTarget(presetTarget)
                                },
                                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("tasbih_preset_${keyword.lowercase().replace(" ", "_")}")
                            )
                        }
                        FilterChip(
                            selected = preferences.hapticFeedback,
                            onClick = { viewModel.updateAppPreferences { copy(hapticFeedback = !hapticFeedback) } },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.Vibration,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = {
                                Text(
                                    if (preferences.hapticFeedback) "Haptic: On" else "Haptic: Off",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            modifier = Modifier.testTag("tasbih_haptic_toggle_chip")
                        )
                    }
                }

                // Bead Theme Selector
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        beadThemes.forEach { theme ->
                            FilterChip(
                                selected = preferences.tasbihTheme == theme,
                                onClick = { viewModel.updateAppPreferences { copy(tasbihTheme = theme) } },
                                label = { Text(theme, style = MaterialTheme.typography.labelSmall) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                }

                // Horizontal Dhikr Selector Chips
                item {
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(allDhikrs) { dhikrItem ->
                            val isSelected = dhikrItem.id == selectedDhikr.id
                            FilterChip(
                                selected = isSelected,
                                onClick = { viewModel.selectDhikr(dhikrItem) },
                                label = { Text(dhikrItem.transliteration) },
                                leadingIcon = if (isSelected) {
                                    {
                                        Icon(
                                            imageVector = Icons.Filled.Check,
                                            contentDescription = "Selected",
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                } else null,
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                    selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Main Counter Bead
                item {
                    TasbihCounterView(
                        dhikr = selectedDhikr,
                        count = count,
                        target = target,
                        totalCount = totalCount,
                        beadTheme = preferences.tasbihTheme,
                        hapticEnabled = preferences.hapticFeedback,
                        onIncrement = { viewModel.incrementTasbih() },
                        onReset = { viewModel.resetTasbih() },
                        onSetTarget = { viewModel.setTasbihTarget(it) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { viewModel.incrementTasbih() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp)
                            .height(56.dp)
                            .testTag("tasbih_easy_tap_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = null,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "+1 Easy Tap Counter ($count / $target)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

            // Pre-set Dhikrs & Custom Dhikr Section
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Daily Adhkar & Custom",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        OutlinedButton(
                            onClick = { showCustomDhikrDialog = true },
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add Custom", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))

                    allDhikrs.forEach { dhikr ->
                        val isCustom = dhikr.id.startsWith("custom_")
                        DhikrGuideItem(
                            dhikr = dhikr,
                            isSelected = dhikr.id == selectedDhikr.id,
                            isCustom = isCustom,
                            onClick = { viewModel.selectDhikr(dhikr) },
                            onDelete = { viewModel.deleteCustomDhikr(dhikr.id) }
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
            }

            if (showCustomDhikrDialog) {
                CustomDhikrDialog(
                    onAddDhikr = { arabic, translit, meaning, tgt ->
                        viewModel.addCustomDhikr(arabic, translit, meaning, tgt)
                    },
                    onDismiss = { showCustomDhikrDialog = false }
                )
            }
        }
    }
}

@Composable
private fun DhikrGuideItem(
    dhikr: DhikrItem,
    isSelected: Boolean,
    isCustom: Boolean,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable(onClick = onClick)
            .testTag("dhikr_guide_${dhikr.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
            else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = dhikr.transliteration,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = dhikr.englishMeaning,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (dhikr.virtue.isNotEmpty()) {
                    Text(
                        text = "★ ${dhikr.virtue}",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = dhikr.arabicText,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.End
            )

            if (isCustom) {
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Filled.DeleteOutline,
                        contentDescription = "Delete Custom Dhikr",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
