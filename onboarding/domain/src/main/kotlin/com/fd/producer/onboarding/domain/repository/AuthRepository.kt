package com.fd.producer.onboarding.domain.repository

import com.fd.producer.onboarding.domain.model.CustomerProperties
import com.fd.producer.onboarding.domain.model.DeviceValidation
import com.fd.producer.onboarding.domain.model.LoginSession
import com.fd.producer.onboarding.domain.model.OtpResult
import com.fd.producer.onboarding.domain.model.PhoneResult
import com.fd.producer.onboarding.domain.model.TermsCheckResult
import com.fd.producer.onboarding.domain.params.LoginParams
import com.fd.producer.onboarding.domain.params.LogoutParams
import com.fd.producer.onboarding.domain.params.RegisterDeviceParams
import com.fd.producer.onboarding.domain.params.TermsParams
import com.fd.producer.onboarding.domain.params.ValidateDeviceParams

/**
 * Domain contract for farmer authentication.
 *
 * Demo stubs: [requestOtp], [verifyOtp]
 * Live API surface: remaining methods (wired; call from UI once stubs are removed)
 */
interface AuthRepository {

    suspend fun isSessionValid(): Boolean

    /** Demo / placeholder phone verification. */
    suspend fun requestOtp(phoneNumber: String): PhoneResult

    /** Demo / placeholder OTC verification. */
    suspend fun verifyOtp(
        phoneNumber: String,
        otp: String,
    ): OtpResult

    suspend fun resolveDeploymentUrl(
        appVersion: String,
        environment: String,
    ): String

    suspend fun generateOtc(phoneNumber: String): PhoneResult

    suspend fun login(params: LoginParams): LoginSession

    suspend fun refreshToken(refreshToken: String): LoginSession

    suspend fun getCustomerProperties(
        customerId: String,
        accessToken: String,
    ): CustomerProperties

    suspend fun registerDevice(params: RegisterDeviceParams): Boolean

    suspend fun validateDevice(params: ValidateDeviceParams): DeviceValidation

    suspend fun checkTermsCurrent(params: TermsParams): TermsCheckResult

    suspend fun acceptTerms(params: TermsParams): Boolean

    suspend fun logout(params: LogoutParams): Boolean

    suspend fun getDeviceId(): String

    suspend fun clearSession()
}
