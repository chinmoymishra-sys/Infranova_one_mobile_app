package com.infranova.one.core.designsystem.components.feedback

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.infranova.one.core.designsystem.modifier.shimmer

@Composable
fun ShimmerBox(modifier: Modifier = Modifier) {
    Box(modifier.clip(MaterialTheme.shapes.small).shimmer())
}
