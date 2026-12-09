package com.infranova.one.core.designsystem.components.button

import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.components.text.AppTextStyle

@Composable
fun AppOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    OutlinedButton(onClick = onClick, modifier = modifier, enabled = enabled) {
        AppText(text, style = AppTextStyle.Label)
    }
}
