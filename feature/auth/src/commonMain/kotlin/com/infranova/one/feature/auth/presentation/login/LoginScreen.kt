package com.infranova.one.feature.auth.presentation.login

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.infranova.one.core.designsystem.components.button.AppButton
import com.infranova.one.core.designsystem.components.image.AppImage
import com.infranova.one.core.designsystem.components.input.AppPasswordField
import com.infranova.one.core.designsystem.components.input.AppTextField
import com.infranova.one.core.designsystem.components.text.AppBodyText
import com.infranova.one.core.designsystem.components.text.AppClickableText
import com.infranova.one.core.designsystem.components.text.AppHeadline
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.components.text.AppTextStyle
import com.infranova.one.core.designsystem.resources.logo
import com.infranova.one.core.designsystem.theme.AppTheme
import com.infranova.one.core.localization.resources.Res
import com.infranova.one.core.localization.resources.field_email
import com.infranova.one.core.localization.resources.field_password
import com.infranova.one.core.localization.resources.login_action
import com.infranova.one.core.localization.resources.login_no_account
import com.infranova.one.core.localization.resources.login_subtitle
import com.infranova.one.core.localization.resources.login_title
import com.infranova.one.core.ui.util.ObserveAsEvents
import com.infranova.one.feature.auth.presentation.components.AuthForm
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import com.infranova.one.core.designsystem.resources.Res as Drawables

@Composable
fun LoginScreen(
    onLoggedIn: () -> Unit,
    onRegister: () -> Unit,
    viewModel: LoginViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ObserveAsEvents(viewModel.effects) { effect ->
        when (effect) {
            LoginEffect.NavigateHome -> onLoggedIn()
        }
    }
    LoginContent(state = state, onEvent = viewModel::onEvent, onRegister = onRegister)
}

@Composable
internal fun LoginContent(
    state: LoginState,
    onEvent: (LoginEvent) -> Unit,
    onRegister: () -> Unit,
) {
    AuthForm {
        AppImage(Drawables.drawable.logo, contentDescription = null, modifier = Modifier.size(AppTheme.spacing.xxl * 2))
        AppHeadline(stringResource(Res.string.login_title), textAlign = TextAlign.Center)
        AppBodyText(stringResource(Res.string.login_subtitle), textAlign = TextAlign.Center)
        AppTextField(
            value = state.email,
            onValueChange = { onEvent(LoginEvent.EmailChanged(it)) },
            label = stringResource(Res.string.field_email),
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
        )
        AppPasswordField(
            value = state.password,
            onValueChange = { onEvent(LoginEvent.PasswordChanged(it)) },
            label = stringResource(Res.string.field_password),
            modifier = Modifier.fillMaxWidth(),
            keyboardActions = KeyboardActions(onDone = { onEvent(LoginEvent.Submit) }),
        )
        state.error?.let {
            AppText(it.asString(), style = AppTextStyle.BodySmall, color = MaterialTheme.colorScheme.error)
        }
        AppButton(
            text = stringResource(Res.string.login_action),
            onClick = { onEvent(LoginEvent.Submit) },
            modifier = Modifier.fillMaxWidth(),
            loading = state.isLoading,
        )
        AppClickableText(stringResource(Res.string.login_no_account), onRegister)
    }
}
