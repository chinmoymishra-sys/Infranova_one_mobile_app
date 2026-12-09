package com.infranova.one.feature.profile.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.infranova.one.core.navigation.Navigator
import com.infranova.one.core.navigation.ProfileRoute
import com.infranova.one.feature.profile.presentation.ProfileScreen

fun NavGraphBuilder.profileGraph(navigator: Navigator) {
    composable<ProfileRoute> { entry ->
        ProfileScreen(userId = entry.toRoute<ProfileRoute>().userId, onBack = navigator::back)
    }
}
