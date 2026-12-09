package com.infranova.one.core.designsystem.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

/** Whether the platform can derive colors from the user's wallpaper. */
expect val isDynamicColorSupported: Boolean

@Composable
internal expect fun dynamicColorScheme(dark: Boolean): ColorScheme?

@Composable
internal fun rememberColorScheme(
    dark: Boolean,
    dynamicColor: Boolean,
): ColorScheme {
    val dynamic = if (dynamicColor) dynamicColorScheme(dark) else null
    return dynamic ?: if (dark) DarkColors else LightColors
}
