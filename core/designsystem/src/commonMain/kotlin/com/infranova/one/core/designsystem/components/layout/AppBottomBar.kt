package com.infranova.one.core.designsystem.components.layout

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.infranova.one.core.designsystem.components.image.AppIcon
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.components.text.AppTextStyle
import org.jetbrains.compose.resources.DrawableResource

data class AppBottomBarItem(
    val label: String,
    val icon: DrawableResource,
)

@Composable
fun AppBottomBar(
    items: List<AppBottomBarItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(modifier) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = index == selectedIndex,
                onClick = { onSelect(index) },
                icon = { AppIcon(item.icon, contentDescription = null) },
                label = { AppText(item.label, style = AppTextStyle.Label) },
            )
        }
    }
}
