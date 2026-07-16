package com.fd.producer.onboarding.data.response

import com.squareup.moshi.Json

data class CustomerPropertiesResponse(
    @Json(name = "GoogleAPI") val googleApi: String? = null,
    @Json(name = "SupportEmail") val supportEmail: String? = null,
    @Json(name = "ApiTimeout") val apiTimeout: String? = null,
    @Json(name = "GpsThreshold") val gpsThreshold: String? = null,
    @Json(name = "Bandwidth_Benchmark") val bandwidthBenchmark: String? = null,
    @Json(name = "ElevatorLat") val elevatorLat: String? = null,
    @Json(name = "ElevatorLong") val elevatorLong: String? = null,
    @Json(name = "BusinessLat") val businessLat: String? = null,
    @Json(name = "BusinessLong") val businessLong: String? = null,
)
