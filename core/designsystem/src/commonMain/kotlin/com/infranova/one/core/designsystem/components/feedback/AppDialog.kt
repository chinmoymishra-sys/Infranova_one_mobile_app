package com.infranova.one.core.designsystem.components.feedback

import androidx.compose.material3.AlertDialog
import androidx.compose.runtime.Composable
import com.infranova.one.core.designsystem.components.button.AppTextButton
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.components.text.AppTextStyle

@Composable
fun AppDialog(
    title: String,
    message: String,
    confirmText: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    dismissText: String? = null,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { AppText(title, style = AppTextStyle.Title) },
        text = { AppText(message) },
        confirmButton = { AppTextButton(confirmText, onConfirm) },
        dismissButton = dismissText?.let { { AppTextButton(it, onDismiss) } },
    )
}
