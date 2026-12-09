@file:OptIn(ExperimentalCoroutinesApi::class)

package com.infranova.one.shared

import com.infranova.one.core.datastore.AppPreferences
import com.infranova.one.core.model.SessionProvider
import com.infranova.one.core.network.interceptor.AuthTokenStore
import com.infranova.one.feature.auth.domain.model.Credentials
import com.infranova.one.feature.auth.domain.usecase.LoginUseCase
import com.infranova.one.feature.auth.presentation.login.LoginViewModel
import com.infranova.one.feature.auth.presentation.register.RegisterViewModel
import com.infranova.one.feature.home.presentation.HomeViewModel
import com.infranova.one.feature.onboarding.presentation.OnboardingViewModel
import com.infranova.one.feature.profile.presentation.ProfileViewModel
import com.infranova.one.feature.settings.presentation.SettingsViewModel
import com.infranova.one.feature.splash.presentation.SplashViewModel
import com.infranova.one.shared.di.appModules
import com.infranova.one.shared.state.AppViewModel
import io.ktor.client.HttpClient
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.koin.core.parameter.parametersOf
import org.koin.dsl.koinApplication
import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

/** Resolves the real DI graph and runs a sign-in / sign-out round trip on real desktop storage. */
class AppGraphTest {
    @Test
    fun graphResolvesAndSessionRoundTripWorks() =
        runBlocking {
            val originalHome = System.getProperty("user.home")
            val tempHome = Files.createTempDirectory("infranova-test").toFile()
            System.setProperty("user.home", tempHome.absolutePath)
            val app = koinApplication { modules(appModules()) }
            try {
                val koin = app.koin
                koin.get<HttpClient>()
                koin.get<AppViewModel>()
                koin.get<SplashViewModel>()
                koin.get<OnboardingViewModel>()
                koin.get<LoginViewModel>()
                koin.get<RegisterViewModel>()
                koin.get<HomeViewModel>()
                koin.get<ProfileViewModel> { parametersOf("1") }
                koin.get<SettingsViewModel>()

                val preferences = koin.get<AppPreferences>()
                preferences.setLanguageTag("hi")
                assertEquals("hi", preferences.preferences.first().languageTag)

                val sessions = koin.get<SessionProvider>()
                assertNull(sessions.observeSession().first())
                koin.get<LoginUseCase>()(Credentials("test@example.com", "secret123"))
                assertEquals(
                    "test@example.com",
                    sessions
                        .observeSession()
                        .first()
                        ?.user
                        ?.email,
                )
                assertNotNull(koin.get<AuthTokenStore>().tokens())

                sessions.logout()
                assertNull(sessions.observeSession().first())
                assertNull(koin.get<AuthTokenStore>().tokens())
            } finally {
                app.close()
                System.setProperty("user.home", originalHome)
                tempHome.deleteRecursively()
            }
        }
}
