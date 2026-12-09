package com.infranova.one.core.datastore

import kotlinx.coroutines.flow.Flow

/** Non-sensitive settings only. Tokens belong in `core:security`. */
data class UserPreferences(
    val themeMode: String = "SYSTEM",
    val languageTag: String = "",
    val dynamicColor: Boolean = false,
    val onboardingDone: Boolean = false,
)

interface AppPreferences {
    val preferences: Flow<UserPreferences>

    suspend fun setThemeMode(value: String)

    suspend fun setLanguageTag(value: String)

    suspend fun setDynamicColor(value: Boolean)

    suspend fun setOnboardingDone(value: Boolean)
}
