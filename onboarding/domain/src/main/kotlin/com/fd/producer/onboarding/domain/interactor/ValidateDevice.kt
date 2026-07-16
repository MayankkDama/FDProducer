package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.model.DeviceValidation
import com.fd.producer.onboarding.domain.params.ValidateDeviceParams
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

interface ValidateDevice : ParamCoroutineInteractor<ValidateDeviceParams, DeviceValidation>

class ValidateDeviceImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : ValidateDevice {
    override suspend fun invoke(param: ValidateDeviceParams): DeviceValidation =
        authRepository.validateDevice(param)
}
