package com.infranova.one.feature.auth.presentation.register

import androidx.compose.foundation.layout.fillMaxWidth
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
import com.infranova.one.core.designsystem.components.input.AppPasswordField
import com.infranova.one.core.designsystem.components.input.AppTextField
import com.infranova.one.core.designsystem.components.text.AppClickableText
import com.infranova.one.core.designsystem.components.text.AppHeadline
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.components.text.AppTextStyle
import com.infranova.one.core.localization.resources.Res
import com.infranova.one.core.localization.resources.field_confirm_password
import com.infranova.one.core.localization.resources.field_email
import com.infranova.one.core.localization.resources.field_name
import com.infranova.one.core.localization.resources.field_password
import com.infranova.one.core.localization.resources.register_action
import com.infranova.one.core.localization.resources.register_have_account
import com.infranova.one.core.localization.resources.register_title
import com.infranova.one.core.ui.util.ObserveAsEvents
import com.infranova.one.feature.auth.presentation.components.AuthForm
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RegisterScreen(
    onRegistered: () -> Unit,
    onBackToLogin: () -> Unit,
    viewModel: RegisterViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ObserveAsEvents(viewModel.effects) { effect ->
        when (effect) {
            RegisterEffect.NavigateHome -> onRegistered()
        }
    }
    RegisterContent(state = state, onEvent = viewModel::onEvent, onBackToLogin = onBackToLogin)
}

@Composable
internal fun RegisterContent(
    state: RegisterState,
    onEvent: (RegisterEvent) -> Unit,
    onBackToLogin: () -> Unit,
) {
    AuthForm {
        AppHeadline(stringResource(Res.string.register_title), textAlign = TextAlign.Center)
        AppTextField(
            value = state.name,
            onValueChange = { onEvent(RegisterEvent.NameChanged(it)) },
            label = stringResource(Res.string.field_name),
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
        )
        AppTextField(
            value = state.email,
            onValueChange = { onEvent(RegisterEvent.EmailChanged(it)) },
            label = stringResource(Res.string.field_email),
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
        )
        AppPasswordField(
            value = state.password,
            onValueChange = { onEvent(RegisterEvent.PasswordChanged(it)) },
            label = stringResource(Res.string.field_password),
            modifier = Modifier.fillMaxWidth(),
        )
        AppPasswordField(
            value = state.confirmPassword,
            onValueChange = { onEvent(RegisterEvent.ConfirmPasswordChanged(it)) },
            label = stringResource(Res.string.field_confirm_password),
            modifier = Modifier.fillMaxWidth(),
            keyboardActions = KeyboardActions(onDone = { onEvent(RegisterEvent.Submit) }),
        )
        state.error?.let {
            AppText(it.asString(), style = AppTextStyle.BodySmall, color = MaterialTheme.colorScheme.error)
        }
        AppButton(
            text = stringResource(Res.string.register_action),
            onClick = { onEvent(RegisterEvent.Submit) },
            modifier = Modifier.fillMaxWidth(),
            loading = state.isLoading,
        )
        AppClickableText(stringResource(Res.string.register_have_account), onBackToLogin)
    }
}
