package com.infranova.one.core.config

class FeatureFlags(
    private val remoteConfig: RemoteConfig,
) {
    val forceUpdate: Boolean get() = remoteConfig.getBoolean("force_update", false)
    val maintenanceMode: Boolean get() = remoteConfig.getBoolean("maintenance_mode", false)
}
