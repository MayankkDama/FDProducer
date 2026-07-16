package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.model.PhoneResult
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for requesting an OTP to be sent to the user's phone number.
 * Validates if the phone number exists in the system before triggering OTP.
 */
interface RequestOtp : ParamCoroutineInteractor<String, PhoneResult>

class RequestOtpImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : RequestOtp {

    override suspend fun invoke(param: String): PhoneResult =
        authRepository.requestOtp(phoneNumber = param)
}
