package com.infranova.one.core.config

/** Plug a provider (Firebase Remote Config, own API, ...) behind this interface. */
interface RemoteConfig {
    suspend fun refresh()

    fun getBoolean(
        key: String,
        default: Boolean,
    ): Boolean

    fun getString(
        key: String,
        default: String,
    ): String
}

/** Default implementation: always returns the local defaults. */
class LocalRemoteConfig : RemoteConfig {
    override suspend fun refresh() = Unit

    override fun getBoolean(
        key: String,
        default: Boolean,
    ) = default

    override fun getString(
        key: String,
        default: String,
    ) = default
}
