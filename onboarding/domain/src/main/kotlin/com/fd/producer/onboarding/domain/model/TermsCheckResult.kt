package com.fd.producer.onboarding.domain.model

/**
 * T&C check result: 0 up to date, 1 download new text, 2 must accept.
 */
data class TermsCheckResult(
    val statusCode: Int,
    val raw: String,
)
