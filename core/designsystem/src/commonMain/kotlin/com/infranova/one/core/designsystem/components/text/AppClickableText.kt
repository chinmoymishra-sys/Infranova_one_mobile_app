package com.infranova.one.core.designsystem.components.text

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import com.infranova.one.core.designsystem.theme.AppTheme

@Composable
fun AppClickableText(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppText(
        text = text,
        modifier =
            modifier
                .clickable(role = Role.Button, onClick = onClick)
                .minimumInteractiveComponentSize()
                .padding(horizontal = AppTheme.spacing.sm),
        style = AppTextStyle.Label,
        color = MaterialTheme.colorScheme.primary,
    )
}
