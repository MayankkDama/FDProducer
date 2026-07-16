package com.fd.producer.onboarding.domain.interactor

import com.fd.producer.common.domain.config.ParamCoroutineInteractor
import com.fd.producer.onboarding.domain.model.CustomerProperties
import com.fd.producer.onboarding.domain.repository.AuthRepository
import javax.inject.Inject

data class CustomerPropertiesParams(
    val customerId: String,
    val accessToken: String,
)

interface GetCustomerProperties :
    ParamCoroutineInteractor<CustomerPropertiesParams, CustomerProperties>

class GetCustomerPropertiesImpl @Inject constructor(
    private val authRepository: AuthRepository,
) : GetCustomerProperties {
    override suspend fun invoke(param: CustomerPropertiesParams): CustomerProperties =
        authRepository.getCustomerProperties(
            customerId = param.customerId,
            accessToken = param.accessToken,
        )
}
