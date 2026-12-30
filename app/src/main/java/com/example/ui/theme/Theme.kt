package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColors = darkColorScheme(
    primary = BrandBlue,
    onPrimary = Color(0xFF061329),
    primaryContainer = Color(0xFF1A2B4C),
    onPrimaryContainer = Color(0xFFD6E6FF),
    secondary = BrandViolet,
    onSecondary = Color(0xFF1B0D33),
    secondaryContainer = Color(0xFF2B2142),
    onSecondaryContainer = Color(0xFFE7DAFF),
    tertiary = BrandRose,
    onTertiary = Color(0xFF2E0B14),
    tertiaryContainer = Color(0xFF3E1F28),
    onTertiaryContainer = Color(0xFFFFD7DE),
    background = ObsidianBg,
    onBackground = ObsidianTextPrimary,
    surface = ObsidianSurface,
    onSurface = ObsidianTextPrimary,
    surfaceVariant = ObsidianSurfaceVariant,
    onSurfaceVariant = ObsidianTextSecondary,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = ObsidianSurface,
    surfaceContainer = ObsidianSurfaceVariant,
    surfaceContainerHigh = ObsidianSurfaceHigh,
    surfaceContainerHighest = Color(0xFF2C303B),
    outline = ObsidianBorder,
    outlineVariant = Color(0xFF232630),
    error = ErrorCoral,
    onError = Color(0xFF2D0A0A),
)

private val LightColors = lightColorScheme(
    primary = LightPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDDE8FF),
    onPrimaryContainer = Color(0xFF0C2B63),
    secondary = LightSecondary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFECE2FF),
    onSecondaryContainer = Color(0xFF2D125E),
    tertiary = LightTertiary,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFDFE5),
    onTertiaryContainer = Color(0xFF4F1120),
    background = LightBg,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = LightSurface,
    surfaceContainer = LightSurfaceVariant,
    surfaceContainerHigh = LightSurfaceHigh,
    surfaceContainerHighest = Color(0xFFD8DDEA),
    outline = LightBorder,
    outlineVariant = Color(0xFFE3E7F0),
    error = Color(0xFFDC2626),
    onError = Color.White,
)

private val GChatShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

enum class AppThemeMode(val label: String) {
    DARK("Obsidian Dark"),
    LIGHT("Clean Light"),
    SYSTEM("System"),
}

val GChatGradientBrush = Brush.linearGradient(
    colors = listOf(BrandBlue, BrandViolet, BrandRose),
)

val GChatTitleBrush = Brush.horizontalGradient(
    colors = listOf(BrandBlue, BrandViolet),
)

@Composable
fun GChatTheme(
    themeMode: AppThemeMode = AppThemeMode.DARK,
    content: @Composable () -> Unit,
) {
    val isDark = when (themeMode) {
        AppThemeMode.DARK -> true
        AppThemeMode.LIGHT -> false
        AppThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    MaterialTheme(
        colorScheme = if (isDark) DarkColors else LightColors,
        typography = GChatTypography,
        shapes = GChatShapes,
        content = content,
    )
}
