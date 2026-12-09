package com.infranova.one.feature.settings.domain.repository

import com.infranova.one.feature.settings.domain.model.AppSettings
import com.infranova.one.feature.settings.domain.model.ThemePreference
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val settings: Flow<AppSettings>

    suspend fun setTheme(theme: ThemePreference)

    suspend fun setLanguage(tag: String)

    suspend fun setDynamicColor(enabled: Boolean)
}
