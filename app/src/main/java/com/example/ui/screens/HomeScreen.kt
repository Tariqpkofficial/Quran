package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.BookmarkItem
import com.example.data.model.JuzInfo
import com.example.data.model.QuranSearchResult
import com.example.data.model.Surah
import com.example.data.model.UserReadingProgress
import com.example.data.repository.HadithData
import com.example.ui.components.AyahNoteDialog
import com.example.ui.components.MakkiMadaniBadge
import com.example.ui.components.ReciterPickerDialog
import com.example.ui.components.RubElHizbBadge
import com.example.ui.components.TranslationCountryPickerDialog
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.IslamicGoldLight
import com.example.ui.viewmodel.QuranViewModel
import com.example.ui.viewmodel.ScreenDestination

@Composable
fun HomeScreen(
    viewModel: QuranViewModel,
    modifier: Modifier = Modifier
) {
    val surahs = viewModel.surahs
    val juzList = viewModel.juzList
    val bookmarks by viewModel.bookmarks.collectAsState()
    val progress by viewModel.readingProgress.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val searchScope by viewModel.searchScope.collectAsState()
    val surahFilter by viewModel.surahFilter.collectAsState()
    val verseSearchResults by viewModel.verseSearchResults.collectAsState()
    val isSearchingVerses by viewModel.isSearchingVerses.collectAsState()
    val worshipChecklist by viewModel.worshipChecklist.collectAsState()
    val readerSettings by viewModel.readerSettings.collectAsState()
    val currentTab by viewModel.homeTab.collectAsState()

    var editingBookmarkNote by remember { mutableStateOf<BookmarkItem?>(null) }
    var showClearBookmarksConfirm by remember { mutableStateOf(false) }
    var showCountryPicker by remember { mutableStateOf(false) }
    var showReciterPicker by remember { mutableStateOf(false) }

    val filteredSurahs = remember(surahs, searchQuery, surahFilter) {
        surahs.filter { surah ->
            val matchesFilter = when (surahFilter) {
                "Meccan" -> surah.revelationType.equals("Meccan", ignoreCase = true)
                "Medinan" -> surah.revelationType.equals("Medinan", ignoreCase = true)
                "Juz Amma" -> surah.number >= 78
                else -> true
            }
            val matchesQuery = if (searchQuery.isBlank()) {
                true
            } else {
                surah.nameEnglish.contains(searchQuery, ignoreCase = true) ||
                    surah.englishTranslation.contains(searchQuery, ignoreCase = true) ||
                    surah.nameArabic.contains(searchQuery) ||
                    surah.number.toString() == searchQuery.trim()
            }
            matchesFilter && matchesQuery
        }
    }

    val popularSurahs = remember(surahs) {
        val popularIds = listOf(1, 18, 36, 55, 56, 67, 112)
        popularIds.mapNotNull { id -> surahs.find { it.number == id } }
    }

    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        val isWide = maxWidth >= 600.dp

        LazyColumn(
            modifier = Modifier
                .widthIn(max = 1040.dp)
                .fillMaxSize()
                .testTag("home_screen_list")
        ) {
            // Hero Header & Resume Banner
            item {
                HeroHeaderSection(
                    progress = progress,
                    fardCompleted = worshipChecklist.fardCompletedCount,
                    onResumeReading = {
                        viewModel.openSurah(progress.surahNumber, progress.ayahNumber)
                        viewModel.navigateTo(ScreenDestination.READER)
                    },
                    onListenNow = {
                        viewModel.startSurahPlayback(progress.surahNumber, progress.ayahNumber)
                    },
                    onOpenWorship = {
                        viewModel.navigateTo(ScreenDestination.WORSHIP_TRACKER)
                    },
                    onOpenQuickManage = {
                        viewModel.setQuickManageVisible(true)
                    }
                )
            }

            // Verse of the Day Inspiration Card
            item {
                AyahOfTheDayCard(
                    onReadContext = {
                        viewModel.jumpToAyah(94, 5)
                    }
                )
            }

            // 1-Tap Popular Daily Surahs Strip
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp, bottom = 2.dp)
                ) {
                    Text(
                        text = "Popular Daily Surahs",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_popular_surahs_row"),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(popularSurahs, key = { "pop_${it.number}" }) { pop ->
                            Surface(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable {
                                        viewModel.openSurah(pop.number, 1)
                                        viewModel.navigateTo(ScreenDestination.READER)
                                    }
                                    .testTag("popular_surah_${pop.number}"),
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    IslamicGold.copy(alpha = 0.35f)
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "${pop.number}. ${pop.nameEnglish}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = pop.nameArabic,
                                        style = MaterialTheme.typography.labelMedium.copy(fontFamily = AmiriFontFamily),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 1-Tap Country Translation, Qari/Hafiz Voice & Easy Control Center Strip
            item {
                val activeEdition = HadithData.translationEditions.find { it.id == readerSettings.translationEditionId }
                val activeReciter = HadithData.reciters.find { it.id == readerSettings.reciterId }
                val reciterShort = (activeReciter?.name ?: readerSettings.reciterName).substringBefore(" (")
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { showCountryPicker = true }
                            .testTag("home_country_language_chip"),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Public,
                                contentDescription = "Change country translation",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = activeEdition?.language ?: "English",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { showReciterPicker = true }
                            .testTag("home_qari_voice_chip"),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.RecordVoiceOver,
                                contentDescription = "Change Qari or Hafiz voice",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = reciterShort,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { viewModel.setQuickManageVisible(true) }
                            .testTag("home_easy_controls_chip"),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Tune,
                                contentDescription = "Open Easy Control Center",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Easy Controls",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
            }

        // Search Bar + Scope Toggle (Surahs vs Quran Verses)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.setSearchQuery(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_surah_input"),
                    placeholder = {
                        Text(
                            if (searchScope == "Verses") "Search all 6,236 Quran verses by keyword..."
                            else "Search Surah name, meaning, or number..."
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { viewModel.setSearchQuery("") }) {
                                Icon(
                                    imageVector = Icons.Filled.Clear,
                                    contentDescription = "Clear search"
                                )
                            }
                        }
                    },
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    )
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Search in:",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    listOf("Surahs", "Verses").forEach { scope ->
                        FilterChip(
                            selected = searchScope == scope,
                            onClick = { viewModel.setSearchScope(scope) },
                            label = {
                                Text(
                                    text = if (scope == "Verses") "All Verses (Ayahs)" else "Surah Index",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier.testTag("search_scope_$scope")
                        )
                    }
                }
            }
        }

        // Global Verse Search Results when "Verses" scope is active
        if (searchScope == "Verses" && searchQuery.trim().length >= 2) {
            if (isSearchingVerses) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(28.dp))
                    }
                }
            } else if (verseSearchResults.isEmpty()) {
                item {
                    Text(
                        text = "No verses matched \"$searchQuery\". Try keywords like mercy, patience, light, or guidance.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                    )
                }
            } else {
                items(verseSearchResults, key = { "${it.surahNumber}:${it.ayahNumber}" }) { hit ->
                    VerseSearchResultCard(
                        result = hit,
                        onClick = { viewModel.jumpToAyah(hit.surahNumber, hit.ayahNumber) }
                    )
                }
            }
        } else {
            // Quick Feature Badges Row (Scrollable Islamic Companion Hub)
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        QuickToolChip(
                            title = "🕌 Worship (${worshipChecklist.fardCompletedCount}/5)",
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                            contentColor = MaterialTheme.colorScheme.primary,
                            onClick = { viewModel.navigateTo(ScreenDestination.WORSHIP_TRACKER) }
                        )
                    }
                    item {
                        QuickToolChip(
                            title = "📖 Hadith",
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                            contentColor = MaterialTheme.colorScheme.primary,
                            onClick = { viewModel.navigateTo(ScreenDestination.HADITH) }
                        )
                    }
                    item {
                        QuickToolChip(
                            title = "🤲 Duas",
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            onClick = { viewModel.navigateTo(ScreenDestination.DUAS) }
                        )
                    }
                    item {
                        QuickToolChip(
                            title = "✨ 99 Names",
                            containerColor = Color(0xFFD4AF37).copy(alpha = 0.15f),
                            contentColor = Color(0xFF8C6D00),
                            onClick = { viewModel.navigateTo(ScreenDestination.ASMA_UL_HUSNA) }
                        )
                    }
                    item {
                        QuickToolChip(
                            title = "🪙 Zakat",
                            containerColor = Color(0xFF2E7D32).copy(alpha = 0.12f),
                            contentColor = Color(0xFF2E7D32),
                            onClick = { viewModel.navigateTo(ScreenDestination.ZAKAT_CALCULATOR) }
                        )
                    }
                    item {
                        QuickToolChip(
                            title = "📅 Calendar",
                            containerColor = Color(0xFF1976D2).copy(alpha = 0.12f),
                            contentColor = Color(0xFF1976D2),
                            onClick = { viewModel.navigateTo(ScreenDestination.ISLAMIC_CALENDAR) }
                        )
                    }
                    item {
                        QuickToolChip(
                            title = "🎯 Khatam",
                            containerColor = Color(0xFF7B1FA2).copy(alpha = 0.12f),
                            contentColor = Color(0xFF7B1FA2),
                            onClick = { viewModel.navigateTo(ScreenDestination.KHATAM_PLANNER) }
                        )
                    }
                    item {
                        QuickToolChip(
                            title = "💚 Sadaqah",
                            containerColor = Color(0xFF2E7D32).copy(alpha = 0.15f),
                            contentColor = Color(0xFF2E7D32),
                            onClick = { viewModel.navigateTo(ScreenDestination.DONATION) }
                        )
                    }
                    item {
                        QuickToolChip(
                            title = "ℹ️ About Quran",
                            containerColor = Color(0xFF00695C).copy(alpha = 0.14f),
                            contentColor = Color(0xFF00695C),
                            onClick = { viewModel.navigateTo(ScreenDestination.ABOUT_QURAN) }
                        )
                    }
                    item {
                        QuickToolChip(
                            title = "⚙️ Settings",
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            onClick = { viewModel.navigateTo(ScreenDestination.SETTINGS) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
            }

            // Tab Row (Surahs, Juz, Bookmarks)
            item {
                TabRow(
                    selectedTabIndex = currentTab,
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.primary,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[currentTab]),
                            color = MaterialTheme.colorScheme.primary
                        )
                    },
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    Tab(
                        selected = currentTab == 0,
                        onClick = { viewModel.setHomeTab(0) },
                        text = { Text("Surahs (${filteredSurahs.size})", fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = currentTab == 1,
                        onClick = { viewModel.setHomeTab(1) },
                        text = { Text("Juz (30)", fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = currentTab == 2,
                        onClick = { viewModel.setHomeTab(2) },
                        text = { Text("Saved (${bookmarks.size})", fontWeight = FontWeight.Bold) }
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
            }

            // Content based on tab
            when (currentTab) {
                0 -> {
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState())
                                .padding(horizontal = 16.dp, vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("All", "Meccan", "Medinan", "Juz Amma").forEach { filter ->
                                FilterChip(
                                    selected = surahFilter == filter,
                                    onClick = { viewModel.setSurahFilter(filter) },
                                    label = { Text(filter, style = MaterialTheme.typography.labelSmall) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                )
                            }
                        }
                    }

                    if (isWide) {
                        val surahRows = filteredSurahs.chunked(2)
                        items(surahRows, key = { row -> "row_${row.first().number}" }) { row ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 5.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                row.forEach { surah ->
                                    SurahListItem(
                                        surah = surah,
                                        modifier = Modifier.weight(1f),
                                        onClick = {
                                            viewModel.openSurah(surah.number, 1)
                                            viewModel.navigateTo(ScreenDestination.READER)
                                        }
                                    )
                                }
                                if (row.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    } else {
                        items(filteredSurahs, key = { it.number }) { surah ->
                            SurahListItem(
                                surah = surah,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp),
                                onClick = {
                                    viewModel.openSurah(surah.number, 1)
                                    viewModel.navigateTo(ScreenDestination.READER)
                                }
                            )
                        }
                    }
                }
                1 -> {
                    if (isWide) {
                        val juzRows = juzList.chunked(2)
                        items(juzRows, key = { row -> "juz_row_${row.first().number}" }) { row ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 5.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                row.forEach { juz ->
                                    JuzListItem(
                                        juz = juz,
                                        modifier = Modifier.weight(1f),
                                        onClick = { viewModel.openJuz(juz) }
                                    )
                                }
                                if (row.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    } else {
                        items(juzList, key = { it.number }) { juz ->
                            JuzListItem(
                                juz = juz,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp),
                                onClick = { viewModel.openJuz(juz) }
                            )
                        }
                    }
                }
                2 -> {
                    if (bookmarks.isEmpty()) {
                        item {
                            EmptyBookmarksState(
                                onStartReading = { viewModel.setHomeTab(0) }
                            )
                        }
                    } else {
                        item {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${bookmarks.size} saved bookmark(s)",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                TextButton(
                                    onClick = { showClearBookmarksConfirm = true },
                                    modifier = Modifier.testTag("clear_all_bookmarks_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.DeleteSweep,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Clear All")
                                }
                            }
                        }
                        items(bookmarks, key = { it.id }) { bookmark ->
                            BookmarkListItem(
                                bookmark = bookmark,
                                onClick = {
                                    viewModel.openSurah(bookmark.surahNumber, bookmark.ayahNumber)
                                    viewModel.navigateTo(ScreenDestination.READER)
                                },
                                onEditNote = { editingBookmarkNote = bookmark },
                                onDelete = { viewModel.deleteBookmark(bookmark.id) }
                            )
                        }
                    }
                }
            }
        }

            item {
                Spacer(modifier = Modifier.height(88.dp))
            }
        }
    }

    if (showClearBookmarksConfirm) {
        AlertDialog(
            onDismissRequest = { showClearBookmarksConfirm = false },
            title = { Text("Clear All Bookmarks?") },
            text = { Text("This will remove all ${bookmarks.size} saved Ayah bookmarks and notes from this device.") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.clearAllBookmarks()
                        showClearBookmarksConfirm = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.testTag("confirm_clear_bookmarks_button")
                ) {
                    Text("Clear All")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearBookmarksConfirm = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    editingBookmarkNote?.let { bookmark ->
        AyahNoteDialog(
            surahNumber = bookmark.surahNumber,
            ayahNumber = bookmark.ayahNumber,
            surahName = bookmark.surahName,
            initialNote = bookmark.note,
            onSave = { updated -> viewModel.updateBookmarkNote(bookmark.id, updated) },
            onDismiss = { editingBookmarkNote = null }
        )
    }

    if (showCountryPicker) {
        TranslationCountryPickerDialog(
            editions = HadithData.translationEditions,
            selectedEditionId = readerSettings.translationEditionId,
            onSelectEdition = { edition -> viewModel.setTranslationEdition(edition) },
            onDismiss = { showCountryPicker = false }
        )
    }

    if (showReciterPicker) {
        ReciterPickerDialog(
            reciters = HadithData.reciters,
            selectedReciterId = readerSettings.reciterId,
            onSelectReciter = { reciter -> viewModel.setReciter(reciter) },
            onDismiss = { showReciterPicker = false }
        )
    }
}

@Composable
private fun VerseSearchResultCard(
    result: QuranSearchResult,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, IslamicGold.copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${result.surahName} (${result.surahNumber}:${result.ayahNumber})",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Open in Reader →",
                    style = MaterialTheme.typography.labelSmall,
                    color = IslamicGold,
                    fontWeight = FontWeight.Bold
                )
            }
            if (result.arabicText.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = result.arabicText,
                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = AmiriFontFamily),
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = result.translationText,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroHeaderSection(
    progress: UserReadingProgress,
    fardCompleted: Int,
    onResumeReading: () -> Unit,
    onListenNow: () -> Unit,
    onOpenWorship: () -> Unit,
    onOpenQuickManage: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .testTag("hero_banner_card"),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        border = androidx.compose.foundation.BorderStroke(
            1.2.dp,
            Brush.horizontalGradient(
                listOf(
                    IslamicGold.copy(alpha = 0.8f),
                    IslamicGoldLight.copy(alpha = 0.95f),
                    IslamicGold.copy(alpha = 0.6f)
                )
            )
        )
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.img_quran_banner_luxury),
                contentDescription = "Quran Banner Art",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp),
                contentScale = ContentScale.Crop,
                alpha = 0.38f
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.92f),
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.65f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        RubElHizbBadge(
                            number = "✨",
                            size = 28.dp,
                            primaryColor = Color.White,
                            accentColor = IslamicGold,
                            isHighlighted = true
                        )
                        Text(
                            text = "DAILY RECITATION",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = IslamicGoldLight,
                            letterSpacing = 1.4.sp
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.Black.copy(alpha = 0.25f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, IslamicGold.copy(alpha = 0.3f)),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clickable(onClick = onOpenWorship)
                        ) {
                            Text(
                                text = "Salah $fardCompleted/5 • ${progress.dailyStreak}d",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = IslamicGoldLight
                            )
                        }

                        IconButton(
                            onClick = onOpenQuickManage,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.25f))
                                .testTag("quick_manage_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Tune,
                                contentDescription = "Quick Manage Hub",
                                tint = IslamicGoldLight,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Last Read • ${progress.totalAyahsRead} Ayahs Logged",
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White.copy(alpha = 0.85f)
                )
                Text(
                    text = "${progress.surahName} • Ayah ${progress.ayahNumber}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(14.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(IslamicGold, Color(0xFFF59E0B))
                                )
                            )
                            .clickable(onClick = onResumeReading)
                            .padding(horizontal = 16.dp, vertical = 9.dp)
                            .testTag("resume_reading_button"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoStories,
                            contentDescription = "Resume",
                            tint = Color(0xFF1F1600),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Continue Reading",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF1F1600)
                        )
                    }

                    Row(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.White.copy(alpha = 0.2f))
                            .clickable(onClick = onListenNow)
                            .padding(horizontal = 14.dp, vertical = 9.dp)
                            .testTag("hero_listen_button"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = "Listen Now",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Listen",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AyahOfTheDayCard(
    onReadContext: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .testTag("ayah_of_the_day_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, IslamicGold.copy(alpha = 0.35f))
    ) {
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = "Verse",
                        tint = IslamicGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "VERSE OF THE DAY",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = IslamicGold,
                        letterSpacing = 1.sp
                    )
                }
                Text(
                    text = "Ash-Sharh (94:5-6)",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا • إِنَّ مَعَ الْعُسْرِ يُسْرًا",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = AmiriFontFamily,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "\"For indeed, with hardship [will be] ease. Indeed, with hardship [will be] ease.\"",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontStyle = FontStyle.Italic
                ),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Row(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(onClick = onReadContext)
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Read in Surah →",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
private fun SurahListItem(
    surah: Surah,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("surah_item_${surah.number}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.12f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                RubElHizbBadge(
                    number = "${surah.number}",
                    size = 42.dp,
                    primaryColor = MaterialTheme.colorScheme.primary,
                    accentColor = IslamicGold
                )

                Spacer(modifier = Modifier.width(14.dp))

                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = surah.nameEnglish,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        MakkiMadaniBadge(
                            revelationType = surah.revelationType,
                            versesCount = surah.totalVerses
                        )
                    }
                    Text(
                        text = "\"${surah.englishTranslation}\"",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = surah.nameArabic,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = AmiriFontFamily,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.End
            )
        }
    }
}

