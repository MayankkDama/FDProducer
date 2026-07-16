package com.fd.producer.onboarding.domain.params

/**
 * Input parameters for OTP verification.
 */
data class OtpParams(
    val phoneNumber: String,
    val otp: String,
)
