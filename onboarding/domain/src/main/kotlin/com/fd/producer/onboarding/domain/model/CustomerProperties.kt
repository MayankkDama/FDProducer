package com.fd.producer.onboarding.domain.model

data class CustomerProperties(
    val googleApiKey: String,
    val supportEmail: String,
    val apiTimeout: String,
    val gpsThreshold: String,
    val bandwidthBenchmark: String,
    val elevatorLat: String,
    val elevatorLong: String,
)
