package com.infranova.one.core.designsystem.modifier

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.TimeSource

/** Ignores repeated taps within [debounceMillis]. */
fun Modifier.debounceClickable(
    debounceMillis: Long = 500,
    onClick: () -> Unit,
): Modifier =
    composed {
        val lastClick = remember { arrayOfNulls<TimeSource.Monotonic.ValueTimeMark>(1) }
        clickable {
            val last = lastClick[0]
            if (last == null || last.elapsedNow() >= debounceMillis.milliseconds) {
                lastClick[0] = TimeSource.Monotonic.markNow()
                onClick()
            }
        }
    }

@Composable
fun Modifier.shimmer(): Modifier {
    val transition = rememberInfiniteTransition()
    val alpha by transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(durationMillis = 900, easing = LinearEasing), RepeatMode.Reverse),
    )
    return background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = alpha))
}

fun Modifier.softShadow(
    elevation: Dp,
    shape: Shape,
): Modifier = shadow(elevation = elevation, shape = shape)
