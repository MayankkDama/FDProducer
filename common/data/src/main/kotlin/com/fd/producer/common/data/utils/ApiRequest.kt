package com.fd.producer.common.data.utils

import com.fd.producer.common.utils.RemoteExceptions
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

/**
 * Executes a suspend API call and maps failures to [RemoteExceptions].
 * On success returns the result; on failure rethrows [RemoteExceptions.ApiError] or
 * [RemoteExceptions.NoInternet] (for network errors).
 *
 * @param T Result type of the API call
 * @param call Suspend block that performs the API request
 * @return Result of the call
 * @throws RemoteExceptions.ApiError On HTTP errors (parses "err" from JSON body when present)
 * @throws RemoteExceptions.NoInternet On network timeout or unknown host
 */
suspend fun <T> apiRequest(
    call: suspend () -> T,
): T {
    return runCatching { call() }
        .fold(
            onSuccess = { it },
            onFailure = { exception -> handleFailure(exception) },
        )
}

/**
 * Maps exceptions to [RemoteExceptions] and rethrows.
 * [HttpException]: parses error body for "err" field, else uses HTTP message.
 * [UnknownHostException], [SocketTimeoutException]: [RemoteExceptions.NoInternet].
 * Other: [RemoteExceptions.ApiError] with message.
 *
 * @param T Return type (never returned; function always throws)
 * @param exception The caught exception
 * @throws RemoteExceptions.ApiError For HTTP and other errors
 * @throws RemoteExceptions.NoInternet For network connectivity errors
 */
@Suppress("ThrowsCount", "NestedBlockDepth")
fun <T> handleFailure(exception: Throwable): T {
    if (exception is CancellationException) throw exception
    when (exception) {
        is HttpException -> {
            val response = exception.response()
            val fallbackMessage = response?.message().takeUnless { it.isNullOrBlank() } ?: "Unknown error"
            val errorMessage = response?.errorBody()?.let { errorBody ->
                val errorJsonString = runCatching { errorBody.string() }.getOrNull()
                if (errorJsonString.isNullOrBlank()) {
                    fallbackMessage
                } else {
                    parseHttpErrorMessage(
                        errorJsonString = errorJsonString,
                        fallbackMessage = fallbackMessage,
                    )
                }
            } ?: fallbackMessage

            throw RemoteExceptions.ApiError(
                message = errorMessage,
                cause = exception,
            )
        }

        is UnknownHostException, is SocketTimeoutException -> {
            throw RemoteExceptions.NoInternet(
                message = "Looks like you are not connected to the network. Please check your internet connection!",
                cause = exception,
            )
        }

        else -> throw RemoteExceptions.ApiError(
            message = exception.localizedMessage ?: "Unknown error",
            cause = exception,
        )
    }
}

private fun parseHttpErrorMessage(
    errorJsonString: String,
    fallbackMessage: String,
): String {
    return ERROR_FIELD_REGEX.find(errorJsonString)?.groupValues?.getOrNull(1)?.takeIf { it.isNotBlank() }
        ?: MESSAGE_FIELD_REGEX.find(errorJsonString)?.groupValues?.getOrNull(1)?.takeIf { it.isNotBlank() }
        ?: fallbackMessage
}

private val ERROR_FIELD_REGEX = Regex(""""err"\s*:\s*"([^"]+)"""")
private val MESSAGE_FIELD_REGEX = Regex(""""message"\s*:\s*"([^"]+)"""")
