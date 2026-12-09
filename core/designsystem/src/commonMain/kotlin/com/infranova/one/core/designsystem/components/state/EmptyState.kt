package com.infranova.one.core.designsystem.components.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.infranova.one.core.designsystem.components.text.AppBodyText
import com.infranova.one.core.designsystem.components.text.AppHeadline
import com.infranova.one.core.designsystem.theme.AppTheme

@Composable
fun EmptyState(
    title: String,
    modifier: Modifier = Modifier,
    message: String? = null,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(AppTheme.spacing.xl),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AppHeadline(title, textAlign = TextAlign.Center)
        if (message != null) AppBodyText(message, textAlign = TextAlign.Center)
    }
}
