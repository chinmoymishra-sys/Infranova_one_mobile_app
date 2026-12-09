package com.infranova.one.core.designsystem.components.text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign

@Composable
fun AppHeadline(
    text: String,
    modifier: Modifier = Modifier,
    textAlign: TextAlign? = null,
) {
    AppText(text, modifier.semantics { heading() }, AppTextStyle.Headline, textAlign = textAlign)
}
