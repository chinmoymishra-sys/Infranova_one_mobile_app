package com.infranova.one.core.localization

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue

/** Runtime locale override so the in-app language picker works without a restart. */
expect object LocalAppLocale {
    /** @param tag BCP-47 language tag, or null/empty to follow the system. */
    @Composable
    infix fun provides(tag: String?): ProvidedValue<*>
}
