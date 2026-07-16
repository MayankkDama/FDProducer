package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.model.OtpResult
import com.fd.producer.onboarding.domain.params.OtpParams
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for verifying the OTP entered by the user.
 * On success, exchanges OTP for access token and persists the session.
 */
interface VerifyOtp : ParamCoroutineInteractor<OtpParams, OtpResult>

class VerifyOtpImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : VerifyOtp {

    override suspend fun invoke(param: OtpParams): OtpResult =
        authRepository.verifyOtp(
            phoneNumber = param.phoneNumber,
            otp = param.otp,
        )
}
