package com.fd.producer.onboarding.data.response

import com.squareup.moshi.Json

/**
 * OAuth login / refresh response from POST /api/ScoularLogin.
 */
data class LoginResponse(
    @Json(name = "access_token") val accessToken: String? = null,
    @Json(name = "refresh_token") val refreshToken: String? = null,
    @Json(name = "token_type") val tokenType: String? = null,
    @Json(name = "expires_in") val expiresIn: String? = null,
    @Json(name = "CustomerID") val customerId: String? = null,
    @Json(name = "FirstName") val firstName: String? = null,
    @Json(name = "LastName") val lastName: String? = null,
    @Json(name = "Mobile") val mobile: String? = null,
    @Json(name = "status") val status: String? = null,
    @Json(name = "GoogleAPI") val googleApi: String? = null,
    @Json(name = "Bandwidth_Benchmark") val bandwidthBenchmark: String? = null,
    @Json(name = "Bandwidth_Recurrsive_Call") val bandwidthRecursiveCall: String? = null,
    @Json(name = "LogFileExpiryDays") val logFileExpiryDays: String? = null,
    @Json(name = "error") val error: String? = null,
    @Json(name = "error_description") val errorDescription: String? = null,
)
