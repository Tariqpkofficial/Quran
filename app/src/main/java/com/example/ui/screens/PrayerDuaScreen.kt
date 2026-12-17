package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.calendar.HijriCalendarHelper
import com.example.data.model.DuaItem
import com.example.ui.components.EasyScreenTopBar
import com.example.ui.components.LocationPickerDialog
import com.example.ui.components.PrayerTimesCard
import com.example.ui.components.QiblaCompassView
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.IslamicGold
import com.example.ui.viewmodel.QuranViewModel
import com.example.ui.viewmodel.ScreenDestination
import java.util.Locale

@Composable
fun PrayerDuaScreen(
    viewModel: QuranViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val currentScreen by viewModel.currentScreen.collectAsState()
    var selectedTab by remember {
        mutableStateOf(if (currentScreen == ScreenDestination.DUAS) 1 else 0)
    }

    LaunchedEffect(currentScreen) {
        when (currentScreen) {
            ScreenDestination.DUAS -> selectedTab = 1
            ScreenDestination.PRAYER_TIMES -> selectedTab = 0
            else -> Unit
        }
    }

    val prayerTimes by viewModel.prayerTimes.collectAsState()
    val qiblaBearing by viewModel.qiblaBearing.collectAsState()
    val appPreferences by viewModel.appPreferences.collectAsState()
    val duas = viewModel.duas
    val selectedCategory by viewModel.selectedDuaCategory.collectAsState()
    val bookmarkedDuas by viewModel.bookmarkedDuas.collectAsState()

    var duaSearchQuery by remember { mutableStateOf("") }
    var showLocationDialog by remember { mutableStateOf(false) }
    var speakingDuaId by remember { mutableStateOf<String?>(null) }

    val hijriToday = remember { HijriCalendarHelper.getTodayHijriDate() }

    // TextToSpeech for Dua pronunciation helper
    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
        var engine: TextToSpeech? = null
        engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = engine?.setLanguage(Locale.forLanguageTag("ar"))
                if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                    engine?.setLanguage(Locale.US)
                }
                ttsReady = true
            }
        }
        engine
    }

    DisposableEffect(tts) {
        onDispose {
            try {
                tts.stop()
                tts.shutdown()
            } catch (_: Exception) {
            }
        }
    }

    val categories = listOf("All", "Favorites", "Rabbana", "Forgiveness", "Guidance", "Protection", "Family")

    val filteredDuas = remember(duas, selectedCategory, duaSearchQuery, bookmarkedDuas) {
        duas.filter { dua ->
            val matchesCategory = when (selectedCategory) {
                "All" -> true
                "Favorites" -> bookmarkedDuas.contains(dua.id)
                else -> dua.category.equals(selectedCategory, ignoreCase = true)
            }
            val matchesQuery = duaSearchQuery.isBlank() ||
                dua.title.contains(duaSearchQuery, ignoreCase = true) ||
                dua.englishTranslation.contains(duaSearchQuery, ignoreCase = true) ||
                dua.transliteration.contains(duaSearchQuery, ignoreCase = true) ||
                dua.surahReference.contains(duaSearchQuery, ignoreCase = true)
            matchesCategory && matchesQuery
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        EasyScreenTopBar(
            title = if (selectedTab == 0) "Prayers & Qibla" else "Quranic Duas",
            subtitle = appPreferences.selectedCityName,
            onOpenEasyControls = { viewModel.setQuickManageVisible(true) },
            easyControlsTestTag = "prayer_easy_controls_button"
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 840.dp)
                .align(Alignment.CenterHorizontally)
                .testTag("prayer_dua_screen")
        ) {
            // Tab Row: Prayers & Qibla vs Duas
            item {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.primary,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Prayers & Qibla", fontWeight = FontWeight.Bold) }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Quranic Duas (${duas.size})", fontWeight = FontWeight.Bold) }
                )
            }
        }

        if (selectedTab == 0) {
            // Hijri Date & Quick Location Controls
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = IslamicGold.copy(alpha = 0.14f)
                    ) {
                        Text(
                            text = hijriToday.formattedEnglish,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedButton(
                            onClick = { showLocationDialog = true },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("prayer_location_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = "Change Location",
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Location", style = MaterialTheme.typography.labelSmall)
                        }
                        IconButton(
                            onClick = {
                                viewModel.refreshPrayerAndQibla()
                                Toast.makeText(context, "Prayer times recalculated", Toast.LENGTH_SHORT).show()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = "Refresh Prayer Times",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // 1-Tap Prayer Controls
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterChip(
                        selected = appPreferences.adhanNotificationsEnabled,
                        onClick = {
                            viewModel.updateAppPreferences {
                                copy(adhanNotificationsEnabled = !adhanNotificationsEnabled)
                            }
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.NotificationsActive,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = {
                            Text(
                                if (appPreferences.adhanNotificationsEnabled) "Adhan Alerts: On" else "Adhan Alerts: Off",
                                style = MaterialTheme.typography.labelSmall
                            )
                        },
                        modifier = Modifier.testTag("prayer_adhan_toggle_chip")
                    )

                    FilterChip(
                        selected = false,
                        onClick = { viewModel.navigateTo(ScreenDestination.WORSHIP_TRACKER) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Checklist,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = {
                            Text("Log Today's Salah →", style = MaterialTheme.typography.labelSmall)
                        },
                        modifier = Modifier.testTag("prayer_log_salah_chip")
                    )

                    FilterChip(
                        selected = appPreferences.use24HourFormat,
                        onClick = {
                            viewModel.updateAppPreferences {
                                copy(use24HourFormat = !use24HourFormat)
                            }
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.AccessTime,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = {
                            Text(
                                if (appPreferences.use24HourFormat) "24h Clock" else "12h Clock",
                                style = MaterialTheme.typography.labelSmall
                            )
                        },
                        modifier = Modifier.testTag("prayer_clock_format_chip")
                    )
                }
            }

            // Prayer Times Schedule Card
            item {
                PrayerTimesCard(
                    prayerTimes = prayerTimes,
                    cityName = appPreferences.selectedCityName,
                    calculationMethod = appPreferences.calculationMethod,
                    onChangeLocation = { showLocationDialog = true }
                )
            }

            // Qibla Direction Section
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .testTag("qibla_section_card"),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CompassCalibration,
                                contentDescription = "Compass",
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Live Qibla Compass (Towards Kaaba)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "${appPreferences.selectedCityName} (${String.format(Locale.US, "%.2f", appPreferences.latitude)}°, ${String.format(Locale.US, "%.2f", appPreferences.longitude)}°)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        QiblaCompassView(qiblaBearing = qiblaBearing)

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Hold your device flat away from magnetic interference and rotate until the gold pointer aligns with the Kaaba.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            // Search field for Duas
            item {
                OutlinedTextField(
                    value = duaSearchQuery,
                    onValueChange = { duaSearchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                        .testTag("dua_search_input"),
                    placeholder = { Text("Search Duas by topic, verse, or text...") },
                    leadingIcon = {
                        Icon(Icons.Filled.Search, contentDescription = "Search Duas")
                    },
                    trailingIcon = {
                        if (duaSearchQuery.isNotEmpty()) {
                            IconButton(onClick = { duaSearchQuery = "" }) {
                                Icon(Icons.Filled.Close, contentDescription = "Clear Search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )
            }

            // Quranic Duas Sub-Category Selector
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categories) { cat ->
                        val labelText = if (cat == "Favorites") "Favorites (${bookmarkedDuas.size})" else cat
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { viewModel.setDuaCategory(cat) },
                            label = { Text(labelText) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }
            }

            if (selectedCategory != "All" || duaSearchQuery.isNotBlank()) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Showing ${filteredDuas.size} of ${duas.size} Duas",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        OutlinedButton(
                            onClick = {
                                duaSearchQuery = ""
                                viewModel.setDuaCategory("All")
                            },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("dua_show_all_button")
                        ) {
                            Text("Show All Duas", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }

            if (filteredDuas.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (selectedCategory == "Favorites") {
                                "No saved Duas yet. Tap the bookmark icon on any Dua card to save it here."
                            } else {
                                "No matching Duas found."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedButton(
                            onClick = {
                                duaSearchQuery = ""
                                viewModel.setDuaCategory("All")
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Show All Duas")
                        }
                    }
                }
            } else {
                // Duas List
                items(filteredDuas, key = { it.id }) { dua ->
                    val isBookmarked = bookmarkedDuas.contains(dua.id)
                    val isSpeaking = speakingDuaId == dua.id
                    DuaCardItem(
                        dua = dua,
                        isBookmarked = isBookmarked,
                        isSpeaking = isSpeaking,
                        onToggleBookmark = { viewModel.toggleDuaBookmark(dua.id) },
                        onSpeakToggle = {
                            if (isSpeaking) {
                                tts.stop()
                                speakingDuaId = null
                            } else if (ttsReady) {
                                speakingDuaId = dua.id
                                tts.speak(dua.arabicText, TextToSpeech.QUEUE_FLUSH, null, dua.id)
                            } else {
                                Toast.makeText(context, "Speech engine initializing...", Toast.LENGTH_SHORT).show()
                            }
                        }
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
        }
    }

    if (showLocationDialog) {
        LocationPickerDialog(
            cities = viewModel.presetCities,
            currentCityName = appPreferences.selectedCityName,
            currentLat = appPreferences.latitude,
            currentLng = appPreferences.longitude,
            onSelectCity = { city -> viewModel.selectCity(city) },
            onSetCustomCoordinates = { label, lat, lng -> viewModel.setCustomCoordinates(label, lat, lng) },
            onDismiss = { showLocationDialog = false }
        )
    }
}

@Composable
private fun DuaCardItem(
    dua: DuaItem,
    isBookmarked: Boolean,
    isSpeaking: Boolean,
    onToggleBookmark: () -> Unit,
    onSpeakToggle: () -> Unit
) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .testTag("dua_item_${dua.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {
            // Header: Category Badge & Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = dua.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Pronounce / Speak
                    IconButton(
                        onClick = onSpeakToggle
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                            contentDescription = if (isSpeaking) "Stop Audio" else "Pronounce Dua",
                            tint = if (isSpeaking) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(19.dp)
                        )
                    }

                    // Bookmark
                    IconButton(
                        onClick = onToggleBookmark
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Bookmark Dua",
                            tint = if (isBookmarked) IslamicGold else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(19.dp)
                        )
                    }

                    // Copy
                    IconButton(
                        onClick = {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            val clip = ClipData.newPlainText(
                                "Quranic Dua",
                                "${dua.title}\n\n${dua.arabicText}\n\n${dua.transliteration}\n\n\"${dua.englishTranslation}\"\n— ${dua.surahReference}"
                            )
                            clipboard.setPrimaryClip(clip)
                            Toast.makeText(context, "Dua copied to clipboard", Toast.LENGTH_SHORT).show()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ContentCopy,
                            contentDescription = "Copy Dua",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Share
                    IconButton(
                        onClick = {
                            val sendIntent = Intent().apply {
                                action = Intent.ACTION_SEND
                                putExtra(
                                    Intent.EXTRA_TEXT,
                                    "${dua.title}\n\n${dua.arabicText}\n\n\"${dua.englishTranslation}\"\n\n— ${dua.surahReference}"
                                )
                                type = "text/plain"
                            }
                            val shareIntent = Intent.createChooser(sendIntent, "Share Dua")
                            context.startActivity(shareIntent)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = "Share Dua",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Dua Title
            Text(
                text = dua.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Arabic text
            Text(
                text = dua.arabicText,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = AmiriFontFamily,
                    fontSize = 28.sp,
                    lineHeight = 44.sp
                ),
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Transliteration
            Text(
                text = dua.transliteration,
                style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
            )

            Spacer(modifier = Modifier.height(6.dp))

            // English Meaning
            Text(
                text = "\"${dua.englishTranslation}\"",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (dua.benefit.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Virtue: ${dua.benefit}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.9f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Reference
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = dua.surahReference,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
