package com.infranova.one.feature.home.di

import com.infranova.one.feature.home.data.repository.SampleFeedRepository
import com.infranova.one.feature.home.domain.repository.FeedRepository
import com.infranova.one.feature.home.domain.usecase.GetFeedPageUseCase
import com.infranova.one.feature.home.presentation.HomeViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val homeModule =
    module {
        singleOf(::SampleFeedRepository) bind FeedRepository::class
        factoryOf(::GetFeedPageUseCase)
        viewModelOf(::HomeViewModel)
    }
