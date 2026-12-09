package com.infranova.one.core.localization

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.key
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

/** Applies language and layout direction, and recreates [content] when the language changes. */
@Composable
fun ProvideAppLanguage(
    language: AppLanguage,
    content: @Composable () -> Unit,
) {
    val systemDirection = LocalLayoutDirection.current
    val direction =
        when {
            language == AppLanguage.SYSTEM -> systemDirection
            language.isRtl -> LayoutDirection.Rtl
            else -> LayoutDirection.Ltr
        }
    CompositionLocalProvider(
        LocalAppLocale provides language.tag.ifEmpty { null },
        LocalLayoutDirection provides direction,
    ) {
        key(language) { content() }
    }
}
