package com.infranova.one.feature.auth.data.local

import com.infranova.one.core.database.UserCache
import com.infranova.one.core.model.Session
import com.infranova.one.core.model.User
import com.infranova.one.core.network.dto.TokenDto
import com.infranova.one.core.network.interceptor.AuthTokenStore
import com.infranova.one.core.security.SecureStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

private const val ACCESS_KEY = "access_token"
private const val REFRESH_KEY = "refresh_token"

/** Tokens go to secure storage; the user profile goes to the local cache. */
class SessionLocalDataSource(
    private val secureStorage: SecureStorage,
    private val userCache: UserCache,
) : AuthTokenStore {
    private val session = MutableStateFlow<Session?>(null)
    private val loadMutex = Mutex()
    private var loaded = false

    fun observe(): Flow<Session?> =
        flow {
            load()
            emitAll(session)
        }

    private suspend fun load() =
        loadMutex.withLock {
            if (loaded) return@withLock
            val user = if (tokens() != null) userCache.get() else null
            session.value = user?.let(::Session)
            loaded = true
        }

    suspend fun start(
        user: User,
        tokens: TokenDto,
    ) = loadMutex.withLock {
        save(tokens)
        userCache.save(user)
        session.value = Session(user)
        loaded = true
    }

    override suspend fun tokens(): TokenDto? {
        val access = secureStorage.get(ACCESS_KEY) ?: return null
        val refresh = secureStorage.get(REFRESH_KEY) ?: return null
        return TokenDto(access, refresh)
    }

    override suspend fun save(tokens: TokenDto) {
        secureStorage.put(ACCESS_KEY, tokens.accessToken)
        secureStorage.put(REFRESH_KEY, tokens.refreshToken)
    }

    override suspend fun clear() {
        secureStorage.remove(ACCESS_KEY)
        secureStorage.remove(REFRESH_KEY)
        userCache.clear()
        session.value = null
    }
}
