package com.infranova.one.feature.splash.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.infranova.one.core.designsystem.components.feedback.LoadingIndicator
import com.infranova.one.core.designsystem.components.image.AppImage
import com.infranova.one.core.designsystem.components.layout.AppScaffold
import com.infranova.one.core.designsystem.resources.Res
import com.infranova.one.core.designsystem.resources.logo
import com.infranova.one.core.designsystem.theme.AppTheme
import com.infranova.one.feature.splash.domain.model.StartDestination
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SplashScreen(
    onResolved: (StartDestination) -> Unit,
    viewModel: SplashViewModel = koinViewModel(),
) {
    val destination by viewModel.destination.collectAsStateWithLifecycle()
    LaunchedEffect(destination) { destination?.let(onResolved) }
    AppScaffold {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.xl, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AppImage(Res.drawable.logo, contentDescription = null, modifier = Modifier.size(AppTheme.spacing.xxl * 3))
            LoadingIndicator()
        }
    }
}
