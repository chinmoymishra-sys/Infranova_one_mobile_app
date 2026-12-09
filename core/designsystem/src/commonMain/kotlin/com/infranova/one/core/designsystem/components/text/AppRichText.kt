package com.infranova.one.core.designsystem.components.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString

/** For mixed styles and inline links; build the string with `buildAnnotatedString`. */
@Composable
fun AppRichText(
    text: AnnotatedString,
    modifier: Modifier = Modifier,
    style: AppTextStyle = AppTextStyle.Body,
) {
    Text(text = text, modifier = modifier, style = style.toTextStyle())
}
