package com.infranova.one.core.designsystem.components.text

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

enum class AppTextStyle { DisplayLarge, Headline, Title, Body, BodySmall, Label, Caption }

@Composable
internal fun AppTextStyle.toTextStyle(): TextStyle =
    when (this) {
        AppTextStyle.DisplayLarge -> MaterialTheme.typography.displayLarge
        AppTextStyle.Headline -> MaterialTheme.typography.headlineMedium
        AppTextStyle.Title -> MaterialTheme.typography.titleMedium
        AppTextStyle.Body -> MaterialTheme.typography.bodyLarge
        AppTextStyle.BodySmall -> MaterialTheme.typography.bodyMedium
        AppTextStyle.Label -> MaterialTheme.typography.labelLarge
        AppTextStyle.Caption -> MaterialTheme.typography.bodySmall
    }

@Composable
fun AppText(
    text: String,
    modifier: Modifier = Modifier,
    style: AppTextStyle = AppTextStyle.Body,
    color: Color = Color.Unspecified,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = style.toTextStyle(),
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow,
    )
}

/** Resource-based overload so screens never hold hard-coded strings. */
@Composable
fun AppText(
    res: StringResource,
    modifier: Modifier = Modifier,
    style: AppTextStyle = AppTextStyle.Body,
    color: Color = Color.Unspecified,
    textAlign: TextAlign? = null,
    vararg args: Any,
) {
    AppText(stringResource(res, *args), modifier, style, color, textAlign)
}
