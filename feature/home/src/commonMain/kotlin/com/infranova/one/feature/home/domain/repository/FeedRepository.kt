package com.infranova.one.feature.home.domain.repository

import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import com.infranova.one.core.model.Page
import com.infranova.one.feature.home.domain.model.FeedItem

interface FeedRepository {
    suspend fun page(page: Int): AppResult<Page<FeedItem>, DataError>
}
