package com.infranova.one.core.designsystem.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

internal val LightColors =
    lightColorScheme(
        primary = Color(0xFF2456D6),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFDBE2FF),
        onPrimaryContainer = Color(0xFF00184A),
        secondary = Color(0xFF565E74),
        onSecondary = Color(0xFFFFFFFF),
        background = Color(0xFFFAF9FD),
        onBackground = Color(0xFF1A1B20),
        surface = Color(0xFFFAF9FD),
        onSurface = Color(0xFF1A1B20),
        surfaceVariant = Color(0xFFE2E2EC),
        onSurfaceVariant = Color(0xFF45464F),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
    )

internal val DarkColors =
    darkColorScheme(
        primary = Color(0xFFB4C5FF),
        onPrimary = Color(0xFF002A78),
        primaryContainer = Color(0xFF003EA8),
        onPrimaryContainer = Color(0xFFDBE2FF),
        secondary = Color(0xFFBEC6E0),
        onSecondary = Color(0xFF283044),
        background = Color(0xFF121317),
        onBackground = Color(0xFFE3E2E8),
        surface = Color(0xFF121317),
        onSurface = Color(0xFFE3E2E8),
        surfaceVariant = Color(0xFF45464F),
        onSurfaceVariant = Color(0xFFC5C6D0),
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
    )

/** Colors Material3 does not provide. */
@Immutable
data class ExtraColors(
    val success: Color,
    val warning: Color,
    val info: Color,
)

val LightExtraColors = ExtraColors(Color(0xFF1B6D3A), Color(0xFF8A5A00), Color(0xFF00658E))
val DarkExtraColors = ExtraColors(Color(0xFF8BD89D), Color(0xFFFFBA45), Color(0xFF83CFFF))

internal val LocalExtraColors = staticCompositionLocalOf { LightExtraColors }
