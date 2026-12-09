package com.infranova.one.feature.auth.di

import com.infranova.one.core.config.AppConfig
import com.infranova.one.core.model.SessionProvider
import com.infranova.one.core.network.interceptor.AuthTokenStore
import com.infranova.one.feature.auth.data.local.SessionLocalDataSource
import com.infranova.one.feature.auth.data.remote.AuthApi
import com.infranova.one.feature.auth.data.remote.FakeAuthApi
import com.infranova.one.feature.auth.data.remote.KtorAuthApi
import com.infranova.one.feature.auth.data.repository.AuthRepositoryImpl
import com.infranova.one.feature.auth.domain.repository.AuthRepository
import com.infranova.one.feature.auth.domain.usecase.LoginUseCase
import com.infranova.one.feature.auth.domain.usecase.LogoutUseCase
import com.infranova.one.feature.auth.domain.usecase.ObserveSessionUseCase
import com.infranova.one.feature.auth.domain.usecase.RegisterUseCase
import com.infranova.one.feature.auth.presentation.login.LoginViewModel
import com.infranova.one.feature.auth.presentation.register.RegisterViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.binds
import org.koin.dsl.module

val authModule =
    module {
        singleOf(::SessionLocalDataSource) bind AuthTokenStore::class
        single<AuthApi> { if (get<AppConfig>().useFakeBackend) FakeAuthApi() else KtorAuthApi(get()) }
        single { AuthRepositoryImpl(get(), get(), get()) } binds arrayOf(AuthRepository::class, SessionProvider::class)
        factoryOf(::LoginUseCase)
        factoryOf(::RegisterUseCase)
        factoryOf(::LogoutUseCase)
        factoryOf(::ObserveSessionUseCase)
        viewModelOf(::LoginViewModel)
        viewModelOf(::RegisterViewModel)
    }
