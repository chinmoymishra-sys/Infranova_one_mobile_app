package com.infranova.one.core.analytics

import com.infranova.one.core.common.logger.AppLogger

/** Features depend on this interface only, so the vendor can be swapped freely. */
interface Analytics {
    fun track(event: AnalyticsEvent)

    fun setUserId(id: String?)
}

class LogAnalytics : Analytics {
    override fun track(event: AnalyticsEvent) = AppLogger.d("analytics: ${event.name} ${event.params}")

    override fun setUserId(id: String?) = AppLogger.d("analytics: user ${if (id == null) "cleared" else "set"}")
}
