package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = OnEmeraldPrimary,
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = OnEmeraldContainer,
    secondary = OchreSecondary,
    onSecondary = OnOchreSecondary,
    secondaryContainer = OchreContainer,
    onSecondaryContainer = OnOchreContainer,
    tertiary = TerracottaTertiary,
    onTertiary = OnTerracottaTertiary,
    tertiaryContainer = TerracottaContainer,
    onTertiaryContainer = OnTerracottaContainer,
    background = CreamBackground,
    onBackground = InkOnBackground,
    surface = CreamSurface,
    onSurface = InkOnBackground,
    surfaceVariant = CreamSurfaceVariant,
    onSurfaceVariant = InkSurfaceVariant,
    outline = WarmOutline,
    outlineVariant = WarmOutlineVariant,
    surfaceContainerLowest = SurfaceContainerLowestLight,
    surfaceContainerLow = SurfaceContainerLowLight,
    surfaceContainer = SurfaceContainerLight,
    surfaceContainerHigh = SurfaceContainerHighLight
)

private val DarkColorScheme = darkColorScheme(
    primary = EmeraldDarkPrimary,
    onPrimary = OnEmeraldDarkPrimary,
    primaryContainer = EmeraldDarkContainer,
    onPrimaryContainer = OnEmeraldDarkContainer,
    secondary = OchreDarkSecondary,
    onSecondary = OnOchreDarkSecondary,
    secondaryContainer = OchreDarkContainer,
    onSecondaryContainer = OnOchreDarkContainer,
    tertiary = TerracottaDarkTertiary,
    onTertiary = OnTerracottaDarkTertiary,
    tertiaryContainer = TerracottaDarkContainer,
    onTertiaryContainer = OnTerracottaDarkContainer,
    background = DarkBackground,
    onBackground = LightOnDarkBackground,
    surface = DarkSurface,
    onSurface = LightOnDarkBackground,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = LightOnDarkSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    surfaceContainerLowest = SurfaceContainerLowestDark,
    surfaceContainerLow = SurfaceContainerLowDark,
    surfaceContainer = SurfaceContainerDark,
    surfaceContainerHigh = SurfaceContainerHighDark
)

val StudyShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun UgandaStudyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = StudyShapes,
        content = content
    )
}
