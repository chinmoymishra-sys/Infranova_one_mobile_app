package com.infranova.one.core.designsystem.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

actual val isDynamicColorSupported: Boolean = false

@Composable
internal actual fun dynamicColorScheme(dark: Boolean): ColorScheme? = null
