package com.infranova.one.feature.splash.domain.repository

interface LaunchRepository {
    suspend fun isOnboardingDone(): Boolean

    suspend fun isSignedIn(): Boolean
}
