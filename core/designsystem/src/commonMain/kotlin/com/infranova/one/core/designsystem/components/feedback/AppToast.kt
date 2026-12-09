package com.infranova.one.core.designsystem.components.feedback

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.components.text.AppTextStyle
import com.infranova.one.core.designsystem.theme.AppTheme
import kotlinx.coroutines.delay

/** In-app toast that behaves the same on every platform. Hidden when [message] is null. */
@Composable
fun AppToast(
    message: String?,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    durationMillis: Long = 2_500,
) {
    if (message == null) return
    LaunchedEffect(message) {
        delay(durationMillis)
        onDismiss()
    }
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.inverseSurface,
        shape = MaterialTheme.shapes.extraLarge,
    ) {
        AppText(
            text = message,
            modifier = Modifier.padding(horizontal = AppTheme.spacing.lg, vertical = AppTheme.spacing.md),
            style = AppTextStyle.BodySmall,
        )
    }
}
