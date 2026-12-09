package com.infranova.one.core.designsystem.theme

import androidx.compose.runtime.Composable

/** Keeps system bar icons readable when the in-app theme differs from the system theme. */
@Composable
internal expect fun SystemBarsAppearance(dark: Boolean)
