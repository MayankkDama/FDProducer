package com.fd.producer.common.domain.config

/**
 * Contract for suspend use cases that require an input parameter.
 *
 * Implementations typically wrap a single domain action behind an operator-style `invoke`.
 */
interface ParamCoroutineInteractor<Param, Data> {
    /**
     * Executes the use case with the supplied [param].
     */
    suspend operator fun invoke(param: Param): Data
}
