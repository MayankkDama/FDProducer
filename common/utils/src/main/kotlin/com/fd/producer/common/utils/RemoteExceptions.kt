package com.fd.producer.common.utils

/**
 * Sealed hierarchy for API/network errors.
 * [NoInternet]: connectivity issues. [ApiError]: HTTP or other API errors.
 */
sealed class RemoteExceptions(
    cause: Throwable?,
) : Exception(cause) {

    data class NoInternet(
        override val message: String = "",
        override val cause: Throwable? = null,
    ) : RemoteExceptions(cause)

    data class ApiError(
        override val message: String = "",
        override val cause: Throwable? = null,
    ) : RemoteExceptions(cause)
}
