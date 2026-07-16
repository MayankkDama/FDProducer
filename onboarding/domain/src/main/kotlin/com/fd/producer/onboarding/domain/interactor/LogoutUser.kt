package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.params.LogoutParams
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

interface LogoutUser : ParamCoroutineInteractor<LogoutParams, Boolean>

class LogoutUserImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : LogoutUser {
    override suspend fun invoke(param: LogoutParams): Boolean =
        authRepository.logout(param)
}
