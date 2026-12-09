package com.infranova.one.core.designsystem.components.button

import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.infranova.one.core.designsystem.components.image.AppIcon
import org.jetbrains.compose.resources.DrawableResource

@Composable
fun AppIconButton(
    icon: DrawableResource,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    IconButton(onClick = onClick, modifier = modifier) { AppIcon(icon, contentDescription) }
}
