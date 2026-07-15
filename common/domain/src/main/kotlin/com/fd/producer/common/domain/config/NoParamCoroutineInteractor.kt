package com.fd.producer.common.domain.config

/**
 * Contract for suspend use cases that do not require an input parameter.
 *
 * Implementations typically expose a single domain action behind an operator-style `invoke`.
 */
interface NoParamCoroutineInteractor<Data> {
    /**
     * Executes the use case.
     */
    suspend operator fun invoke(): Data
}
