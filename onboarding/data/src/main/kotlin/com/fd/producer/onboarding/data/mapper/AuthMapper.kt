package com.fd.producer.onboarding.data.mapper

import com.fd.producer.onboarding.data.response.CustomerPropertiesResponse
import com.fd.producer.onboarding.data.response.LoginResponse
import com.fd.producer.onboarding.data.response.ValidateDeviceResponse
import com.fd.producer.onboarding.domain.model.CustomerProperties
import com.fd.producer.onboarding.domain.model.DeviceValidation
import com.fd.producer.onboarding.domain.model.LoginSession
import com.fd.producer.onboarding.domain.model.LoginStatus
import com.fd.producer.onboarding.domain.model.TermsCheckResult

internal fun LoginResponse.toDomain(): LoginSession =
    LoginSession(
        accessToken = accessToken.orEmpty(),
        refreshToken = refreshToken.orEmpty(),
        expiresIn = expiresIn.orEmpty(),
        customerId = customerId.orEmpty(),
        firstName = firstName.orEmpty(),
        lastName = lastName.orEmpty(),
        mobile = mobile.orEmpty(),
        status = LoginStatus.fromRaw(status),
        googleApiKey = googleApi.orEmpty(),
    )

internal fun CustomerPropertiesResponse.toDomain(): CustomerProperties =
    CustomerProperties(
        googleApiKey = googleApi.orEmpty(),
        supportEmail = supportEmail.orEmpty(),
        apiTimeout = apiTimeout.orEmpty(),
        gpsThreshold = gpsThreshold.orEmpty(),
        bandwidthBenchmark = bandwidthBenchmark.orEmpty(),
        elevatorLat = elevatorLat.orEmpty(),
        elevatorLong = elevatorLong.orEmpty(),
    )

internal fun ValidateDeviceResponse.toDomain(): DeviceValidation =
    DeviceValidation(
        status = status.orEmpty(),
        googleApiKey = googleApi.orEmpty(),
        elevatorLat = elevatorLat.orEmpty(),
        elevatorLong = elevatorLong.orEmpty(),
        apiTimeout = apiTimeout.orEmpty(),
    )

internal fun String.toTermsCheckResult(): TermsCheckResult {
    val trimmed = trim()
    val code = trimmed.toIntOrNull() ?: 0
    return TermsCheckResult(statusCode = code, raw = trimmed)
}
