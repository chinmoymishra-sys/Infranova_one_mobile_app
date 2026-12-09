package com.infranova.one.core.ui.paging

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.infranova.one.core.designsystem.components.feedback.LoadingIndicator
import com.infranova.one.core.designsystem.theme.AppTheme

/** Calls [onLoadMore] when the user gets within [prefetch] items of the end. */
@Composable
fun <T> PagingList(
    items: List<T>,
    isLoading: Boolean,
    hasMore: Boolean,
    onLoadMore: () -> Unit,
    modifier: Modifier = Modifier,
    key: ((T) -> Any)? = null,
    prefetch: Int = 3,
    itemContent: @Composable (T) -> Unit,
) {
    val listState = rememberLazyListState()
    val nearEnd by remember(items.size) {
        derivedStateOf {
            val last =
                listState.layoutInfo.visibleItemsInfo
                    .lastOrNull()
                    ?.index ?: 0
            last >= items.lastIndex - prefetch
        }
    }
    LaunchedEffect(nearEnd, hasMore, isLoading) {
        if (nearEnd && hasMore && !isLoading) onLoadMore()
    }
    LazyColumn(state = listState, modifier = modifier) {
        items(items, key = key) { itemContent(it) }
        if (isLoading) {
            item {
                Box(Modifier.fillMaxWidth().padding(AppTheme.spacing.lg), contentAlignment = Alignment.Center) {
                    LoadingIndicator()
                }
            }
        }
    }
}
