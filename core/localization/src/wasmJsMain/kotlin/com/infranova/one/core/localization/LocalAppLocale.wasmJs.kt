@file:OptIn(ExperimentalWasmJsInterop::class)

package com.infranova.one.core.localization

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.staticCompositionLocalOf

// index.html overrides navigator.languages to read window.__customLocale.
private fun setCustomLocale(tag: String?): Unit =
    js(
        "{ window.__customLocale = tag; document.documentElement.lang = tag || 'en'; }",
    )

private fun currentLanguage(): String = js("window.navigator.language")

actual object LocalAppLocale {
    private val local = staticCompositionLocalOf { currentLanguage() }

    @Composable
    actual infix fun provides(tag: String?): ProvidedValue<*> {
        val value = tag?.replace('_', '-')?.ifEmpty { null }
        setCustomLocale(value)
        return local.provides(value ?: currentLanguage())
    }
}
