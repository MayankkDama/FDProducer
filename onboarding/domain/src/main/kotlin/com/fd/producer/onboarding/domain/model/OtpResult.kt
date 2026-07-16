package com.fd.producer.onboarding.domain.model

/**
 * Result of OTP verification attempt.
 */
sealed interface OtpResult {

    data class Success(
        val token: String,
    ) : OtpResult

    data class Error(
        val message: String,
    ) : OtpResult
}
