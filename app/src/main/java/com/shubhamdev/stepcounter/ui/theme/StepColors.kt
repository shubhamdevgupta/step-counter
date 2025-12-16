package com.shubhamdev.stepcounter.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Central palette for the app. All UI colors should come from MaterialTheme.colorScheme
 * or these extended semantic colors (exposed via StepTheme.colors).
 */
data class StepColors(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val surfaceMuted: Color,
    val primary: Color,
    val onPrimary: Color,
    val secondary: Color,
    val onSecondary: Color,
    val onBackground: Color,
    val onSurface: Color,
    val onSurfaceVariant: Color,
    val accent: Color,
    val chartStart: Color,
    val chartEnd: Color,
    val success: Color,
    val warning: Color,
    val error: Color,
)

val StepDarkColors = StepColors(
    background = Color(0xFF0C1F16),
    surface = Color(0xFF13241C),
    surfaceVariant = Color(0xFF10261D),
    surfaceMuted = Color(0xFF112820),
    primary = Color(0xFF36E27B),
    onPrimary = Color(0xFF00210F),
    secondary = Color(0xFF36D7E2),
    onSecondary = Color(0xFF002024),
    onBackground = Color(0xFFE7F4EC),
    onSurface = Color(0xFFE1EFE6),
    onSurfaceVariant = Color(0xFFA7B2A9),
    accent = Color(0xFF36E27B),
    chartStart = Color(0xFF36D7E2),
    chartEnd = Color(0xFF36E27B),
    success = Color(0xFF4CAF50),
    warning = Color(0xFFFFC107),
    error = Color(0xFFFF6B6B),
)

// Light palette available if we ever support it; mirrors the brand hues.
val StepLightColors = StepColors(
    background = Color(0xFFF7FEFF),
    surface = Color(0xFFE7F4EC),
    surfaceVariant = Color(0xFFD9ECE1),
    surfaceMuted = Color(0xFFD1E6DC),
    primary = Color(0xFF0B9B51),
    onPrimary = Color.White,
    secondary = Color(0xFF0B9B9F),
    onSecondary = Color.White,
    onBackground = Color(0xFF001F24),
    onSurface = Color(0xFF0E2218),
    onSurfaceVariant = Color(0xFF325442),
    accent = Color(0xFF0B9B51),
    chartStart = Color(0xFF0B9B9F),
    chartEnd = Color(0xFF0B9B51),
    success = Color(0xFF2E7D32),
    warning = Color(0xFFFFB300),
    error = Color(0xFFD32F2F),
)

val LocalStepColors = staticCompositionLocalOf { StepDarkColors }

object StepTheme {
    val colors: StepColors
        @Composable
        @ReadOnlyComposable
        get() = LocalStepColors.current
}

