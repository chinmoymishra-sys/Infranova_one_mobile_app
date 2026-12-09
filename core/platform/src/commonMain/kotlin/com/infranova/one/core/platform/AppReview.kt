package com.infranova.one.core.platform

/** Stub. Plug in Play In-App Review / StoreKit when the app is in the stores. */
interface AppReview {
    fun requestReview()
}

class NoOpAppReview : AppReview {
    override fun requestReview() = Unit
}
