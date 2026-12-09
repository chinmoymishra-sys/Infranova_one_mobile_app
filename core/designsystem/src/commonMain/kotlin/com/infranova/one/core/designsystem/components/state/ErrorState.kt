package com.infranova.one.core.designsystem.components.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.infranova.one.core.designsystem.components.button.AppButton
import com.infranova.one.core.designsystem.components.text.AppBodyText
import com.infranova.one.core.designsystem.theme.AppTheme
import com.infranova.one.core.localization.resources.Res
import com.infranova.one.core.localization.resources.action_retry
import org.jetbrains.compose.resources.stringResource

@Composable
fun ErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(AppTheme.spacing.xl),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.lg, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AppBodyText(message, textAlign = TextAlign.Center)
        AppButton(stringResource(Res.string.action_retry), onRetry)
    }
}
