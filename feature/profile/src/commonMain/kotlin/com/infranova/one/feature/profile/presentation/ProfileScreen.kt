package com.infranova.one.feature.profile.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.infranova.one.core.designsystem.components.image.AppAvatar
import com.infranova.one.core.designsystem.components.layout.AppScaffold
import com.infranova.one.core.designsystem.components.layout.AppTopBar
import com.infranova.one.core.designsystem.components.state.EmptyState
import com.infranova.one.core.designsystem.components.state.FullScreenLoader
import com.infranova.one.core.designsystem.components.text.AppBodyText
import com.infranova.one.core.designsystem.components.text.AppHeadline
import com.infranova.one.core.designsystem.theme.AppTheme
import com.infranova.one.core.localization.resources.Res
import com.infranova.one.core.localization.resources.empty_title
import com.infranova.one.core.localization.resources.profile_title
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun ProfileScreen(
    userId: String,
    onBack: () -> Unit,
    viewModel: ProfileViewModel = koinViewModel { parametersOf(userId) },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ProfileContent(state, onBack)
}

@Composable
internal fun ProfileContent(
    state: ProfileState,
    onBack: () -> Unit,
) {
    AppScaffold(topBar = { AppTopBar(stringResource(Res.string.profile_title), onBack = onBack) }) {
        when (state) {
            ProfileState.Loading -> {
                FullScreenLoader()
            }

            ProfileState.NotFound -> {
                EmptyState(stringResource(Res.string.empty_title))
            }

            is ProfileState.Loaded -> {
                Column(
                    modifier = Modifier.fillMaxSize().padding(AppTheme.spacing.xl),
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    AppAvatar(state.user.name, state.user.avatarUrl, size = AppTheme.spacing.xxl * 3)
                    AppHeadline(state.user.name)
                    AppBodyText(state.user.email)
                }
            }
        }
    }
}
