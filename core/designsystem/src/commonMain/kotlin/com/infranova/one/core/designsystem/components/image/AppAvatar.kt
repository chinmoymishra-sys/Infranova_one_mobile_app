package com.infranova.one.core.designsystem.components.image

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.infranova.one.core.common.extensions.initials
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.components.text.AppTextStyle

/** Circular avatar that falls back to the person's initials. */
@Composable
fun AppAvatar(
    name: String,
    imageUrl: String?,
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
) {
    if (imageUrl.isNullOrBlank()) {
        Box(
            modifier =
                modifier
                    .size(size)
                    .background(MaterialTheme.colorScheme.primaryContainer, CircleShape)
                    .semantics { contentDescription = name },
            contentAlignment = Alignment.Center,
        ) {
            AppText(name.initials(), style = AppTextStyle.Title, color = MaterialTheme.colorScheme.onPrimaryContainer)
        }
    } else {
        AppImage(model = imageUrl, contentDescription = name, modifier = modifier.size(size), shape = CircleShape)
    }
}
