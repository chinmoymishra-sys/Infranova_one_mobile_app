package com.infranova.one.core.designsystem.components.input

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.infranova.one.core.designsystem.components.button.AppIconButton
import com.infranova.one.core.designsystem.resources.Res
import com.infranova.one.core.designsystem.resources.ic_visibility
import com.infranova.one.core.designsystem.resources.ic_visibility_off
import com.infranova.one.core.localization.resources.password_hide
import com.infranova.one.core.localization.resources.password_show
import org.jetbrains.compose.resources.stringResource
import com.infranova.one.core.localization.resources.Res as Strings

@Composable
fun AppPasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    error: String? = null,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    var visible by remember { mutableStateOf(false) }
    AppTextField(
        value = value,
        onValueChange = onValueChange,
        label = label,
        modifier = modifier,
        error = error,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        keyboardActions = keyboardActions,
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            AppIconButton(
                icon = if (visible) Res.drawable.ic_visibility_off else Res.drawable.ic_visibility,
                contentDescription =
                    stringResource(
                        if (visible) Strings.string.password_hide else Strings.string.password_show,
                    ),
                onClick = { visible = !visible },
            )
        },
    )
}
