package com.fd.producer.onboarding.data.response

import com.squareup.moshi.Json

data class ValidateDeviceResponse(
    @Json(name = "Status") val status: String? = null,
    @Json(name = "GoogleAPI") val googleApi: String? = null,
    @Json(name = "ElevatorLat") val elevatorLat: String? = null,
    @Json(name = "ElevatorLong") val elevatorLong: String? = null,
    @Json(name = "ApiTimeout") val apiTimeout: String? = null,
)
