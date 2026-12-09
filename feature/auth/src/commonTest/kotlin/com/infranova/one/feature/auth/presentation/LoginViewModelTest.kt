package com.infranova.one.feature.auth.presentation

import app.cash.turbine.test
import com.infranova.one.core.analytics.LogAnalytics
import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import com.infranova.one.core.common.validation.Validators
import com.infranova.one.core.testing.MainDispatcherRule
import com.infranova.one.feature.auth.FakeAuthRepository
import com.infranova.one.feature.auth.domain.usecase.LoginUseCase
import com.infranova.one.feature.auth.presentation.login.LoginEffect
import com.infranova.one.feature.auth.presentation.login.LoginEvent
import com.infranova.one.feature.auth.presentation.login.LoginViewModel
import kotlinx.coroutines.test.runTest
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class LoginViewModelTest {
    private val mainDispatcher = MainDispatcherRule()
    private val repository = FakeAuthRepository()

    @BeforeTest
    fun setUp() = mainDispatcher.install()

    @AfterTest
    fun tearDown() = mainDispatcher.reset()

    private fun viewModel() =
        LoginViewModel(LoginUseCase(repository, Validators()), LogAnalytics()).apply {
            onEvent(LoginEvent.EmailChanged("test@example.com"))
            onEvent(LoginEvent.PasswordChanged("secret123"))
        }

    @Test
    fun successEmitsNavigationEffect() =
        runTest {
            val viewModel = viewModel()
            viewModel.effects.test {
                viewModel.onEvent(LoginEvent.Submit)
                assertEquals(LoginEffect.NavigateHome, awaitItem())
            }
            assertNull(viewModel.state.value.error)
            assertEquals("", viewModel.state.value.password)
        }

    @Test
    fun failureShowsAnErrorAndStopsLoading() =
        runTest {
            repository.result = AppResult.Failure(DataError.Network.UNAUTHORIZED)
            val viewModel = viewModel()
            viewModel.onEvent(LoginEvent.Submit)
            assertNotNull(viewModel.state.value.error)
            assertEquals(false, viewModel.state.value.isLoading)
        }
}
