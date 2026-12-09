package com.infranova.one.feature.home.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.infranova.one.core.designsystem.adaptive.CenteredContent
import com.infranova.one.core.designsystem.components.button.AppIconButton
import com.infranova.one.core.designsystem.components.layout.AppCard
import com.infranova.one.core.designsystem.components.layout.AppScaffold
import com.infranova.one.core.designsystem.components.layout.AppTopBar
import com.infranova.one.core.designsystem.components.state.ErrorState
import com.infranova.one.core.designsystem.components.text.AppHeadline
import com.infranova.one.core.designsystem.components.text.AppText
import com.infranova.one.core.designsystem.resources.ic_person
import com.infranova.one.core.designsystem.resources.ic_settings
import com.infranova.one.core.designsystem.theme.AppTheme
import com.infranova.one.core.localization.resources.Res
import com.infranova.one.core.localization.resources.home_greeting
import com.infranova.one.core.localization.resources.home_title
import com.infranova.one.core.localization.resources.notifications
import com.infranova.one.core.localization.resources.profile_title
import com.infranova.one.core.localization.resources.settings_title
import com.infranova.one.core.ui.paging.PagingList
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import com.infranova.one.core.designsystem.resources.Res as Drawables

@Composable
fun HomeScreen(
    onProfile: (userId: String) -> Unit,
    onSettings: () -> Unit,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    HomeContent(state, viewModel::onEvent, onProfile, onSettings)
}

@Composable
internal fun HomeContent(
    state: HomeState,
    onEvent: (HomeEvent) -> Unit,
    onProfile: (String) -> Unit,
    onSettings: () -> Unit,
) {
    AppScaffold(
        topBar = {
            AppTopBar(title = stringResource(Res.string.home_title)) {
                state.user?.let { user ->
                    AppIconButton(
                        Drawables.drawable.ic_person,
                        stringResource(Res.string.profile_title),
                        { onProfile(user.id) },
                    )
                }
                AppIconButton(Drawables.drawable.ic_settings, stringResource(Res.string.settings_title), onSettings)
            }
        },
    ) {
        CenteredContent {
            val error = state.error
            if (error != null && state.items.isEmpty()) {
                ErrorState(error.asString(), onRetry = { onEvent(HomeEvent.LoadMore) })
            } else {
                Column(Modifier.fillMaxSize().padding(horizontal = AppTheme.spacing.lg)) {
                    state.user?.let {
                        AppHeadline(
                            stringResource(Res.string.home_greeting, it.name),
                            Modifier.padding(vertical = AppTheme.spacing.md),
                        )
                    }
                    PagingList(
                        items = state.items,
                        isLoading = state.isLoading,
                        hasMore = state.hasMore,
                        onLoadMore = { onEvent(HomeEvent.LoadMore) },
                        modifier = Modifier.fillMaxSize(),
                        key = { it.id },
                    ) { item ->
                        AppCard(Modifier.fillMaxWidth().padding(vertical = AppTheme.spacing.xs)) {
                            AppText(
                                pluralStringResource(
                                    Res.plurals.notifications,
                                    item.notificationCount,
                                    item.notificationCount,
                                ),
                            )
                        }
                    }
                }
            }
        }
    }
}
