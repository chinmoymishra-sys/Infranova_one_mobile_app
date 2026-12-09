package com.infranova.one.shared

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.infranova.one.core.designsystem.components.layout.AppScaffold
import com.infranova.one.core.designsystem.components.state.EmptyState
import com.infranova.one.core.designsystem.theme.AppTheme
import com.infranova.one.core.localization.ProvideAppLanguage
import com.infranova.one.core.localization.resources.Res
import com.infranova.one.core.localization.resources.force_update_body
import com.infranova.one.core.localization.resources.force_update_title
import com.infranova.one.core.localization.resources.maintenance_body
import com.infranova.one.core.localization.resources.maintenance_title
import com.infranova.one.shared.navigation.AppNavGraph
import com.infranova.one.shared.navigation.NavigationEffects
import com.infranova.one.shared.state.AppViewModel
import com.infranova.one.shared.state.Gate
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

/** Root composable shared by every platform. [initKoin][com.infranova.one.shared.di.initKoin] must run first. */
@Composable
fun App(viewModel: AppViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    // Wait for stored preferences so the wrong theme or language never flashes.
    val current = state ?: return

    // Hoisted above the language key so the back stack survives a language switch.
    val navController = rememberNavController()

    ProvideAppLanguage(current.language) {
        AppTheme(themeMode = current.themeMode, dynamicColor = current.dynamicColor) {
            when (current.gate) {
                Gate.NONE -> {
                    AppNavGraph(navController)
                }

                Gate.FORCE_UPDATE -> {
                    AppScaffold {
                        EmptyState(
                            stringResource(Res.string.force_update_title),
                            message = stringResource(Res.string.force_update_body),
                        )
                    }
                }

                Gate.MAINTENANCE -> {
                    AppScaffold {
                        EmptyState(
                            stringResource(Res.string.maintenance_title),
                            message = stringResource(Res.string.maintenance_body),
                        )
                    }
                }
            }
        }
    }
    if (current.gate == Gate.NONE) NavigationEffects(navController, signedIn = current.signedIn)
}
