package com.fd.producer.onboarding.data.repository

import com.fd.producer.common.data.utils.apiRequest
import com.fd.producer.common.utils.di.IoDispatcher
import com.fd.producer.onboarding.data.config.AuthConstants
import com.fd.producer.onboarding.data.mapper.toDomain
import com.fd.producer.onboarding.data.mapper.toTermsCheckResult
import com.fd.producer.onboarding.data.preference.DevicePreferences
import com.fd.producer.onboarding.data.preference.SessionPreferences
import com.fd.producer.onboarding.data.services.AuthApiService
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
import com.fd.producer.onboarding.domain.repository.AuthRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Auth repository: demo stubs for phone/OTP remain active.
 * Live API methods are fully wired for when ViewModel switches off stubs.
 */
class AuthRepositoryImpl @Inject constructor(
    private val authApiService: AuthApiService,
    private val sessionPreferences: SessionPreferences,
    private val devicePreferences: DevicePreferences,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : AuthRepository {

    override suspend fun isSessionValid(): Boolean = withContext(ioDispatcher) {
        sessionPreferences.hasSession()
    }

    override suspend fun requestOtp(phoneNumber: String): PhoneResult = withContext(ioDispatcher) {
        // DEMO stub — replace call site with generateOtc() when enabling live APIs.
        if (phoneNumber != VALID_PHONE_NUMBER) {
            return@withContext PhoneResult.Error(PHONE_NOT_FOUND_MESSAGE)
        }
        PhoneResult.Success
    }

    override suspend fun verifyOtp(
        phoneNumber: String,
        otp: String,
    ): OtpResult = withContext(ioDispatcher) {
        // DEMO stub — replace call site with login() when enabling live APIs.
        when {
            phoneNumber != VALID_PHONE_NUMBER -> OtpResult.Error(PHONE_NOT_FOUND_MESSAGE)
            otp != VALID_OTP -> OtpResult.Error(INVALID_OTP_MESSAGE)
            else -> {
                sessionPreferences.saveSession(
                    accessToken = DEMO_AUTH_TOKEN,
                    phoneNumber = phoneNumber,
                    refreshToken = DEMO_REFRESH_TOKEN,
                    customerId = DEMO_CUSTOMER_ID,
                    expiresIn = "",
                )
                OtpResult.Success(token = DEMO_AUTH_TOKEN)
            }
        }
    }

    override suspend fun resolveDeploymentUrl(
        appVersion: String,
        environment: String,
    ): String = withContext(ioDispatcher) {
        val url = apiRequest {
            authApiService.getDeploymentUrl(
                version = appVersion,
                appType = AuthConstants.APP_TYPE,
                platform = AuthConstants.TARGET_PLATFORM,
                environment = environment,
                appTypeHeader = AuthConstants.APP_TYPE,
                platformHeader = AuthConstants.TARGET_PLATFORM,
            )
        }.trim()
        if (url.isNotBlank()) {
            sessionPreferences.saveDeploymentUrl(url)
        }
        url
    }

    override suspend fun generateOtc(phoneNumber: String): PhoneResult = withContext(ioDispatcher) {
        val response = apiRequest {
            authApiService.generateOtc(
                phone = phoneNumber,
                appType = AuthConstants.APP_TYPE,
                version = AuthConstants.APP_VERSION,
                appTypeHeader = AuthConstants.APP_TYPE,
                platform = AuthConstants.TARGET_PLATFORM,
            )
        }.trim()

        when {
            response.equals(AuthConstants.GENERATE_OTC_SUCCESS, ignoreCase = true) ->
                PhoneResult.Success

            response.contains(AuthConstants.MOBILE_NOT_EXISTS, ignoreCase = true) ->
                PhoneResult.Error(PHONE_NOT_FOUND_MESSAGE)

            else -> PhoneResult.Error(response.ifBlank { UNABLE_TO_SEND_OTP_MESSAGE })
        }
    }

    override suspend fun login(params: LoginParams): LoginSession = withContext(ioDispatcher) {
        val deviceId = devicePreferences.getOrCreateDeviceId()
        val fcmToken = params.fcmToken.ifBlank { AuthConstants.DEMO_FCM_TOKEN }

        val session = apiRequest {
            authApiService.login(
                grantType = AuthConstants.GRANT_TYPE_PASSWORD,
                clientId = AuthConstants.CLIENT_ID,
                clientSecret = AuthConstants.CLIENT_SECRET,
                scope = AuthConstants.OAUTH_SCOPE,
                phone = params.phoneNumber,
                otc = params.otp,
                deviceId = deviceId,
                fcmToken = fcmToken,
                version = AuthConstants.APP_VERSION,
                appType = AuthConstants.APP_TYPE,
                platform = AuthConstants.TARGET_PLATFORM,
            )
        }.toDomain()

        if (session.accessToken.isNotBlank()) {
            sessionPreferences.saveSession(
                accessToken = session.accessToken,
                phoneNumber = params.phoneNumber.ifBlank { session.mobile },
                refreshToken = session.refreshToken,
                customerId = session.customerId,
                expiresIn = session.expiresIn,
                firstName = session.firstName,
                lastName = session.lastName,
            )
        }
        session
    }

    override suspend fun refreshToken(refreshToken: String): LoginSession = withContext(ioDispatcher) {
        val session = apiRequest {
            authApiService.refreshToken(
                grantType = AuthConstants.GRANT_TYPE_REFRESH,
                refreshToken = refreshToken,
                version = AuthConstants.APP_VERSION,
                appType = AuthConstants.APP_TYPE,
                platform = AuthConstants.TARGET_PLATFORM,
            )
        }.toDomain()

        if (session.accessToken.isNotBlank()) {
            val phone = sessionPreferences.getPhoneNumber().orEmpty()
            sessionPreferences.saveSession(
                accessToken = session.accessToken,
                phoneNumber = phone.ifBlank { session.mobile },
                refreshToken = session.refreshToken.ifBlank { refreshToken },
                customerId = session.customerId.ifBlank {
                    sessionPreferences.getCustomerId().orEmpty()
                },
                expiresIn = session.expiresIn,
                firstName = session.firstName,
                lastName = session.lastName,
            )
        }
        session
    }

    override suspend fun getCustomerProperties(
        customerId: String,
        accessToken: String,
    ): CustomerProperties = withContext(ioDispatcher) {
        apiRequest {
            authApiService.getCustomerProperties(
                customerId = customerId,
                authorization = bearer(accessToken),
                version = AuthConstants.APP_VERSION,
                appType = AuthConstants.APP_TYPE,
                platform = AuthConstants.TARGET_PLATFORM,
            )
        }.toDomain()
    }

    override suspend fun registerDevice(params: RegisterDeviceParams): Boolean =
        withContext(ioDispatcher) {
            val deviceId = devicePreferences.getOrCreateDeviceId()
            val response = apiRequest {
                authApiService.registerDevice(
                    userId = params.userId,
                    fcmToken = params.fcmToken.ifBlank { AuthConstants.DEMO_FCM_TOKEN },
                    deviceId = deviceId,
                    appType = AuthConstants.APP_TYPE,
                    appVersion = AuthConstants.APP_VERSION,
                    deviceModel = params.deviceModel,
                    deviceOs = params.deviceOs,
                    authorization = bearer(params.accessToken),
                    version = AuthConstants.APP_VERSION,
                    appTypeHeader = AuthConstants.APP_TYPE,
                    platform = AuthConstants.TARGET_PLATFORM,
                )
            }.trim()
            response.equals(AuthConstants.REGISTER_DEVICE_SUCCESS, ignoreCase = true)
        }

    override suspend fun validateDevice(params: ValidateDeviceParams): DeviceValidation =
        withContext(ioDispatcher) {
            val deviceId = devicePreferences.getOrCreateDeviceId()
            apiRequest {
                authApiService.validateDevice(
                    customerId = params.customerId,
                    deviceId = deviceId,
                    authorization = bearer(params.accessToken),
                    version = AuthConstants.APP_VERSION,
                    appType = AuthConstants.APP_TYPE,
                    platform = AuthConstants.TARGET_PLATFORM,
                )
            }.toDomain()
        }

    override suspend fun checkTermsCurrent(params: TermsParams): TermsCheckResult =
        withContext(ioDispatcher) {
            apiRequest {
                authApiService.isTermsCurrent(
                    userId = params.userId,
                    appType = AuthConstants.APP_TYPE,
                    currentVersion = params.version,
                    authorization = bearer(params.accessToken),
                    version = AuthConstants.APP_VERSION,
                    appTypeHeader = AuthConstants.APP_TYPE,
                    platform = AuthConstants.TARGET_PLATFORM,
                )
            }.toTermsCheckResult()
        }

    override suspend fun acceptTerms(params: TermsParams): Boolean = withContext(ioDispatcher) {
        apiRequest {
            authApiService.updateTerms(
                userId = params.userId,
                appType = AuthConstants.APP_TYPE,
                termsVersion = params.version,
                authorization = bearer(params.accessToken),
                version = AuthConstants.APP_VERSION,
                appTypeHeader = AuthConstants.APP_TYPE,
                platform = AuthConstants.TARGET_PLATFORM,
            )
        }
        true
    }

    override suspend fun logout(params: LogoutParams): Boolean = withContext(ioDispatcher) {
        val deviceId = devicePreferences.getOrCreateDeviceId()
        apiRequest {
            authApiService.logout(
                userId = params.userId,
                deviceId = deviceId,
                appType = AuthConstants.APP_TYPE,
                authorization = bearer(params.accessToken),
                version = AuthConstants.APP_VERSION,
                appTypeHeader = AuthConstants.APP_TYPE,
                platform = AuthConstants.TARGET_PLATFORM,
            )
        }
        sessionPreferences.clearSession()
        true
    }

    override suspend fun getDeviceId(): String = withContext(ioDispatcher) {
        devicePreferences.getOrCreateDeviceId()
    }

    override suspend fun clearSession() = withContext(ioDispatcher) {
        sessionPreferences.clearSession()
    }

    private fun bearer(token: String): String =
        if (token.startsWith("Bearer ", ignoreCase = true)) token else "Bearer $token"

    private companion object {
        const val VALID_PHONE_NUMBER = "9999999999"
        const val VALID_OTP = "1234"
        const val DEMO_AUTH_TOKEN = "demo-auth-token"
        const val DEMO_REFRESH_TOKEN = "demo-refresh-token"
        const val DEMO_CUSTOMER_ID = "demo-customer-id"
        const val PHONE_NOT_FOUND_MESSAGE =
            "No farmer exists in the system with that mobile number."
        const val INVALID_OTP_MESSAGE = "Invalid verification code."
        const val UNABLE_TO_SEND_OTP_MESSAGE = "Unable to send the verification code."
    }
}
