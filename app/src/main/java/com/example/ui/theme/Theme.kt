package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Emerald Color Schemes
private val EmeraldLight = lightColorScheme(
    primary = EmeraldPrimaryLight,
    onPrimary = EmeraldOnPrimaryLight,
    primaryContainer = EmeraldPrimaryContainerLight,
    onPrimaryContainer = EmeraldOnPrimaryContainerLight,
    secondary = EmeraldSecondaryLight,
    secondaryContainer = EmeraldSecondaryContainerLight,
    background = EmeraldBackgroundLight,
    onBackground = EmeraldTextPrimaryLight,
    surface = EmeraldSurfaceLight,
    onSurface = EmeraldTextPrimaryLight,
    surfaceVariant = EmeraldSurfaceVariantLight,
    onSurfaceVariant = EmeraldTextSecondaryLight,
    outline = EmeraldOutlineLight
)

private val EmeraldDark = darkColorScheme(
    primary = EmeraldPrimaryDark,
    onPrimary = EmeraldOnPrimaryDark,
    primaryContainer = EmeraldPrimaryContainerDark,
    onPrimaryContainer = EmeraldOnPrimaryContainerDark,
    secondary = EmeraldSecondaryDark,
    secondaryContainer = EmeraldSecondaryContainerDark,
    background = EmeraldBackgroundDark,
    onBackground = EmeraldTextPrimaryDark,
    surface = EmeraldSurfaceDark,
    onSurface = EmeraldTextPrimaryDark,
    surfaceVariant = EmeraldSurfaceVariantDark,
    onSurfaceVariant = EmeraldTextSecondaryDark,
    outline = EmeraldOutlineDark
)

// Desert Gold Color Schemes
private val GoldLight = lightColorScheme(
    primary = GoldPrimaryLight,
    onPrimary = GoldOnPrimaryLight,
    primaryContainer = GoldPrimaryContainerLight,
    onPrimaryContainer = GoldOnPrimaryContainerLight,
    secondary = GoldSecondaryLight,
    secondaryContainer = GoldSecondaryContainerLight,
    background = GoldBackgroundLight,
    onBackground = GoldTextPrimaryLight,
    surface = GoldSurfaceLight,
    onSurface = GoldTextPrimaryLight,
    surfaceVariant = GoldSurfaceVariantLight,
    onSurfaceVariant = GoldTextSecondaryLight,
    outline = GoldOutlineLight
)

private val GoldDark = darkColorScheme(
    primary = GoldPrimaryDark,
    onPrimary = GoldOnPrimaryDark,
    primaryContainer = GoldPrimaryContainerDark,
    onPrimaryContainer = GoldOnPrimaryContainerDark,
    secondary = GoldSecondaryDark,
    secondaryContainer = GoldSecondaryContainerDark,
    background = GoldBackgroundDark,
    onBackground = GoldTextPrimaryDark,
    surface = GoldSurfaceDark,
    onSurface = GoldTextPrimaryDark,
    surfaceVariant = GoldSurfaceVariantDark,
    onSurfaceVariant = GoldTextSecondaryDark,
    outline = GoldOutlineDark
)

// Royal Blue Color Schemes
private val BlueLight = lightColorScheme(
    primary = BluePrimaryLight,
    onPrimary = BlueOnPrimaryLight,
    primaryContainer = BluePrimaryContainerLight,
    onPrimaryContainer = BlueOnPrimaryContainerLight,
    secondary = BlueSecondaryLight,
    secondaryContainer = BlueSecondaryContainerLight,
    background = BlueBackgroundLight,
    onBackground = BlueTextPrimaryLight,
    surface = BlueSurfaceLight,
    onSurface = BlueTextPrimaryLight,
    surfaceVariant = BlueSurfaceVariantLight,
    onSurfaceVariant = BlueTextSecondaryLight,
    outline = BlueOutlineLight
)

private val BlueDark = darkColorScheme(
    primary = BluePrimaryDark,
    onPrimary = BlueOnPrimaryDark,
    primaryContainer = BluePrimaryContainerDark,
    onPrimaryContainer = BlueOnPrimaryContainerDark,
    secondary = BlueSecondaryDark,
    secondaryContainer = BlueSecondaryContainerDark,
    background = BlueBackgroundDark,
    onBackground = BlueTextPrimaryDark,
    surface = BlueSurfaceDark,
    onSurface = BlueTextPrimaryDark,
    surfaceVariant = BlueSurfaceVariantDark,
    onSurfaceVariant = BlueTextSecondaryDark,
    outline = BlueOutlineDark
)

// Natural Earth Color Schemes
private val EarthLight = lightColorScheme(
    primary = EarthPrimaryLight,
    onPrimary = EarthOnPrimaryLight,
    primaryContainer = EarthPrimaryContainerLight,
    onPrimaryContainer = EarthOnPrimaryContainerLight,
    secondary = EarthSecondaryLight,
    secondaryContainer = EarthSecondaryContainerLight,
    background = EarthBackgroundLight,
    onBackground = EarthTextPrimaryLight,
    surface = EarthSurfaceLight,
    onSurface = EarthTextPrimaryLight,
    surfaceVariant = EarthSurfaceVariantLight,
    onSurfaceVariant = EarthTextSecondaryLight,
    outline = EarthOutlineLight
)

