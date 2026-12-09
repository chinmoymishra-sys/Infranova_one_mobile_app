package com.infranova.one.feature.onboarding.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.infranova.one.core.designsystem.adaptive.CenteredContent
import com.infranova.one.core.designsystem.components.button.AppButton
import com.infranova.one.core.designsystem.components.button.AppTextButton
import com.infranova.one.core.designsystem.components.image.AppImage
import com.infranova.one.core.designsystem.components.layout.AppScaffold
import com.infranova.one.core.designsystem.components.text.AppBodyText
import com.infranova.one.core.designsystem.components.text.AppHeadline
import com.infranova.one.core.designsystem.resources.logo
import com.infranova.one.core.designsystem.theme.AppTheme
import com.infranova.one.core.localization.resources.Res
import com.infranova.one.core.localization.resources.action_get_started
import com.infranova.one.core.localization.resources.action_next
import com.infranova.one.core.localization.resources.action_skip
import com.infranova.one.core.localization.resources.onboarding_body_1
import com.infranova.one.core.localization.resources.onboarding_body_2
import com.infranova.one.core.localization.resources.onboarding_title_1
import com.infranova.one.core.localization.resources.onboarding_title_2
import com.infranova.one.core.ui.util.ObserveAsEvents
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import com.infranova.one.core.designsystem.resources.Res as Drawables

@Composable
fun OnboardingScreen(
    onFinished: () -> Unit,
    viewModel: OnboardingViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ObserveAsEvents(viewModel.effects) { effect ->
        when (effect) {
            OnboardingEffect.Finished -> onFinished()
        }
    }
    OnboardingContent(state, viewModel::onEvent)
}

@Composable
internal fun OnboardingContent(
    state: OnboardingState,
    onEvent: (OnboardingEvent) -> Unit,
) {
    val title = if (state.page == 0) Res.string.onboarding_title_1 else Res.string.onboarding_title_2
    val body = if (state.page == 0) Res.string.onboarding_body_1 else Res.string.onboarding_body_2
    AppScaffold {
        CenteredContent {
            Column(
                modifier = Modifier.fillMaxSize().padding(AppTheme.spacing.xl),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.lg, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                AppImage(Drawables.drawable.logo, null, Modifier.size(AppTheme.spacing.xxl * 4))
                AppHeadline(stringResource(title), textAlign = TextAlign.Center)
                AppBodyText(stringResource(body), textAlign = TextAlign.Center)
                AppButton(
                    text =
                        stringResource(
                            if (state.isLastPage) Res.string.action_get_started else Res.string.action_next,
                        ),
                    onClick = { onEvent(OnboardingEvent.Next) },
                    modifier = Modifier.fillMaxWidth(),
                )
                if (!state.isLastPage) {
                    AppTextButton(stringResource(Res.string.action_skip), { onEvent(OnboardingEvent.Skip) })
                }
            }
        }
    }
}
