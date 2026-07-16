package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.model.LoginSession
import com.fd.producer.onboarding.domain.params.LoginParams
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

interface LoginWithOtc : ParamCoroutineInteractor<LoginParams, LoginSession>

class LoginWithOtcImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : LoginWithOtc {
    override suspend fun invoke(param: LoginParams): LoginSession =
        authRepository.login(param)
}
