package com.infranova.one.core.model

import kotlinx.coroutines.flow.Flow

data class Session(
    val user: User,
)

/**
 * Session access for features that must not depend on `feature:auth`.
 * Implemented by the auth feature's repository.
 */
interface SessionProvider {
    fun observeSession(): Flow<Session?>

    suspend fun logout()
}
