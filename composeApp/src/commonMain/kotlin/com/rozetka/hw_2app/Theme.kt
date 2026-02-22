package com.rozetka.hw_2app

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme()
private val LightColorScheme = lightColorScheme()

@Composable
private fun animateColorScheme(target: ColorScheme): ColorScheme {
    return target.copy(
        primary = animateColorAsState(target.primary, tween(500)).value,
        onPrimary = animateColorAsState(target.onPrimary, tween(500)).value,
        primaryContainer = animateColorAsState(target.primaryContainer, tween(500)).value,
        onPrimaryContainer = animateColorAsState(target.onPrimaryContainer, tween(500)).value,
        inversePrimary = animateColorAsState(target.inversePrimary, tween(500)).value,
        secondary = animateColorAsState(target.secondary, tween(500)).value,
        onSecondary = animateColorAsState(target.onSecondary, tween(500)).value,
        secondaryContainer = animateColorAsState(target.secondaryContainer, tween(500)).value,
        onSecondaryContainer = animateColorAsState(target.onSecondaryContainer, tween(500)).value,
        tertiary = animateColorAsState(target.tertiary, tween(500)).value,
        onTertiary = animateColorAsState(target.onTertiary, tween(500)).value,
        tertiaryContainer = animateColorAsState(target.tertiaryContainer, tween(500)).value,
        onTertiaryContainer = animateColorAsState(target.onTertiaryContainer, tween(500)).value,
        background = animateColorAsState(target.background, tween(500)).value,
        onBackground = animateColorAsState(target.onBackground, tween(500)).value,
        surface = animateColorAsState(target.surface, tween(500)).value,
        onSurface = animateColorAsState(target.onSurface, tween(500)).value,
        surfaceVariant = animateColorAsState(target.surfaceVariant, tween(500)).value,
        onSurfaceVariant = animateColorAsState(target.onSurfaceVariant, tween(500)).value,
        surfaceTint = animateColorAsState(target.surfaceTint, tween(500)).value,
        inverseSurface = animateColorAsState(target.inverseSurface, tween(500)).value,
        inverseOnSurface = animateColorAsState(target.inverseOnSurface, tween(500)).value,
        error = animateColorAsState(target.error, tween(500)).value,
        onError = animateColorAsState(target.onError, tween(500)).value,
        errorContainer = animateColorAsState(target.errorContainer, tween(500)).value,
        onErrorContainer = animateColorAsState(target.onErrorContainer, tween(500)).value,
        outline = animateColorAsState(target.outline, tween(500)).value,
        outlineVariant = animateColorAsState(target.outlineVariant, tween(500)).value,
        scrim = animateColorAsState(target.scrim, tween(500)).value,
    )
}

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val targetColorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    val animatedColorScheme = animateColorScheme(targetColorScheme)

    MaterialTheme(
        colorScheme = animatedColorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}