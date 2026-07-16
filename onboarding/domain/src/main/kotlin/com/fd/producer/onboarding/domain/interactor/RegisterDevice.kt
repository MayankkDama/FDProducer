package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.params.RegisterDeviceParams
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

interface RegisterDevice : ParamCoroutineInteractor<RegisterDeviceParams, Boolean>

class RegisterDeviceImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : RegisterDevice {
    override suspend fun invoke(param: RegisterDeviceParams): Boolean =
        authRepository.registerDevice(param)
}
