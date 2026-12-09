package com.infranova.one.core.localization

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.staticCompositionLocalOf
import platform.Foundation.NSLocale
import platform.Foundation.NSUserDefaults
import platform.Foundation.preferredLanguages

private const val LANGUAGES_KEY = "AppleLanguages"

actual object LocalAppLocale {
    private val systemTag = NSLocale.preferredLanguages.firstOrNull() as? String ?: "en"
    private val local = staticCompositionLocalOf { systemTag }

    @Composable
    actual infix fun provides(tag: String?): ProvidedValue<*> {
        val defaults = NSUserDefaults.standardUserDefaults
        if (tag.isNullOrEmpty()) {
            defaults.removeObjectForKey(LANGUAGES_KEY)
        } else {
            defaults.setObject(listOf(tag), LANGUAGES_KEY)
        }
        return local.provides(tag.takeUnless { it.isNullOrEmpty() } ?: systemTag)
    }
}
