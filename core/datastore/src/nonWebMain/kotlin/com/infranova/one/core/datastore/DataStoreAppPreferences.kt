package com.infranova.one.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import okio.Path.Companion.toPath

internal const val PREFERENCES_FILE = "app.preferences_pb"

internal fun createDataStore(path: String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(produceFile = { path.toPath() })

internal class DataStoreAppPreferences(
    private val store: DataStore<Preferences>,
) : AppPreferences {
    private val themeMode = stringPreferencesKey(PreferenceKeys.THEME_MODE)
    private val languageTag = stringPreferencesKey(PreferenceKeys.LANGUAGE_TAG)
    private val dynamicColor = booleanPreferencesKey(PreferenceKeys.DYNAMIC_COLOR)
    private val onboardingDone = booleanPreferencesKey(PreferenceKeys.ONBOARDING_DONE)

    override val preferences: Flow<UserPreferences> =
        store.data
            .catch { emit(emptyPreferences()) }
            .map {
                UserPreferences(
                    themeMode = it[themeMode] ?: "SYSTEM",
                    languageTag = it[languageTag].orEmpty(),
                    dynamicColor = it[dynamicColor] ?: false,
                    onboardingDone = it[onboardingDone] ?: false,
                )
            }

    override suspend fun setThemeMode(value: String) {
        store.edit { it[themeMode] = value }
    }

    override suspend fun setLanguageTag(value: String) {
        store.edit { it[languageTag] = value }
    }

    override suspend fun setDynamicColor(value: Boolean) {
        store.edit { it[dynamicColor] = value }
    }

    override suspend fun setOnboardingDone(value: Boolean) {
        store.edit { it[onboardingDone] = value }
    }
}
