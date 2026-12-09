package com.infranova.one.feature.settings.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.infranova.one.core.designsystem.adaptive.CenteredContent
import com.infranova.one.core.designsystem.components.button.AppOutlinedButton
import com.infranova.one.core.designsystem.components.feedback.AppDialog
import com.infranova.one.core.designsystem.components.layout.AppDivider
import com.infranova.one.core.designsystem.components.layout.AppScaffold
import com.infranova.one.core.designsystem.components.layout.AppTopBar
import com.infranova.one.core.designsystem.components.text.AppBodyText
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.components.text.AppTextStyle
import com.infranova.one.core.designsystem.theme.AppTheme
import com.infranova.one.core.designsystem.theme.isDynamicColorSupported
import com.infranova.one.core.localization.AppLanguage
import com.infranova.one.core.localization.resources.Res
import com.infranova.one.core.localization.resources.action_cancel
import com.infranova.one.core.localization.resources.language_ar
import com.infranova.one.core.localization.resources.language_en
import com.infranova.one.core.localization.resources.language_es
import com.infranova.one.core.localization.resources.language_hi
import com.infranova.one.core.localization.resources.language_system
import com.infranova.one.core.localization.resources.logout_confirm
import com.infranova.one.core.localization.resources.settings_about
import com.infranova.one.core.localization.resources.settings_dynamic_color
import com.infranova.one.core.localization.resources.settings_language
import com.infranova.one.core.localization.resources.settings_logout
import com.infranova.one.core.localization.resources.settings_theme
import com.infranova.one.core.localization.resources.settings_title
import com.infranova.one.core.localization.resources.settings_version
import com.infranova.one.core.localization.resources.theme_dark
import com.infranova.one.core.localization.resources.theme_light
import com.infranova.one.core.localization.resources.theme_system
import com.infranova.one.core.ui.util.ObserveAsEvents
import com.infranova.one.feature.settings.domain.model.ThemePreference
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onLoggedOut: () -> Unit,
    viewModel: SettingsViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ObserveAsEvents(viewModel.effects) { effect ->
        when (effect) {
            SettingsEffect.LoggedOut -> onLoggedOut()
        }
    }
    SettingsContent(state, viewModel::onEvent, onBack)
}

@Composable
internal fun SettingsContent(
    state: SettingsState,
    onEvent: (SettingsEvent) -> Unit,
    onBack: () -> Unit,
) {
    AppScaffold(topBar = { AppTopBar(stringResource(Res.string.settings_title), onBack = onBack) }) {
        CenteredContent {
            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(AppTheme.spacing.lg),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
            ) {
                AppText(Res.string.settings_theme, style = AppTextStyle.Title)
                ThemePreference.entries.forEach { theme ->
                    val label =
                        when (theme) {
                            ThemePreference.SYSTEM -> Res.string.theme_system
                            ThemePreference.LIGHT -> Res.string.theme_light
                            ThemePreference.DARK -> Res.string.theme_dark
                        }
                    OptionRow(stringResource(label), selected = state.settings.theme == theme) {
                        onEvent(SettingsEvent.ThemeSelected(theme))
                    }
                }
                if (isDynamicColorSupported) {
                    SwitchRow(stringResource(Res.string.settings_dynamic_color), state.settings.dynamicColor) {
                        onEvent(SettingsEvent.DynamicColorChanged(it))
                    }
                }
                AppDivider()
                AppText(Res.string.settings_language, style = AppTextStyle.Title)
                AppLanguage.entries.forEach { language ->
                    val label =
                        when (language) {
                            AppLanguage.SYSTEM -> Res.string.language_system
                            AppLanguage.EN -> Res.string.language_en
                            AppLanguage.ES -> Res.string.language_es
                            AppLanguage.HI -> Res.string.language_hi
                            AppLanguage.AR -> Res.string.language_ar
                        }
                    OptionRow(stringResource(label), selected = state.settings.languageTag == language.tag) {
                        onEvent(SettingsEvent.LanguageSelected(language.tag))
                    }
                }
                AppDivider()
                AppText(Res.string.settings_about, style = AppTextStyle.Title)
                AppBodyText(stringResource(Res.string.settings_version, state.versionName, state.environment))
                AppOutlinedButton(
                    text = stringResource(Res.string.settings_logout),
                    onClick = { onEvent(SettingsEvent.LogoutClicked) },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
    if (state.confirmLogout) {
        AppDialog(
            title = stringResource(Res.string.settings_logout),
            message = stringResource(Res.string.logout_confirm),
            confirmText = stringResource(Res.string.settings_logout),
            dismissText = stringResource(Res.string.action_cancel),
            onConfirm = { onEvent(SettingsEvent.LogoutConfirmed) },
            onDismiss = { onEvent(SettingsEvent.LogoutDismissed) },
        )
    }
}

@Composable
private fun OptionRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
                .padding(vertical = AppTheme.spacing.sm),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = null)
        AppText(label)
    }
}

@Composable
private fun SwitchRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth().toggleable(checked, role = Role.Switch, onValueChange = onCheckedChange),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AppText(label)
        Switch(checked = checked, onCheckedChange = null)
    }
}
