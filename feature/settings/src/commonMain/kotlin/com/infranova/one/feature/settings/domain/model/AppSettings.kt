package com.infranova.one.feature.settings.domain.model

enum class ThemePreference { SYSTEM, LIGHT, DARK }

data class AppSettings(
    val theme: ThemePreference = ThemePreference.SYSTEM,
    val languageTag: String = "",
    val dynamicColor: Boolean = false,
)
