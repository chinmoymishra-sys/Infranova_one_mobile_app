package com.infranova.one.core.common.logger

import co.touchlab.kermit.Logger
import co.touchlab.kermit.Severity

/** One logger for all platforms. Never log tokens, passwords or personal data. */
object AppLogger {
    fun init(debug: Boolean) {
        Logger.setMinSeverity(if (debug) Severity.Verbose else Severity.Warn)
        Logger.setTag("InfranovaOne")
    }

    fun d(message: String) = Logger.d { message }

    fun i(message: String) = Logger.i { message }

    fun w(
        message: String,
        throwable: Throwable? = null,
    ) = Logger.w(throwable) { message }

    fun e(
        message: String,
        throwable: Throwable? = null,
    ) = Logger.e(throwable) { message }
}
