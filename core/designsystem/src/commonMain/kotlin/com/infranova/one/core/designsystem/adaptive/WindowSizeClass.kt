package com.infranova.one.core.designsystem.adaptive

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class WindowSizeClass {
    COMPACT, // phone
    MEDIUM, // tablet / foldable
    EXPANDED, // desktop / large tablet
    ;

    companion object {
        fun fromWidth(width: Dp): WindowSizeClass =
            when {
                width < 600.dp -> COMPACT
                width < 840.dp -> MEDIUM
                else -> EXPANDED
            }
    }
}
