package com.infranova.one.core.common.result

/** Maps HTTP status codes to domain-friendly errors. */
object ErrorMapper {
    fun fromHttpStatus(status: Int): DataError.Network =
        when (status) {
            401 -> DataError.Network.UNAUTHORIZED
            403 -> DataError.Network.FORBIDDEN
            404 -> DataError.Network.NOT_FOUND
            408 -> DataError.Network.TIMEOUT
            in 500..599 -> DataError.Network.SERVER
            else -> DataError.Network.UNKNOWN
        }
}
