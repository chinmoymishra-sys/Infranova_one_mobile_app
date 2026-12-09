package com.infranova.one.core.designsystem.components.image

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import com.infranova.one.core.designsystem.resources.Res
import com.infranova.one.core.designsystem.resources.img_error
import com.infranova.one.core.designsystem.resources.img_placeholder
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

/** @param model URL string, [DrawableResource], ByteArray or anything else Coil understands. */
@Composable
fun AppImage(
    model: Any?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    shape: Shape = RectangleShape,
    placeholder: DrawableResource = Res.drawable.img_placeholder,
    error: DrawableResource = Res.drawable.img_error,
) {
    when (model) {
        is DrawableResource -> {
            Image(
                painter = painterResource(model),
                contentDescription = contentDescription,
                modifier = modifier.clip(shape),
                contentScale = contentScale,
            )
        }

        else -> {
            AsyncImage(
                model = model,
                contentDescription = contentDescription,
                modifier = modifier.clip(shape),
                contentScale = contentScale,
                placeholder = painterResource(placeholder),
                error = painterResource(error),
            )
        }
    }
}
