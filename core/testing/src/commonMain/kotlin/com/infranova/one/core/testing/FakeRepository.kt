package com.infranova.one.core.testing

import com.infranova.one.core.model.Session
import com.infranova.one.core.model.SessionProvider
import com.infranova.one.core.model.User
import kotlinx.coroutines.flow.MutableStateFlow

val testUser = User(id = "1", name = "Test User", email = "test@example.com")

class FakeSessionProvider(
    initial: Session? = Session(testUser),
) : SessionProvider {
    val session = MutableStateFlow(initial)

    override fun observeSession() = session

    override suspend fun logout() {
        session.value = null
    }
}
