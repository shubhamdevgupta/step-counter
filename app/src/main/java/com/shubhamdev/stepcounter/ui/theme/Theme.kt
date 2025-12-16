package com.shubhamdev.stepcounter.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember

private fun stepDarkColorScheme(): Pair<ColorScheme, StepColors> {
    val step = StepDarkColors
    val scheme = darkColorScheme(
        primary = step.primary,
        onPrimary = step.onPrimary,
        secondary = step.secondary,
        onSecondary = step.onSecondary,
        background = step.background,
        onBackground = step.onBackground,
        surface = step.surface,
        onSurface = step.onSurface,
        surfaceVariant = step.surfaceVariant,
        onSurfaceVariant = step.onSurfaceVariant,
        error = step.error
    )
    return scheme to step
}

private fun stepLightColorScheme(): Pair<ColorScheme, StepColors> {
    val step = StepLightColors
    val light = lightColorScheme(
        primary = step.primary,
        onPrimary = step.onPrimary,
        secondary = step.secondary,
        onSecondary = step.onSecondary,
        background = step.background,
        onBackground = step.onBackground,
        surface = step.surface,
        onSurface = step.onSurface,
        surfaceVariant = step.surfaceVariant,
        onSurfaceVariant = step.onSurfaceVariant,
        error = step.error
    )
    return light to step
}

@Composable
fun StepTheme(
    useDarkTheme: Boolean = true, // default to branded dark look
    content: @Composable () -> Unit
) {
    val (colorScheme, stepColors) = remember(useDarkTheme) {
        if (useDarkTheme) stepDarkColorScheme() else stepLightColorScheme()
    }

    CompositionLocalProvider(LocalStepColors provides stepColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = StepCounterTypography,
            shapes = StepCounterShapes,
            content = content
        )
    }
}

// Backwards-compat wrapper for existing calls.
@Composable
fun StepCounterTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) = StepTheme(useDarkTheme, content)
