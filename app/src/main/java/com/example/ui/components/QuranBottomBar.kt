package com.example.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.CloudSync
import androidx.compose.material.icons.outlined.CompassCalibration
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.TouchApp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.theme.IslamicGold
import com.example.ui.viewmodel.ScreenDestination

private val primaryNavItems = listOf(
    NavigationItem(
        destination = ScreenDestination.HOME,
        label = "Quran",
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_home_button"
    ),
    NavigationItem(
        destination = ScreenDestination.READER,
        label = "Read",
        selectedIcon = Icons.Filled.AutoStories,
        unselectedIcon = Icons.Outlined.AutoStories,
        testTag = "nav_reader_button"
    ),
    NavigationItem(
        destination = ScreenDestination.TASBIH,
        label = "Tasbih",
        selectedIcon = Icons.Filled.TouchApp,
        unselectedIcon = Icons.Outlined.TouchApp,
        testTag = "nav_tasbih_button"
    ),
    NavigationItem(
        destination = ScreenDestination.PRAYER_DUA,
        label = "Prayers",
        selectedIcon = Icons.Filled.CompassCalibration,
        unselectedIcon = Icons.Outlined.CompassCalibration,
        testTag = "nav_prayer_button"
    ),
    NavigationItem(
        destination = ScreenDestination.PROFILE_SYNC,
        label = "Cloud Sync",
        selectedIcon = Icons.Filled.CloudSync,
        unselectedIcon = Icons.Outlined.CloudSync,
        testTag = "nav_profile_button"
    )
)

@Composable
fun QuranBottomBar(
    currentScreen: ScreenDestination,
    onNavigate: (ScreenDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 6.dp,
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            brush = Brush.horizontalGradient(
                listOf(
                    Color.Transparent,
                    IslamicGold.copy(alpha = 0.4f),
                    Color.Transparent
                )
            )
        )
    ) {
        NavigationBar(
            modifier = Modifier
                .testTag("quran_bottom_nav")
                .windowInsetsPadding(WindowInsets.navigationBars),
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onSurface
        ) {
            primaryNavItems.forEach { item ->
                val isSelected = currentScreen == item.destination ||
                    (item.destination == ScreenDestination.PRAYER_DUA &&
                        (currentScreen == ScreenDestination.DUAS || currentScreen == ScreenDestination.PRAYER_TIMES))
                NavigationBarItem(
                    modifier = Modifier.testTag(item.testTag),
                    selected = isSelected,
                    onClick = { onNavigate(item.destination) },
                    icon = {
                        Icon(
                            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = item.label
                        )
                    },
                    label = {
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelSmall
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }
        }
    }
}

@Composable
fun QuranNavigationRail(
    currentScreen: ScreenDestination,
    onNavigate: (ScreenDestination) -> Unit,
    onOpenQuickManage: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxHeight(),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 4.dp
    ) {
        NavigationRail(
            modifier = Modifier
                .fillMaxHeight()
                .testTag("quran_nav_rail")
                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Vertical + WindowInsetsSides.Start)),
            containerColor = Color.Transparent,
            header = {
                IconButton(
                    onClick = onOpenQuickManage,
                    modifier = Modifier.testTag("rail_quick_manage_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Tune,
                        contentDescription = "Quick Manage Hub",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        ) {
            Spacer(modifier = Modifier.height(6.dp))
            primaryNavItems.forEach { item ->
                val isSelected = currentScreen == item.destination ||
                    (item.destination == ScreenDestination.PRAYER_DUA &&
                        (currentScreen == ScreenDestination.DUAS || currentScreen == ScreenDestination.PRAYER_TIMES))
                NavigationRailItem(
                    modifier = Modifier.testTag(item.testTag),
                    selected = isSelected,
                    onClick = { onNavigate(item.destination) },
                    icon = {
                        Icon(
                            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = item.label
                        )
                    },
                    label = {
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelSmall
                        )
                    },
                    colors = NavigationRailItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }
        }
    }
}

private data class NavigationItem(
    val destination: ScreenDestination,
    val label: String,
    val selectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    val unselectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    val testTag: String
)
