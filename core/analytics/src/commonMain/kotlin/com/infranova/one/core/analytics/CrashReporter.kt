package com.infranova.one.core.analytics

import com.infranova.one.core.common.logger.AppLogger

interface CrashReporter {
    fun recordException(throwable: Throwable)

    fun log(message: String)
}

class LogCrashReporter : CrashReporter {
    override fun recordException(throwable: Throwable) = AppLogger.e("non-fatal", throwable)

    override fun log(message: String) = AppLogger.i(message)
}
