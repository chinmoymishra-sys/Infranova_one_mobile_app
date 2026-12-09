package com.infranova.one.core.network

import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import com.infranova.one.core.common.result.ErrorMapper
import io.ktor.client.call.body
import io.ktor.client.network.sockets.ConnectTimeoutException
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess
import io.ktor.serialization.ContentConvertException
import kotlinx.coroutines.CancellationException
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException

/** Turns every transport or parsing failure into a typed [DataError]. */
suspend inline fun <reified T> safeCall(execute: () -> HttpResponse): AppResult<T, DataError.Network> =
    try {
        val response = execute()
        if (response.status.isSuccess()) {
            AppResult.Success(response.body<T>())
        } else {
            AppResult.Failure(ErrorMapper.fromHttpStatus(response.status.value))
        }
    } catch (e: Exception) {
        AppResult.Failure(e.toNetworkError())
    }

@PublishedApi
internal fun Exception.toNetworkError(): DataError.Network =
    when (this) {
        is CancellationException -> throw this

        is HttpRequestTimeoutException,
        is ConnectTimeoutException,
        is SocketTimeoutException,
        -> DataError.Network.TIMEOUT

        is ContentConvertException, is SerializationException -> DataError.Network.SERIALIZATION

        is IOException -> DataError.Network.NO_INTERNET

        else -> DataError.Network.UNKNOWN
    }
