package com.infranova.one.core.designsystem.components.image

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import com.infranova.one.core.designsystem.resources.Res
import com.infranova.one.core.designsystem.resources.img_placeholder

@Composable
fun ImagePlaceholder(modifier: Modifier = Modifier) {
    AppImage(Res.drawable.img_placeholder, null, modifier, ContentScale.Fit)
}
