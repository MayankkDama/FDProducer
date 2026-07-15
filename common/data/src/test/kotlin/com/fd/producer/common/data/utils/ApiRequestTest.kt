package com.fd.producer.common.data.utils

import com.fd.producer.common.utils.RemoteExceptions
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody
import okhttp3.ResponseBody.Companion.toResponseBody
import okio.BufferedSource
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class ApiRequestTest {

    // ==================== SUCCESS TESTS ====================

    @Test
    fun `apiRequest returns successful result`() = runTest {
        val result = apiRequest { "Success" }

        assertEquals("Success", result)
    }

    // ==================== HTTP ERROR TESTS ====================
    @Test
    fun `apiRequest maps HttpException err field to ApiError message`() = runTest {
        val errorBody = """{"err":"Bad request"}""".toResponseBody("application/json".toMediaType())
        val exception = HttpException(Response.error<String>(400, errorBody))

        val actual = assertFailsWith<RemoteExceptions.ApiError> {
            apiRequest<String> { throw exception }
        }

        assertEquals("Bad request", actual.message)
        assertTrue(actual.cause is HttpException)
    }

    @Test
    fun `apiRequest uses message field when err field is missing`() = runTest {
        val errorBody =
            """{"message":"Other error"}""".toResponseBody("application/json".toMediaType())
        val response = Response.error<String>(400, errorBody)
        val exception = HttpException(response)

        val actual = assertFailsWith<RemoteExceptions.ApiError> {
            apiRequest<String> { throw exception }
        }

        assertEquals("Other error", actual.message)
    }

    @Test
    fun `apiRequest falls back to response message when error body is blank`() = runTest {
        val response = Response.error<String>(
            500,
            "".toResponseBody("application/json".toMediaType()),
        )
        val exception = HttpException(response)

        val actual = assertFailsWith<RemoteExceptions.ApiError> {
            apiRequest<String> { throw exception }
        }

        assertEquals(response.message(), actual.message)
    }

    @Test
    fun `apiRequest falls back to response message when error body is malformed`() = runTest {
        val response = Response.error<String>(
            400,
            "{invalid json}".toResponseBody("application/json".toMediaType()),
        )
        val exception = HttpException(response)

        val actual = assertFailsWith<RemoteExceptions.ApiError> {
            apiRequest<String> { throw exception }
        }

        assertEquals(response.message(), actual.message)
    }

    @Test
    fun `apiRequest falls back to response message when reading error body fails`() = runTest {
        val throwingErrorBody = object : ResponseBody() {
            override fun contentType() = "application/json".toMediaType()

            override fun contentLength() = 0L

            override fun source(): BufferedSource {
                error("Cannot read body")
            }
        }
        val response = Response.error<String>(500, throwingErrorBody)
        val exception = HttpException(response)

        val actual = assertFailsWith<RemoteExceptions.ApiError> {
            apiRequest<String> { throw exception }
        }

        assertEquals(response.message(), actual.message)
    }

    // ==================== NETWORK ERROR TESTS ====================

    @Test
    fun `apiRequest maps UnknownHostException to NoInternet`() = runTest {
        val actual = assertFailsWith<RemoteExceptions.NoInternet> {
            apiRequest<String> { throw UnknownHostException("No internet") }
        }

        assertEquals(
            "Looks like you are not connected to the network. Please check your internet connection!",
            actual.message,
        )
        assertTrue(actual.cause is UnknownHostException)
    }

    @Test
    fun `apiRequest maps SocketTimeoutException to NoInternet`() = runTest {
        val actual = assertFailsWith<RemoteExceptions.NoInternet> {
            apiRequest<String> { throw SocketTimeoutException("Timed out") }
        }

        assertEquals(
            "Looks like you are not connected to the network. Please check your internet connection!",
            actual.message,
        )
        assertTrue(actual.cause is SocketTimeoutException)
    }

    // ==================== GENERIC ERROR TESTS ====================

    @Test
    fun `apiRequest uses localized message for generic exceptions`() = runTest {
        val actual = assertFailsWith<RemoteExceptions.ApiError> {
            apiRequest<String> { throw IllegalArgumentException("Invalid parameter") }
        }

        assertEquals("Invalid parameter", actual.message)
        assertTrue(actual.cause is IllegalArgumentException)
    }

    @Test
    fun `apiRequest falls back to unknown error when generic message is null`() = runTest {
        val actual = assertFailsWith<RemoteExceptions.ApiError> {
            apiRequest<String> { throw NullMessageException() }
        }

        assertEquals("Unknown error", actual.message)
        assertTrue(actual.cause is NullMessageException)
    }

    @Test
    fun `apiRequest rethrows cancellation exceptions`() = runTest {
        val actual = assertFailsWith<CancellationException> {
            apiRequest<String> { throw CancellationException("cancelled") }
        }

        assertEquals("cancelled", actual.message)
    }

    private class NullMessageException : Exception()
}
