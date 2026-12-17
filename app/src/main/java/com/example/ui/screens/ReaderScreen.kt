package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.StopCircle
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.ViewAgenda
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Ayah
import com.example.data.repository.HadithData
import com.example.data.repository.QuranAboutData
import com.example.data.repository.QuranData
import com.example.ui.components.AudioPlayerBar
import com.example.ui.components.AyahCard
import com.example.ui.components.AyahNoteDialog
import com.example.ui.components.AyahShareDialog
import com.example.ui.components.GoToAyahDialog
import com.example.ui.components.IslamicUnwanHeader
import com.example.ui.components.ReaderSettingsDialog
import com.example.ui.components.ReciterPickerDialog
import com.example.ui.components.TafsirDialog
import com.example.ui.components.TajweedHighlighter
import com.example.ui.components.TajweedRulesDialog
import com.example.ui.components.TranslationCountryPickerDialog
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.getArabicFontFamily
import com.example.ui.viewmodel.QuranViewModel
import com.example.ui.viewmodel.ScreenDestination

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ReaderScreen(
    viewModel: QuranViewModel,
    modifier: Modifier = Modifier
) {
    val surah by viewModel.selectedSurah.collectAsState()
    val ayahs by viewModel.ayahs.collectAsState()
    val isLoading by viewModel.isLoadingAyahs.collectAsState()
    val settings by viewModel.readerSettings.collectAsState()
    val bookmarks by viewModel.bookmarks.collectAsState()
    val isPlayingAudio by viewModel.isPlayingAudio.collectAsState()
    val currentPlayingAyahIndex by viewModel.currentPlayingAyahIndex.collectAsState()
    val isBuffering by viewModel.isAudioBuffering.collectAsState()
    val targetScrollAyah by viewModel.targetScrollAyahNumber.collectAsState()

    val playbackSpeed by viewModel.playbackSpeed.collectAsState()
    val repeatAyahMode by viewModel.repeatAyahMode.collectAsState()
    val sleepRemainingSeconds by viewModel.sleepRemainingSeconds.collectAsState()
    val sleepAtSurahEnd by viewModel.sleepAtSurahEnd.collectAsState()

    val selectedTafsir by viewModel.selectedTafsir.collectAsState()
    val isLoadingTafsir by viewModel.isLoadingTafsir.collectAsState()

    val focusMode by viewModel.zenMode.collectAsState()

    var showSettingsDialog by remember { mutableStateOf(false) }
    var showSurahDropdown by remember { mutableStateOf(false) }
    var showGoToAyahDialog by remember { mutableStateOf(false) }
    var showTajweedDialog by remember { mutableStateOf(false) }
    var showSurahInfoDialog by remember { mutableStateOf(false) }
    var showTranslationPicker by remember { mutableStateOf(false) }
    var showReciterPicker by remember { mutableStateOf(false) }

    var tafsirTargetAyah by remember { mutableStateOf<Ayah?>(null) }
    var noteTargetAyah by remember { mutableStateOf<Ayah?>(null) }
    var shareTargetAyah by remember { mutableStateOf<Ayah?>(null) }

    val view = LocalView.current
    DisposableEffect(settings.keepScreenOn, view) {
        view.keepScreenOn = settings.keepScreenOn
        onDispose {
            view.keepScreenOn = false
        }
    }

    val listState = rememberLazyListState()

    // Auto-scroll when jumping to an ayah
    LaunchedEffect(targetScrollAyah, ayahs.size) {
        val target = targetScrollAyah
        if (target != null && ayahs.isNotEmpty() && !settings.mushafViewMode) {
            val idx = ayahs.indexOfFirst { it.numberInSurah == target }
            if (idx >= 0) {
                val offset = if (surah.bismillahPre) 3 else 2
                listState.animateScrollToItem((idx + offset).coerceAtLeast(0))
                viewModel.clearTargetScrollAyah()
            }
        }
    }

    // Auto-scroll when playing next ayah
    LaunchedEffect(currentPlayingAyahIndex) {
        if (settings.autoScrollWithAudio && !settings.mushafViewMode) {
            currentPlayingAyahIndex?.let { index ->
                if (index < ayahs.size) {
                    val offset = if (surah.bismillahPre) 3 else 2
                    listState.animateScrollToItem((index + offset).coerceAtLeast(0))
                }
            }
        }
    }

    val bookmarkNotesMap = remember(bookmarks) {
        bookmarks.associate { "${it.surahNumber}_${it.ayahNumber}" to it.note }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("reader_screen")
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Reader Top Navigation Bar (hidden in Focus Zen Mode)
            AnimatedVisibility(visible = !focusMode) {
                Column {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.surface,
                        tonalElevation = 3.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 6.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = { if (surah.number > 1) viewModel.openSurah(surah.number - 1) },
                                enabled = surah.number > 1,
                                modifier = Modifier.testTag("prev_surah_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ChevronLeft,
                                    contentDescription = "Previous Surah",
                                    tint = if (surah.number > 1) MaterialTheme.colorScheme.primary else Color.Gray.copy(alpha = 0.4f)
                                )
                            }

                            Box(contentAlignment = Alignment.Center, modifier = Modifier.weight(1f)) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { showSurahDropdown = true }
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                        .testTag("surah_dropdown_trigger")
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = "${surah.number}. ${surah.nameEnglish}",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "▾",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Text(
                                        text = "${surah.nameArabic} • ${surah.revelationType} • ${surah.totalVerses} Ayahs",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                DropdownMenu(
                                    expanded = showSurahDropdown,
                                    onDismissRequest = { showSurahDropdown = false },
                                    modifier = Modifier
                                        .fillMaxWidth(0.85f)
                                        .heightIn(max = 420.dp)
                                ) {
                                    viewModel.surahs.forEach { s ->
                                        DropdownMenuItem(
                                            text = {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween,
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Text(
                                                        text = "${s.number}. ${s.nameEnglish}",
                                                        fontWeight = if (s.number == surah.number) FontWeight.Bold else FontWeight.Normal,
                                                        color = if (s.number == surah.number) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                                    )
                                                    Text(
                                                        text = s.nameArabic,
                                                        color = MaterialTheme.colorScheme.primary
                                                    )
                                                }
                                            },
                                            onClick = {
                                                showSurahDropdown = false
                                                viewModel.openSurah(s.number)
                                            }
                                        )
                                    }
                                }
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = { if (surah.number < 114) viewModel.openSurah(surah.number + 1) },
                                    enabled = surah.number < 114,
                                    modifier = Modifier.testTag("next_surah_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.ChevronRight,
                                        contentDescription = "Next Surah",
                                        tint = if (surah.number < 114) MaterialTheme.colorScheme.primary else Color.Gray.copy(alpha = 0.4f)
                                    )
                                }

                                IconButton(
                                    onClick = { showGoToAyahDialog = true },
                                    modifier = Modifier.testTag("goto_ayah_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Navigation,
                                        contentDescription = "Go to Ayah",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }

                                IconButton(
                                    onClick = { showSettingsDialog = true },
                                    modifier = Modifier.testTag("reader_settings_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.FormatSize,
                                        contentDescription = "Reader Settings",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }

                                IconButton(
                                    onClick = { viewModel.setQuickManageVisible(true) },
                                    modifier = Modifier.testTag("reader_quick_manage_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Tune,
                                        contentDescription = "Quick Manage Hub",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }

                    // Surah Reading / Audio Progress Bar
                    val headerItems = if (surah.bismillahPre) 3 else 2
                    val visibleAyahOffset = (listState.firstVisibleItemIndex - headerItems).coerceAtLeast(0)
                    val activePosition = ((currentPlayingAyahIndex ?: visibleAyahOffset) + 1)
                        .coerceIn(1, surah.totalVerses.coerceAtLeast(1))
                    val readProgress = activePosition.toFloat() / surah.totalVerses.coerceAtLeast(1).toFloat()
                    LinearProgressIndicator(
                        progress = { readProgress.coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.dp)
                            .testTag("reader_progress_bar"),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                    )

                    // Mode & Tools Quick Strip (Mushaf View vs Cards, Tajweed, Translation, Phonetic, Rules, Info, Zen)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.7f))
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 14.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilterChip(
                            selected = settings.mushafViewMode,
                            onClick = { viewModel.updateReaderSettings { copy(mushafViewMode = !mushafViewMode) } },
                            leadingIcon = {
                                Icon(
                                    imageVector = if (settings.mushafViewMode) Icons.Filled.AutoStories else Icons.Filled.ViewAgenda,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = {
                                Text(
                                    text = if (settings.mushafViewMode) "Mushaf Page" else "Card View",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier.testTag("toggle_mushaf_mode_chip")
                        )

                        FilterChip(
                            selected = settings.tajweedHighlighting,
                            onClick = { viewModel.updateReaderSettings { copy(tajweedHighlighting = !tajweedHighlighting) } },
                            label = { Text("Tajweed", style = MaterialTheme.typography.labelSmall) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = IslamicGold.copy(alpha = 0.25f),
                                selectedLabelColor = MaterialTheme.colorScheme.onSurface
                            ),
                            modifier = Modifier.testTag("toggle_tajweed_chip")
                        )

                        FilterChip(
                            selected = settings.showTranslation,
                            onClick = { viewModel.updateReaderSettings { copy(showTranslation = !showTranslation) } },
                            label = { Text("Trans", style = MaterialTheme.typography.labelSmall) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.testTag("toggle_translation_chip")
                        )

                        FilterChip(
                            selected = settings.showTransliteration,
                            onClick = { viewModel.updateReaderSettings { copy(showTransliteration = !showTransliteration) } },
                            label = { Text("Phonetic", style = MaterialTheme.typography.labelSmall) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.testTag("toggle_translit_chip")
                        )

                        FilterChip(
                            selected = showTajweedDialog,
                            onClick = { showTajweedDialog = true },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = "Tajweed Rules",
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text("Rules", style = MaterialTheme.typography.labelSmall) },
                            modifier = Modifier.testTag("tajweed_guide_button")
                        )

                        FilterChip(
                            selected = showSurahInfoDialog,
                            onClick = { showSurahInfoDialog = true },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.Info,
                                    contentDescription = "Surah & Quran Details",
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text("Info", style = MaterialTheme.typography.labelSmall) },
                            modifier = Modifier.testTag("surah_info_chip")
                        )

                        FilterChip(
                            selected = focusMode,
                            onClick = { viewModel.setZenMode(!focusMode) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.Fullscreen,
                                    contentDescription = "Zen Focus Mode",
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text("Zen", style = MaterialTheme.typography.labelSmall) },
                            modifier = Modifier.testTag("zen_focus_chip")
                        )
                    }
                }
            }

            // Reader Ayahs List
            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.primary,
                            strokeWidth = 3.dp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Loading ${surah.nameEnglish}...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    state = listState,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = if (currentPlayingAyahIndex != null || isPlayingAudio) 110.dp else 16.dp)
                ) {
                    // Illuminated Unwan Surah Header
                    item {
                        Box(modifier = Modifier.widthIn(max = 820.dp).fillMaxWidth()) {
                            IslamicUnwanHeader(
                                surahNameArabic = surah.nameArabic,
                                surahNameEnglish = surah.nameEnglish,
                                revelationType = surah.revelationType,
                                totalVerses = surah.totalVerses,
                                surahNumber = surah.number,
                                startJuz = surah.startJuz
                            )
                        }
                    }

                    // Surah Intro Card
                    item {
                        val activeEdition = HadithData.translationEditions.find { it.id == settings.translationEditionId }
                        val translationBadge = activeEdition?.let { "${it.language} • ${it.countryOrRegion}" }
                            ?: settings.translationName
                        Box(modifier = Modifier.widthIn(max = 820.dp).fillMaxWidth()) {
                            SurahIntroCard(
                                surah = surah,
                                reciterName = settings.reciterName,
                                translationLabel = translationBadge,
                                isPlaying = isPlayingAudio,
                                onToggleAudio = { viewModel.togglePlayPauseCurrentSurah() },
                                onChangeReciter = { showReciterPicker = true },
                                onChangeTranslation = { showTranslationPicker = true }
                            )
                        }
                    }

                    // Bismillah Header
                    if (surah.bismillahPre) {
                        item {
                            Box(modifier = Modifier.widthIn(max = 820.dp).fillMaxWidth()) {
                                BismillahHeader()
                            }
                        }
                    }

                    if (ayahs.isEmpty()) {
                        item {
                            Box(modifier = Modifier.widthIn(max = 820.dp).fillMaxWidth()) {
                                SurahDownloadNeededCard(
                                    surahName = surah.nameEnglish,
                                    totalVerses = surah.totalVerses,
                                    onRetry = { viewModel.reloadCurrentSurahAyahs() }
                                )
                            }
                        }
                    } else if (settings.mushafViewMode) {
                        // Continuous Illuminated Mushaf Flow Page
                        item {
                            Box(modifier = Modifier.widthIn(max = 820.dp).fillMaxWidth()) {
                                MushafPageFlowCard(
                                    ayahs = ayahs,
                                    currentPlayingAyahIndex = currentPlayingAyahIndex,
                                    settings = settings,
                                    onSelectAyahForTafsir = { ayah ->
                                        tafsirTargetAyah = ayah
                                        viewModel.loadTafsirForAyah(ayah.surahNumber, ayah.numberInSurah)
                                    },
                                    onPlayAyahIndex = { idx -> viewModel.playAyahAudio(idx) }
                                )
                            }
                        }
                    } else {
                        // Ayah-by-Ayah Study Cards
                        itemsIndexed(ayahs, key = { _, ayah -> "s${ayah.surahNumber}_a${ayah.numberInSurah}" }) { index, ayah ->
                            val isPlaying = currentPlayingAyahIndex == index && isPlayingAudio
                            val isBookmarked = bookmarks.any { it.surahNumber == ayah.surahNumber && it.ayahNumber == ayah.numberInSurah }
                            val savedNote = bookmarkNotesMap["${ayah.surahNumber}_${ayah.numberInSurah}"].orEmpty()

                            Box(modifier = Modifier.widthIn(max = 820.dp).fillMaxWidth()) {
                                AyahCard(
                                    ayah = ayah,
                                    isPlaying = isPlaying,
                                    isBookmarked = isBookmarked,
                                    savedNote = savedNote,
                                    settings = settings,
                                    onPlayAudio = {
                                        if (isPlaying) viewModel.pauseAudio() else viewModel.playAyahAudio(index)
                                    },
                                    onToggleBookmark = { viewModel.toggleBookmark(ayah) },
                                    onOpenTafsir = {
                                        tafsirTargetAyah = ayah
                                        viewModel.loadTafsirForAyah(ayah.surahNumber, ayah.numberInSurah)
                                    },
                                    onOpenNote = { noteTargetAyah = ayah },
                                    onOpenShare = { shareTargetAyah = ayah }
                                )
                            }
                        }
                    }

                    if (ayahs.isNotEmpty() && ayahs.size < surah.totalVerses) {
                        item {
                            Box(modifier = Modifier.widthIn(max = 820.dp).fillMaxWidth()) {
                                SurahPartialNoticeCard(
                                    loadedCount = ayahs.size,
                                    totalCount = surah.totalVerses,
                                    onLoadFull = { viewModel.reloadCurrentSurahAyahs() }
                                )
                            }
                        }
                    }

                    // Surah Footer Prev / Next Quick Navigation
                    item {
                        Box(modifier = Modifier.widthIn(max = 820.dp).fillMaxWidth()) {
                            SurahFooterNavigationCard(
                                surahNumber = surah.number,
                                onPrevSurah = { if (surah.number > 1) viewModel.openSurah(surah.number - 1) },
                                onNextSurah = { if (surah.number < 114) viewModel.openSurah(surah.number + 1) }
                            )
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(100.dp))
                    }
                }
            }
        }

        // Floating Zen Watch/Read HUD (A-, A+, Play/Pause, Exit Zen)
        if (focusMode) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(14.dp),
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                tonalElevation = 8.dp,
                shadowElevation = 6.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            viewModel.updateReaderSettings {
                                copy(arabicFontSize = (arabicFontSize - 2f).coerceAtLeast(18f))
                            }
                        },
                        modifier = Modifier.testTag("zen_font_dec")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Remove,
                            contentDescription = "Smaller Arabic font",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(
                        onClick = {
                            viewModel.updateReaderSettings {
                                copy(arabicFontSize = (arabicFontSize + 2f).coerceAtMost(42f))
                            }
                        },
                        modifier = Modifier.testTag("zen_font_inc")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = "Larger Arabic font",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(
                        onClick = { viewModel.togglePlayPauseCurrentSurah() },
                        modifier = Modifier.testTag("zen_play_pause")
                    ) {
                        Icon(
                            imageVector = if (isPlayingAudio) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = if (isPlayingAudio) "Pause Recitation" else "Play Recitation",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    Row(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(18.dp))
                            .background(MaterialTheme.colorScheme.primary)
                            .clickable { viewModel.setZenMode(false) }
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                            .testTag("exit_zen_mode_button"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.FullscreenExit,
                            contentDescription = "Exit Zen Mode",
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Exit Zen",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        }

        // Sticky Audio Player Bar at bottom
        if (!focusMode) {
            AudioPlayerBar(
                surah = surah,
                reciterName = settings.reciterName,
                currentAyahIndex = currentPlayingAyahIndex,
                isPlaying = isPlayingAudio,
                isBuffering = isBuffering,
                playbackSpeed = playbackSpeed,
                repeatAyahMode = repeatAyahMode,
                sleepRemainingSeconds = sleepRemainingSeconds,
                sleepAtSurahEnd = sleepAtSurahEnd,
                onTogglePlayPause = { viewModel.togglePlayPauseCurrentSurah() },
                onPrevious = { viewModel.playPreviousAyah() },
                onNext = { viewModel.playNextAyah() },
                onCycleSpeed = {
                    val speeds = listOf(0.75f, 1.0f, 1.25f, 1.5f)
                    val nextIdx = (speeds.indexOfFirst { kotlin.math.abs(it - playbackSpeed) < 0.05f } + 1) % speeds.size
                    viewModel.setPlaybackSpeed(speeds[nextIdx])
                },
                onToggleRepeat = { viewModel.toggleRepeatAyahMode() },
                onSelectSleepTimer = { mins -> viewModel.setSleepTimer(mins) },
                onSelectSleepAtSurahEnd = { viewModel.setSleepAtEndOfSurah(true) },
                onClose = { viewModel.stopAudio() },
                onChangeReciter = { showReciterPicker = true },
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }

        // Settings Dialog
        if (showSettingsDialog) {
            ReaderSettingsDialog(
                settings = settings,
                onUpdateSettings = { viewModel.updateReaderSettings(it) },
                onDismiss = { showSettingsDialog = false }
            )
        }

        // Go to Ayah Dialog
        if (showGoToAyahDialog) {
            GoToAyahDialog(
                surahs = viewModel.surahs,
                initialSurahNumber = surah.number,
                onJump = { surahNum, ayahNum ->
                    showGoToAyahDialog = false
                    viewModel.jumpToAyah(surahNum, ayahNum)
                },
                onDismiss = { showGoToAyahDialog = false }
            )
        }

        // Tajweed Rules Dialog
        if (showTajweedDialog) {
            TajweedRulesDialog(
                rules = viewModel.tajweedRules,
                onDismiss = { showTajweedDialog = false }
            )
        }

        // Tafsir Commentary Dialog
        tafsirTargetAyah?.let { target ->
            TafsirDialog(
                ayah = target,
                surahName = surah.nameEnglish,
                tafsir = selectedTafsir,
                isLoading = isLoadingTafsir,
                onDismiss = {
                    tafsirTargetAyah = null
                    viewModel.dismissTafsir()
                }
            )
        }

        // Personal Reflection Note Dialog
        noteTargetAyah?.let { target ->
            val currentNote = bookmarkNotesMap["${target.surahNumber}_${target.numberInSurah}"].orEmpty()
            AyahNoteDialog(
                surahNumber = target.surahNumber,
                ayahNumber = target.numberInSurah,
                surahName = surah.nameEnglish,
                initialNote = currentNote,
                onSave = { note -> viewModel.saveAyahNote(target, note) },
                onDismiss = { noteTargetAyah = null }
            )
        }

        // Visual Verse Share Dialog
        shareTargetAyah?.let { target ->
            AyahShareDialog(
                ayah = target,
                surahName = surah.nameEnglish,
                onDismiss = { shareTargetAyah = null }
            )
        }

        // Current Surah & About Quran Info Dialog
        if (showSurahInfoDialog) {
            val startGlobal = QuranData.globalAyahNumber(surah.number, 1)
            val endGlobal = QuranData.globalAyahNumber(surah.number, surah.totalVerses)
            val juzRange = QuranAboutData.surahJuzRangeLabel(surah.number)
            val bismillahNote = QuranAboutData.surahBismillahNote(surah.number)
            val sajdahs = QuranAboutData.sajdahVerses.filter { it.surahNumber == surah.number }
            val muqattaat = QuranAboutData.muqattaatGroups.find { surah.number in it.surahNumbers }

            AlertDialog(
                onDismissRequest = { showSurahInfoDialog = false },
                title = {
                    Column {
                        Text(
                            text = "${surah.number}. ${surah.nameEnglish} (${surah.nameArabic})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "\"${surah.englishTranslation}\"",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("• Revelation: ${surah.revelationType}", style = MaterialTheme.typography.bodySmall)
                        Text("• Total Ayahs: ${surah.totalVerses}", style = MaterialTheme.typography.bodySmall)
                        Text("• Juz Span: $juzRange", style = MaterialTheme.typography.bodySmall)
                        Text("• Global Ayahs: #$startGlobal – #$endGlobal (of 6,236)", style = MaterialTheme.typography.bodySmall)
                        Text("• Bismillah: $bismillahNote", style = MaterialTheme.typography.bodySmall)
                        if (muqattaat != null) {
                            Text(
                                "• Opening Letters (Muqatta'at): ${muqattaat.arabicLetters} (${muqattaat.transliteration})",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        if (sajdahs.isNotEmpty()) {
                            val refs = sajdahs.joinToString { "${it.surahNumber}:${it.ayahNumber}" }
                            Text("• Prostration (Sajdah) Verse(s): $refs", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            showSurahInfoDialog = false
                            viewModel.navigateTo(ScreenDestination.ABOUT_QURAN)
                        }
                    ) {
                        Text("Full About Quran")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showSurahInfoDialog = false }) {
                        Text("Close")
                    }
                }
            )
        }

        if (showTranslationPicker) {
            TranslationCountryPickerDialog(
                editions = HadithData.translationEditions,
                selectedEditionId = settings.translationEditionId,
                onSelectEdition = { edition -> viewModel.setTranslationEdition(edition) },
                onDismiss = { showTranslationPicker = false }
            )
        }

        if (showReciterPicker) {
            ReciterPickerDialog(
                reciters = HadithData.reciters,
                selectedReciterId = settings.reciterId,
                onSelectReciter = { reciter -> viewModel.setReciter(reciter) },
                onDismiss = { showReciterPicker = false }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MushafPageFlowCard(
    ayahs: List<Ayah>,
    currentPlayingAyahIndex: Int?,
    settings: com.example.data.model.ReaderSettings,
    onSelectAyahForTafsir: (Ayah) -> Unit,
    onPlayAyahIndex: (Int) -> Unit
) {
    val lineMultiplier = when (settings.lineSpacingStyle) {
        "Compact" -> 1.75f
        "Relaxed" -> 2.45f
        else -> 2.1f
    }
    val bgColor = when (settings.readingBackgroundTheme) {
        "Parchment / Cream" -> Color(0xFFFFFBF0)
        "Soft Mint" -> Color(0xFFF2FAF4)
        "Pure Black OLED" -> Color(0xFF0D0D0D)
        "Night Dark" -> Color(0xFF1E2124)
        else -> MaterialTheme.colorScheme.surface
    }
    val isDarkCard = settings.readingBackgroundTheme == "Pure Black OLED" ||
        settings.readingBackgroundTheme == "Night Dark"
    val inkColor = if (isDarkCard) Color(0xFFF5F5F5) else MaterialTheme.colorScheme.onSurface

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 8.dp)
            .border(1.5.dp, IslamicGold.copy(alpha = 0.55f), RoundedCornerShape(22.dp))
            .testTag("mushaf_flow_card"),
        shape = RoundedCornerShape(22.dp),
        color = bgColor,
        tonalElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            val continuousText = remember(
                ayahs,
                settings.tajweedHighlighting,
                settings.useArabicNumerals,
                settings.arabicFontSize,
                currentPlayingAyahIndex,
                inkColor,
                isDarkCard
            ) {
                buildAnnotatedString {
                    ayahs.forEachIndexed { idx, ayah ->
                        val isActive = currentPlayingAyahIndex == idx
                        val span = TajweedHighlighter.highlight(
                            arabicText = ayah.textArabic,
                            enabled = settings.tajweedHighlighting,
                            baseColor = if (isActive) IslamicGold else inkColor,
                            isDarkSurface = isDarkCard
                        )
                        append(span)
                        withStyle(
                            SpanStyle(
                                color = IslamicGold,
                                fontWeight = FontWeight.Bold,
                                fontSize = (settings.arabicFontSize * 0.78f).sp
                            )
                        ) {
                            append(" ﴿${TajweedHighlighter.toArabicNumerals(ayah.numberInSurah, settings.useArabicNumerals)}﴾ ")
                        }
                    }
                }
            }

            Text(
                text = continuousText,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = getArabicFontFamily(settings.arabicFontStyle),
                    fontSize = settings.arabicFontSize.sp,
                    lineHeight = (settings.arabicFontSize * lineMultiplier).sp
                ),
                textAlign = TextAlign.Right,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Tap a verse number below to listen or view Tafsir:",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ayahs.forEachIndexed { idx, ayah ->
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (currentPlayingAyahIndex == idx) IslamicGold.copy(alpha = 0.25f)
                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clickable { onSelectAyahForTafsir(ayah) }
                                    .padding(horizontal = 10.dp, vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${ayah.numberInSurah}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clickable { onPlayAyahIndex(idx) }
                                    .padding(horizontal = 8.dp, vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "▶",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = IslamicGold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BismillahHeader() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            IslamicGold.copy(alpha = 0.4f)
        ),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontFamily = AmiriFontFamily,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "In the name of Allah, the Entirely Merciful, the Especially Merciful",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun SurahIntroCard(
    surah: com.example.data.model.Surah,
    reciterName: String,
    translationLabel: String,
    isPlaying: Boolean,
    onToggleAudio: () -> Unit,
    onChangeReciter: () -> Unit,
    onChangeTranslation: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Meaning: \"${surah.englishTranslation}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Reciter: $reciterName",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Row(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isPlaying) IslamicGold else MaterialTheme.colorScheme.primary)
                        .clickable(onClick = onToggleAudio)
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                        .testTag("play_full_surah_button"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Filled.StopCircle else Icons.Filled.PlayCircle,
                        contentDescription = if (isPlaying) "Stop recitation" else "Listen to full Surah",
                        tint = if (isPlaying) Color.Black else MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isPlaying) "Playing" else "Listen",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isPlaying) Color.Black else MaterialTheme.colorScheme.onPrimary
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onChangeReciter)
                        .testTag("reader_change_reciter_button"),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.RecordVoiceOver,
                            contentDescription = "Change Qari voice",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "Change Qari",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onChangeTranslation)
                        .testTag("reader_change_translation_button"),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Public,
                            contentDescription = "Change country translation",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = translationLabel,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SurahDownloadNeededCard(
    surahName: String,
    totalVerses: Int,
    onRetry: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .testTag("surah_download_needed_card"),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(1.dp, IslamicGold.copy(alpha = 0.45f)),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Surah $surahName ($totalVerses Ayahs) Not Cached Offline",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Connect to the internet once to download and cache the complete Uthmani Arabic text, translation, and transliteration permanently.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(14.dp))
            Surface(
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(onClick = onRetry)
                    .testTag("retry_surah_download_button"),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "Download Surah Now",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp)
                )
            }
        }
    }
}

@Composable
private fun SurahPartialNoticeCard(
    loadedCount: Int,
    totalCount: Int,
    onLoadFull: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .clickable(onClick = onLoadFull),
        shape = RoundedCornerShape(16.dp),
        color = IslamicGold.copy(alpha = 0.14f),
        border = androidx.compose.foundation.BorderStroke(1.dp, IslamicGold.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Offline preview ($loadedCount / $totalCount Ayahs). Tap to download complete Surah.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Retry",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun SurahFooterNavigationCard(
    surahNumber: Int,
    onPrevSurah: () -> Unit,
    onNextSurah: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .testTag("surah_footer_nav_card"),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        OutlinedButton(
            onClick = onPrevSurah,
            enabled = surahNumber > 1,
            modifier = Modifier
                .weight(1f)
                .testTag("footer_prev_surah_button"),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.ChevronLeft,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text("Prev Surah")
        }

        Button(
            onClick = onNextSurah,
            enabled = surahNumber < 114,
            modifier = Modifier
                .weight(1f)
                .testTag("footer_next_surah_button"),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Next Surah")
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
