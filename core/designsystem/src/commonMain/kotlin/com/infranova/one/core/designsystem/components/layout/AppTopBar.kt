package com.infranova.one.core.designsystem.components.layout

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.infranova.one.core.designsystem.components.button.AppIconButton
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.components.text.AppTextStyle
import com.infranova.one.core.designsystem.resources.Res
import com.infranova.one.core.designsystem.resources.ic_back
import com.infranova.one.core.localization.resources.action_back
import org.jetbrains.compose.resources.stringResource
import com.infranova.one.core.localization.resources.Res as Strings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    TopAppBar(
        title = { AppText(title, style = AppTextStyle.Title, maxLines = 1) },
        modifier = modifier,
        navigationIcon = {
            if (onBack != null) {
                AppIconButton(
                    icon = Res.drawable.ic_back,
                    contentDescription = stringResource(Strings.string.action_back),
                    onClick = onBack,
                    // Mirror the arrow for right-to-left languages.
                    modifier = Modifier.graphicsLayer { scaleX = if (rtl) -1f else 1f },
                )
            }
        },
        actions = actions,
    )
}
