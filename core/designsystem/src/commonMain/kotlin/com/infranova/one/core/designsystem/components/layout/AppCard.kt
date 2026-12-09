package com.infranova.one.core.designsystem.components.layout

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.infranova.one.core.designsystem.theme.AppTheme

@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val spacing = AppTheme.spacing.lg
    val body: @Composable ColumnScope.() -> Unit = {
        Column(Modifier.padding(spacing), content = content)
    }
    if (onClick == null) {
        Card(modifier = modifier, content = body)
    } else {
        Card(onClick = onClick, modifier = modifier, content = body)
    }
}
