package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.NoParamCoroutineInteractor
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for checking if the user has an active authenticated session.
 * Used to determine if user should be redirected to home or shown login screen.
 */
interface IsSessionValid : NoParamCoroutineInteractor<Boolean>

class IsSessionValidImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : IsSessionValid {

    override suspend fun invoke(): Boolean = authRepository.isSessionValid()
}
