package com.infranova.one.feature.home.data.repository

import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import com.infranova.one.core.model.Page
import com.infranova.one.feature.home.domain.model.FeedItem
import com.infranova.one.feature.home.domain.repository.FeedRepository

private const val PAGE_SIZE = 20
private const val LAST_PAGE = 3

/** Placeholder data that demonstrates pagination. Replace with a real remote source. */
class SampleFeedRepository : FeedRepository {
    override suspend fun page(page: Int): AppResult<Page<FeedItem>, DataError> {
        val items =
            List(PAGE_SIZE) { index ->
                val id = (page - 1) * PAGE_SIZE + index + 1
                FeedItem(id = id, notificationCount = id)
            }
        return AppResult.Success(Page(items = items, page = page, hasMore = page < LAST_PAGE))
    }
}
