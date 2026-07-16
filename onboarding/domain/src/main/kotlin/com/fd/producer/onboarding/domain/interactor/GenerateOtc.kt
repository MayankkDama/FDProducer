package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.model.PhoneResult
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

interface GenerateOtc : ParamCoroutineInteractor<String, PhoneResult>

class GenerateOtcImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : GenerateOtc {
    override suspend fun invoke(param: String): PhoneResult =
        authRepository.generateOtc(param)
}
