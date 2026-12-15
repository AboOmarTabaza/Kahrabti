package com.example.kahrabti.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = EnergyGreen,
    secondary = EnergyYellow,
    tertiary = EnergyYellow,
    background = AppBackground,
    surface = CardBackground,
    onPrimary = CardBackground,
    onSecondary = TextPrimary,
    onTertiary = TextPrimary,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    error = ErrorRed,
    primaryContainer = Color(0xFFD1FAE5),
    onPrimaryContainer = EnergyGreen,
    secondaryContainer = Color(0xFFD1FAE5),
    onSecondaryContainer = EnergyGreen
)

@Composable
fun KahrabtiTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}