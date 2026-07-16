package com.fd.producer.onboarding.domain.params

data class LoginParams(
    val phoneNumber: String,
    val otp: String,
    val fcmToken: String = "",
)

data class RegisterDeviceParams(
    val userId: String,
    val fcmToken: String,
    val deviceModel: String,
    val deviceOs: String,
    val accessToken: String,
)

data class ValidateDeviceParams(
    val customerId: String,
    val accessToken: String,
)

data class TermsParams(
    val userId: String,
    val version: String,
    val accessToken: String,
)

data class LogoutParams(
    val userId: String,
    val accessToken: String,
)
