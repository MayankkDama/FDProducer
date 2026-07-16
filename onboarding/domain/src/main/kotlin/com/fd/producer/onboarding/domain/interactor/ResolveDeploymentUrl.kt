package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

data class ResolveDeploymentUrlParams(
    val appVersion: String,
    val environment: String,
)

interface ResolveDeploymentUrl : ParamCoroutineInteractor<ResolveDeploymentUrlParams, String>

class ResolveDeploymentUrlImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : ResolveDeploymentUrl {
    override suspend fun invoke(param: ResolveDeploymentUrlParams): String =
        authRepository.resolveDeploymentUrl(
            appVersion = param.appVersion,
            environment = param.environment,
        )
}
