package com.infranova.one.core.ui.permission

enum class AppPermission { CAMERA, LOCATION, NOTIFICATIONS }

enum class PermissionStatus { GRANTED, DENIED, UNSUPPORTED }

/**
 * Runtime permissions need a platform UI host. Provide an implementation per platform
 * when the first feature needs a permission.
 */
interface PermissionHandler {
    suspend fun request(permission: AppPermission): PermissionStatus
}

class UnsupportedPermissionHandler : PermissionHandler {
    override suspend fun request(permission: AppPermission) = PermissionStatus.UNSUPPORTED
}