private val EarthDark = darkColorScheme(
    primary = EarthPrimaryDark,
    onPrimary = EarthOnPrimaryDark,
    primaryContainer = EarthPrimaryContainerDark,
    onPrimaryContainer = EarthOnPrimaryContainerDark,
    secondary = EarthSecondaryDark,
    secondaryContainer = EarthSecondaryContainerDark,
    background = EarthBackgroundDark,
    onBackground = EarthTextPrimaryDark,
    surface = EarthSurfaceDark,
    onSurface = EarthTextPrimaryDark,
    surfaceVariant = EarthSurfaceVariantDark,
    onSurfaceVariant = EarthTextSecondaryDark,
    outline = EarthOutlineDark
)

// Ruby Crimson Color Schemes
private val RubyLight = lightColorScheme(
    primary = RubyPrimaryLight,
    onPrimary = RubyOnPrimaryLight,
    primaryContainer = RubyPrimaryContainerLight,
    onPrimaryContainer = RubyOnPrimaryContainerLight,
    secondary = RubySecondaryLight,
    secondaryContainer = RubySecondaryContainerLight,
    background = RubyBackgroundLight,
    onBackground = RubyTextPrimaryLight,
    surface = RubySurfaceLight,
    onSurface = RubyTextPrimaryLight,
    surfaceVariant = RubySurfaceVariantLight,
    onSurfaceVariant = RubyTextSecondaryLight,
    outline = RubyOutlineLight
)

private val RubyDark = darkColorScheme(
    primary = RubyPrimaryDark,
    onPrimary = RubyOnPrimaryDark,
    primaryContainer = RubyPrimaryContainerDark,
    onPrimaryContainer = RubyOnPrimaryContainerDark,
    secondary = RubySecondaryDark,
    secondaryContainer = RubySecondaryContainerDark,
    background = RubyBackgroundDark,
    onBackground = RubyTextPrimaryDark,
    surface = RubySurfaceDark,
    onSurface = RubyTextPrimaryDark,
    surfaceVariant = RubySurfaceVariantDark,
    onSurfaceVariant = RubyTextSecondaryDark,
    outline = RubyOutlineDark
)

// Warm Sepia Color Scheme
private val SepiaColorScheme = lightColorScheme(
    primary = SepiaPrimary,
    onPrimary = SepiaOnPrimary,
    primaryContainer = SepiaPrimaryContainer,
    onPrimaryContainer = SepiaOnPrimaryContainer,
    secondary = Color(0xFF7A5C33),
    secondaryContainer = Color(0xFFEADCC6),
    background = SepiaBackground,
    onBackground = SepiaTextPrimary,
    surface = SepiaSurface,
    onSurface = SepiaTextPrimary,
    surfaceVariant = SepiaSurfaceVariant,
    onSurfaceVariant = SepiaTextSecondary,
    outline = SepiaOutline
)

// AMOLED Pure Black Color Scheme
private fun createAmoledScheme(accentColor: String): ColorScheme {
    val primaryAccent = when {
        accentColor.contains("Gold", ignoreCase = true) -> GoldPrimaryDark
        accentColor.contains("Blue", ignoreCase = true) -> BluePrimaryDark
        accentColor.contains("Earth", ignoreCase = true) -> EarthPrimaryDark
        accentColor.contains("Ruby", ignoreCase = true) -> RubyPrimaryDark
        else -> EmeraldPrimaryDark
    }
    return darkColorScheme(
        primary = primaryAccent,
        onPrimary = Color.Black,
        primaryContainer = Color(0xFF1C2B20),
        onPrimaryContainer = primaryAccent,
        secondary = Color(0xFF8E9991),
        secondaryContainer = Color(0xFF222824),
        background = AmoledBackground,
        onBackground = AmoledTextPrimary,
        surface = AmoledSurface,
        onSurface = AmoledTextPrimary,
        surfaceVariant = AmoledSurfaceVariant,
        onSurfaceVariant = AmoledTextSecondary,
        outline = AmoledOutline
    )
}

@Composable
fun QuranAppTheme(
    themeMode: String = "System Default",
    accentColor: String = "Emerald Green",
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val isDark = when {
        themeMode.contains("Dark", ignoreCase = true) && !themeMode.contains("System", ignoreCase = true) -> true
        themeMode.contains("Light", ignoreCase = true) && !themeMode.contains("System", ignoreCase = true) -> false
        themeMode.contains("AMOLED", ignoreCase = true) -> true
        themeMode.contains("Sepia", ignoreCase = true) -> false
        else -> systemDark
    }

    val colorScheme = when {
        themeMode.contains("Sepia", ignoreCase = true) -> SepiaColorScheme
        themeMode.contains("AMOLED", ignoreCase = true) -> createAmoledScheme(accentColor)
        accentColor.contains("Gold", ignoreCase = true) -> if (isDark) GoldDark else GoldLight
        accentColor.contains("Blue", ignoreCase = true) -> if (isDark) BlueDark else BlueLight
        accentColor.contains("Earth", ignoreCase = true) -> if (isDark) EarthDark else EarthLight
        accentColor.contains("Ruby", ignoreCase = true) -> if (isDark) RubyDark else RubyLight
        else -> if (isDark) EmeraldDark else EmeraldLight
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
