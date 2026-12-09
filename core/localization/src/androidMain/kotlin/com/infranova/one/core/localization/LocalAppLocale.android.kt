package com.infranova.one.core.localization

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

actual object LocalAppLocale {
    private var systemLocale: Locale? = null

    @Suppress("DEPRECATION") // updateConfiguration is needed for a restart-free switch
    @Composable
    actual infix fun provides(tag: String?): ProvidedValue<*> {
        val current = LocalConfiguration.current
        val system = systemLocale ?: Locale.getDefault().also { systemLocale = it }
        val locale = if (tag.isNullOrEmpty()) system else Locale.forLanguageTag(tag)
        Locale.setDefault(locale)
        val configuration = Configuration(current).apply { setLocale(locale) }
        val resources = LocalContext.current.resources
        resources.updateConfiguration(configuration, resources.displayMetrics)
        return LocalConfiguration.provides(configuration)
    }
}