@Composable
private fun JuzListItem(
    juz: JuzInfo,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("juz_item_${juz.number}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.12f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                RubElHizbBadge(
                    number = "${juz.number}",
                    size = 42.dp,
                    primaryColor = MaterialTheme.colorScheme.primary,
                    accentColor = IslamicGold
                )

                Spacer(modifier = Modifier.width(14.dp))

                Column {
                    Text(
                        text = juz.nameEnglish,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Starts at ${juz.startSurahName} (Ayah ${juz.startAyahNumber})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = juz.nameArabic,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = AmiriFontFamily,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun BookmarkListItem(
    bookmark: BookmarkItem,
    onClick: () -> Unit,
    onEditNote: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable(onClick = onClick)
            .testTag("bookmark_item_${bookmark.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Bookmark,
                        contentDescription = "Bookmark",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${bookmark.surahName} : Ayah ${bookmark.ayahNumber}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onEditNote) {
                        Icon(
                            imageVector = Icons.Filled.EditNote,
                            contentDescription = "Edit note",
                            tint = IslamicGold,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(onClick = onDelete) {
                        Icon(
                            imageVector = Icons.Filled.Clear,
                            contentDescription = "Delete bookmark",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = bookmark.arabicSnippet,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "\"${bookmark.translationSnippet}...\"",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (bookmark.note.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = IslamicGold.copy(alpha = 0.14f)
                ) {
                    Text(
                        text = "Note: ${bookmark.note}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickToolChip(
    title: String,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag("quick_tool_${title.filter { it.isLetter() }}"),
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        border = androidx.compose.foundation.BorderStroke(1.dp, contentColor.copy(alpha = 0.22f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = contentColor
            )
        }
    }
}

@Composable
private fun EmptyBookmarksState(onStartReading: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Filled.Bookmark,
            contentDescription = "No bookmarks",
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "No Bookmarks Yet",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Tap the bookmark icon or note button on any Ayah while reading to save verses & reflections.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
