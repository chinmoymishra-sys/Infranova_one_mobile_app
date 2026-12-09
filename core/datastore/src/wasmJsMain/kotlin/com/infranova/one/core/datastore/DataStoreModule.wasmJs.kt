@file:OptIn(ExperimentalWasmJsInterop::class)

package com.infranova.one.core.datastore

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import org.koin.core.module.Module
import org.koin.dsl.module

private fun read(key: String): String? = js("window.localStorage.getItem(key)")

private fun write(
    key: String,
    value: String,
): Unit = js("{ window.localStorage.setItem(key, value); }")

private class LocalStorageAppPreferences : AppPreferences {
    private val state =
        MutableStateFlow(
            UserPreferences(
                themeMode = read(PreferenceKeys.THEME_MODE) ?: "SYSTEM",
                languageTag = read(PreferenceKeys.LANGUAGE_TAG).orEmpty(),
                dynamicColor = read(PreferenceKeys.DYNAMIC_COLOR).toBoolean(),
                onboardingDone = read(PreferenceKeys.ONBOARDING_DONE).toBoolean(),
            ),
        )
    override val preferences: Flow<UserPreferences> = state

    override suspend fun setThemeMode(value: String) {
        write(PreferenceKeys.THEME_MODE, value)
        state.update { it.copy(themeMode = value) }
    }

    override suspend fun setLanguageTag(value: String) {
        write(PreferenceKeys.LANGUAGE_TAG, value)
        state.update { it.copy(languageTag = value) }
    }

    override suspend fun setDynamicColor(value: Boolean) {
        write(PreferenceKeys.DYNAMIC_COLOR, value.toString())
        state.update { it.copy(dynamicColor = value) }
    }

    override suspend fun setOnboardingDone(value: Boolean) {
        write(PreferenceKeys.ONBOARDING_DONE, value.toString())
        state.update { it.copy(onboardingDone = value) }
    }
}

actual val dataStoreModule: Module =
    module {
        single<AppPreferences> { LocalStorageAppPreferences() }
    }
