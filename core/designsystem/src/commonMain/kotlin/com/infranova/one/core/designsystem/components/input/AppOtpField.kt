package com.infranova.one.core.designsystem.components.input

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.components.text.AppTextStyle
import com.infranova.one.core.designsystem.theme.AppTheme

@Composable
fun AppOtpField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    length: Int = 6,
) {
    BasicTextField(
        value = value,
        onValueChange = { input -> onValueChange(input.filter(Char::isDigit).take(length)) },
        modifier = modifier,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        decorationBox = {
            Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
                repeat(length) { index ->
                    val active = index == value.length
                    val color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                    Box(
                        modifier =
                            Modifier
                                .size(44.dp)
                                .border(if (active) 2.dp else 1.dp, color, MaterialTheme.shapes.small),
                        contentAlignment = Alignment.Center,
                    ) {
                        AppText(value.getOrNull(index)?.toString().orEmpty(), style = AppTextStyle.Title)
                    }
                }
            }
        },
    )
}
