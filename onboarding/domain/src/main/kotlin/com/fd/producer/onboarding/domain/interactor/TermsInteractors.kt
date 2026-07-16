package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.model.TermsCheckResult
import com.fd.producer.onboarding.domain.params.TermsParams
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

interface CheckTermsCurrent : ParamCoroutineInteractor<TermsParams, TermsCheckResult>

class CheckTermsCurrentImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : CheckTermsCurrent {
    override suspend fun invoke(param: TermsParams): TermsCheckResult =
        authRepository.checkTermsCurrent(param)
}

interface AcceptTerms : ParamCoroutineInteractor<TermsParams, Boolean>

class AcceptTermsImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : AcceptTerms {
    override suspend fun invoke(param: TermsParams): Boolean =
        authRepository.acceptTerms(param)
}
