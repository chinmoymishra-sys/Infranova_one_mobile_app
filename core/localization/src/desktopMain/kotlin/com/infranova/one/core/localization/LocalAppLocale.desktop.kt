package com.infranova.one.core.localization

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.staticCompositionLocalOf
import java.util.Locale

actual object LocalAppLocale {
    private val systemLocale: Locale = Locale.getDefault()
    private val local = staticCompositionLocalOf { systemLocale.toLanguageTag() }

    @Composable
    actual infix fun provides(tag: String?): ProvidedValue<*> {
        val locale = if (tag.isNullOrEmpty()) systemLocale else Locale.forLanguageTag(tag)
        Locale.setDefault(locale)
        return local.provides(locale.toLanguageTag())
    }
}
