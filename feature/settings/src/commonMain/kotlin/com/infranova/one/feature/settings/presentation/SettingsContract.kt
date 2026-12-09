package com.infranova.one.feature.settings.presentation

import com.infranova.one.core.ui.mvi.UiEffect
import com.infranova.one.core.ui.mvi.UiEvent
import com.infranova.one.core.ui.mvi.UiState
import com.infranova.one.feature.settings.domain.model.AppSettings
import com.infranova.one.feature.settings.domain.model.ThemePreference

data class SettingsState(
    val settings: AppSettings = AppSettings(),
    val versionName: String = "",
    val environment: String = "",
    val confirmLogout: Boolean = false,
) : UiState

sealed interface SettingsEvent : UiEvent {
    data class ThemeSelected(
        val theme: ThemePreference,
    ) : SettingsEvent

    data class LanguageSelected(
        val tag: String,
    ) : SettingsEvent

    data class DynamicColorChanged(
        val enabled: Boolean,
    ) : SettingsEvent

    data object LogoutClicked : SettingsEvent

    data object LogoutConfirmed : SettingsEvent

    data object LogoutDismissed : SettingsEvent
}

sealed interface SettingsEffect : UiEffect {
    data object LoggedOut : SettingsEffect
}
