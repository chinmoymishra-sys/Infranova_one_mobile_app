package com.infranova.one.feature.profile.domain.usecase

import com.infranova.one.core.model.SessionProvider
import com.infranova.one.core.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Only the signed-in user's own profile is available until a profile API exists. */
class ObserveProfileUseCase(
    private val sessionProvider: SessionProvider,
) {
    operator fun invoke(userId: String): Flow<User?> =
        sessionProvider.observeSession().map { session -> session?.user?.takeIf { it.id == userId } }
}
