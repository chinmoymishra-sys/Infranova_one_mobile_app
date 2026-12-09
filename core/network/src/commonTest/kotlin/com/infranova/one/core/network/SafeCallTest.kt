package com.infranova.one.core.network

import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlinx.io.IOException
import kotlin.test.Test
import kotlin.test.assertEquals

class SafeCallTest {
    private val jsonHeaders = headersOf(HttpHeaders.ContentType, "application/json")

    private fun client(engine: MockEngine) = HttpClient(engine) { install(ContentNegotiation) { json(NetworkJson) } }

    @Test
    fun mapsServerErrorStatus() =
        runTest {
            val client = client(MockEngine { respond("", HttpStatusCode.InternalServerError) })
            val result = safeCall<Map<String, String>> { client.get("https://test.invalid/") }
            assertEquals(AppResult.Failure(DataError.Network.SERVER), result)
        }

    @Test
    fun mapsBadPayloadToSerializationError() =
        runTest {
            val client = client(MockEngine { respond("not json", HttpStatusCode.OK, jsonHeaders) })
            val result = safeCall<Map<String, String>> { client.get("https://test.invalid/") }
            assertEquals(AppResult.Failure(DataError.Network.SERIALIZATION), result)
        }

    @Test
    fun mapsIoFailureToNoInternet() =
        runTest {
            val client = client(MockEngine { throw IOException("offline") })
            val result = safeCall<Map<String, String>> { client.get("https://test.invalid/") }
            assertEquals(AppResult.Failure(DataError.Network.NO_INTERNET), result)
        }

    @Test
    fun returnsParsedBody() =
        runTest {
            val client = client(MockEngine { respond("""{"a":"b"}""", HttpStatusCode.OK, jsonHeaders) })
            val result = safeCall<Map<String, String>> { client.get("https://test.invalid/") }
            assertEquals(AppResult.Success(mapOf("a" to "b")), result)
        }
}
