package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.components.MiniAudioBar
import com.example.ui.components.QuickManageSheet
import com.example.ui.components.QuranBottomBar
import com.example.ui.components.QuranNavigationRail
import com.example.ui.screens.AboutQuranScreen
import com.example.ui.screens.AsmaUlHusnaScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.DonationScreen
import com.example.ui.screens.FeedbackScreen
import com.example.ui.screens.HadithScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IslamicCalendarScreen
import com.example.ui.screens.KhatamPlannerScreen
import com.example.ui.screens.PrayerDuaScreen
import com.example.ui.screens.ProfileSyncScreen
import com.example.ui.screens.ReaderScreen
import com.example.ui.screens.ReportScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TasbihScreen
import com.example.ui.screens.WorshipTrackerScreen
import com.example.ui.screens.ZakatScreen
import com.example.ui.theme.QuranAppTheme
import com.example.ui.viewmodel.QuranViewModel
import com.example.ui.viewmodel.ScreenDestination

class MainActivity : ComponentActivity() {

    private val viewModel: QuranViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val preferences by viewModel.appPreferences.collectAsState()
            QuranAppTheme(
                themeMode = preferences.themeMode,
                accentColor = preferences.accentColor
            ) {
                QuranAppContent(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun QuranAppContent(viewModel: QuranViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val zenMode by viewModel.zenMode.collectAsState()
    val showQuickManage by viewModel.showQuickManage.collectAsState()
    val preferences by viewModel.appPreferences.collectAsState()
    val readerSettings by viewModel.readerSettings.collectAsState()
    val selectedSurah by viewModel.selectedSurah.collectAsState()
    val currentPlayingAyahIndex by viewModel.currentPlayingAyahIndex.collectAsState()
    val isPlayingAudio by viewModel.isPlayingAudio.collectAsState()
    val isAudioBuffering by viewModel.isAudioBuffering.collectAsState()
    val cachedSurahsCount by viewModel.cachedSurahsCount.collectAsState()
    val isPrefetching by viewModel.isPrefetching.collectAsState()
    val prefetchProgress by viewModel.prefetchProgress.collectAsState()

    val inZenReader = currentScreen == ScreenDestination.READER && zenMode

    // Exit Zen mode first if active, otherwise handle backstack
    BackHandler(enabled = inZenReader) {
        viewModel.setZenMode(false)
    }

    BackHandler(enabled = !inZenReader && currentScreen != ScreenDestination.HOME) {
        viewModel.navigateBack()
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideScreen = maxWidth >= 600.dp
        val showMiniAudio = currentScreen != ScreenDestination.READER &&
            (currentPlayingAyahIndex != null || isPlayingAudio)

        val renderBody: @Composable (PaddingValues) -> Unit = { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
            ) {
                Crossfade(
                    targetState = currentScreen,
                    modifier = Modifier.fillMaxSize(),
                    label = "screen_crossfade"
                ) { screen ->
                    when (screen) {
                        ScreenDestination.HOME -> HomeScreen(viewModel = viewModel)
                        ScreenDestination.READER -> ReaderScreen(viewModel = viewModel)
                        ScreenDestination.TASBIH -> TasbihScreen(viewModel = viewModel)
                        ScreenDestination.PRAYER_DUA -> PrayerDuaScreen(viewModel = viewModel)
                        ScreenDestination.DUAS -> PrayerDuaScreen(viewModel = viewModel)
                        ScreenDestination.PRAYER_TIMES -> PrayerDuaScreen(viewModel = viewModel)
                        ScreenDestination.PROFILE_SYNC -> ProfileSyncScreen(viewModel = viewModel)
                        ScreenDestination.SETTINGS -> SettingsScreen(viewModel = viewModel)
                        ScreenDestination.HADITH -> HadithScreen(viewModel = viewModel)
                        ScreenDestination.DONATION -> DonationScreen(viewModel = viewModel)
                        ScreenDestination.CONTACT -> ContactScreen(viewModel = viewModel)
                        ScreenDestination.REPORT -> ReportScreen(viewModel = viewModel)
                        ScreenDestination.FEEDBACK -> FeedbackScreen(viewModel = viewModel)
                        ScreenDestination.ASMA_UL_HUSNA -> AsmaUlHusnaScreen(viewModel = viewModel)
                        ScreenDestination.ZAKAT_CALCULATOR -> ZakatScreen(viewModel = viewModel)
                        ScreenDestination.ISLAMIC_CALENDAR -> IslamicCalendarScreen(viewModel = viewModel)
                        ScreenDestination.KHATAM_PLANNER -> KhatamPlannerScreen(viewModel = viewModel)
                        ScreenDestination.WORSHIP_TRACKER -> WorshipTrackerScreen(viewModel = viewModel)
                        ScreenDestination.ABOUT_QURAN -> AboutQuranScreen(viewModel = viewModel)
                    }
                }

                AnimatedVisibility(
                    visible = showMiniAudio,
                    enter = slideInVertically(initialOffsetY = { it }),
                    exit = slideOutVertically(targetOffsetY = { it }),
                    modifier = Modifier.align(Alignment.BottomCenter)
                ) {
                    MiniAudioBar(
                        surah = selectedSurah,
                        reciterName = readerSettings.reciterName,
                        currentAyahIndex = currentPlayingAyahIndex,
                        isPlaying = isPlayingAudio,
                        isBuffering = isAudioBuffering,
                        onTogglePlayPause = { viewModel.togglePlayPauseCurrentSurah() },
                        onNext = { viewModel.playNextAyah() },
                        onClose = { viewModel.stopAudio() },
                        onOpenReader = { viewModel.navigateTo(ScreenDestination.READER) }
                    )
                }
            }
        }

        if (isWideScreen) {
            Row(modifier = Modifier.fillMaxSize()) {
                if (!inZenReader) {
                    QuranNavigationRail(
                        currentScreen = currentScreen,
                        onNavigate = { viewModel.navigateTo(it) },
                        onOpenQuickManage = { viewModel.setQuickManageVisible(true) }
                    )
                }
                Scaffold(modifier = Modifier.weight(1f)) { innerPadding ->
                    renderBody(innerPadding)
                }
            }
        } else {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                bottomBar = {
                    if (!inZenReader) {
                        QuranBottomBar(
                            currentScreen = currentScreen,
                            onNavigate = { viewModel.navigateTo(it) }
                        )
                    }
                }
            ) { innerPadding ->
                renderBody(innerPadding)
            }
        }
    }

    if (showQuickManage) {
        QuickManageSheet(
            preferences = preferences,
            readerSettings = readerSettings,
            cachedSurahsCount = cachedSurahsCount,
            isPrefetching = isPrefetching,
            prefetchProgress = prefetchProgress,
            onSetThemeMode = { viewModel.setThemeMode(it) },
            onSetAccentColor = { viewModel.setAccentColor(it) },
            onUpdateReaderSettings = { viewModel.updateReaderSettings(it) },
            onDownloadJuzAmma = { viewModel.prefetchJuzAmma(it) },
            onDownloadFullQuran = { viewModel.prefetchFullQuran(it) },
            onClearCache = { viewModel.clearOfflineCache(it) },
            onNavigate = { viewModel.navigateTo(it) },
            onDismiss = { viewModel.setQuickManageVisible(false) },
            onApplyPreset = { viewModel.applyReadingPreset(it) }
        )
    }
}
