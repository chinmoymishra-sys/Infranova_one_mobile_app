package com.infranova.one.feature.onboarding.domain.repository

interface OnboardingRepository {
    suspend fun complete()
}
