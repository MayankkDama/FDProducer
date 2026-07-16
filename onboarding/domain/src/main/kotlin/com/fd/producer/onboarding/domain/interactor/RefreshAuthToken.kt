package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.model.LoginSession
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

interface RefreshAuthToken : ParamCoroutineInteractor<String, LoginSession>

class RefreshAuthTokenImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : RefreshAuthToken {
    override suspend fun invoke(param: String): LoginSession =
        authRepository.refreshToken(param)
}
