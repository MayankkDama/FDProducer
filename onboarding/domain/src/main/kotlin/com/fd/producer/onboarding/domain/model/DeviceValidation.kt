package com.fd.producer.onboarding.domain.model

data class DeviceValidation(
    val status: String,
    val googleApiKey: String,
    val elevatorLat: String,
    val elevatorLong: String,
    val apiTimeout: String,
)
