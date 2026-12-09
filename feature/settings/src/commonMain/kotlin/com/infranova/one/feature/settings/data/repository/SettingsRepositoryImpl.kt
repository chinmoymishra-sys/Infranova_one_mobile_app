package com.infranova.one.feature.settings.data.repository

import com.infranova.one.core.datastore.AppPreferences
import com.infranova.one.feature.settings.domain.model.AppSettings
import com.infranova.one.feature.settings.domain.model.ThemePreference
import com.infranova.one.feature.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsRepositoryImpl(
    private val preferences: AppPreferences,
) : SettingsRepository {
    override val settings: Flow<AppSettings> =
        preferences.preferences.map { stored ->
            AppSettings(
                theme = ThemePreference.entries.firstOrNull { it.name == stored.themeMode } ?: ThemePreference.SYSTEM,
                languageTag = stored.languageTag,
                dynamicColor = stored.dynamicColor,
            )
        }

    override suspend fun setTheme(theme: ThemePreference) = preferences.setThemeMode(theme.name)

    override suspend fun setLanguage(tag: String) = preferences.setLanguageTag(tag)

    override suspend fun setDynamicColor(enabled: Boolean) = preferences.setDynamicColor(enabled)
}
