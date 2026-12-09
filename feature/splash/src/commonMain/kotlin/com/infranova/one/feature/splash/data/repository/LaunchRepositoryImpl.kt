package com.infranova.one.feature.splash.data.repository

import com.infranova.one.core.datastore.AppPreferences
import com.infranova.one.core.model.SessionProvider
import com.infranova.one.feature.splash.domain.repository.LaunchRepository
import kotlinx.coroutines.flow.first

class LaunchRepositoryImpl(
    private val preferences: AppPreferences,
    private val sessionProvider: SessionProvider,
) : LaunchRepository {
    override suspend fun isOnboardingDone() = preferences.preferences.first().onboardingDone

    override suspend fun isSignedIn() = sessionProvider.observeSession().first() != null
}
