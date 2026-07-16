package com.fd.producer.onboarding.domain.model

/**
 * Domain entity for a successful (or status-bearing) ScoularLogin response.
 */
data class LoginSession(
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: String,
    val customerId: String,
    val firstName: String,
    val lastName: String,
    val mobile: String,
    val status: LoginStatus,
    val googleApiKey: String = "",
)
