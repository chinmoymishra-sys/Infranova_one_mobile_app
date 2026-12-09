package com.infranova.one.feature.home.domain.usecase

import com.infranova.one.feature.home.domain.repository.FeedRepository

class GetFeedPageUseCase(
    private val repository: FeedRepository,
) {
    suspend operator fun invoke(page: Int) = repository.page(page)
}
