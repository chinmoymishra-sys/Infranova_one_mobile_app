package com.infranova.one.core.designsystem.components.input

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import com.infranova.one.core.designsystem.components.button.AppIconButton
import com.infranova.one.core.designsystem.components.image.AppIcon
import com.infranova.one.core.designsystem.resources.Res
import com.infranova.one.core.designsystem.resources.ic_close
import com.infranova.one.core.designsystem.resources.ic_search
import com.infranova.one.core.localization.resources.action_clear
import com.infranova.one.core.localization.resources.action_search
import org.jetbrains.compose.resources.stringResource
import com.infranova.one.core.localization.resources.Res as Strings

@Composable
fun AppSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    onSearch: (String) -> Unit = {},
) {
    AppTextField(
        value = query,
        onValueChange = onQueryChange,
        label = stringResource(Strings.string.action_search),
        modifier = modifier,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onSearch(query) }),
        trailingIcon = {
            if (query.isEmpty()) {
                AppIcon(Res.drawable.ic_search, contentDescription = null)
            } else {
                AppIconButton(Res.drawable.ic_close, stringResource(Strings.string.action_clear), { onQueryChange("") })
            }
        },
    )
}
