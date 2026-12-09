package com.infranova.one.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

@Composable
fun AppTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val dark =
        when (themeMode) {
            ThemeMode.LIGHT -> false
            ThemeMode.DARK -> true
            ThemeMode.SYSTEM -> isSystemInDarkTheme()
        }
    val colorScheme = rememberColorScheme(dark, dynamicColor)
    SystemBarsAppearance(dark)

    CompositionLocalProvider(
        LocalSpacing provides Spacing(),
        LocalExtraColors provides if (dark) DarkExtraColors else LightExtraColors,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = appTypography(),
            shapes = AppShapes,
            content = content,
        )
    }
}

object AppTheme {
    val spacing: Spacing @Composable get() = LocalSpacing.current
    val extraColors: ExtraColors @Composable get() = LocalExtraColors.current
}
