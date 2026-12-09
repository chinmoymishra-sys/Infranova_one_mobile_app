package com.infranova.one.feature.onboarding.data.repository

import com.infranova.one.core.datastore.AppPreferences
import com.infranova.one.feature.onboarding.domain.repository.OnboardingRepository

class OnboardingRepositoryImpl(
    private val preferences: AppPreferences,
) : OnboardingRepository {
    override suspend fun complete() = preferences.setOnboardingDone(true)
}
