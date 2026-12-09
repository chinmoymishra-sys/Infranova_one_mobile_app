package com.infranova.one.core.designsystem.components.text

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign

@Composable
fun AppBodyText(
    text: String,
    modifier: Modifier = Modifier,
    textAlign: TextAlign? = null,
) {
    AppText(text, modifier, AppTextStyle.Body, MaterialTheme.colorScheme.onSurfaceVariant, textAlign)
}
