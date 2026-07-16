package com.fd.producer.onboarding.domain.model

/**
 * Result of phone number verification / OTP request.
 */
sealed interface PhoneResult {

    data object Success : PhoneResult

    data class Error(
        val message: String,
    ) : PhoneResult
}
