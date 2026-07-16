package com.fd.producer.onboarding.domain.model

/**
 * Login status codes from sp_ValidateCustomer / ScoularLogin `status` field.
 */
enum class LoginStatus {
    /** Valid OTC; same device already registered. */
    S,

    /** Valid OTC; new user on new device — register device. */
    R,

    /** Valid OTC; user on another device — confirm takeover then register. */
    M,

    /** Device bound to a different user — block. */
    N,

    /** Invalid phone or OTC. */
    F,

    /** OTC expired. */
    X,

    UNKNOWN,
    ;

    companion object {
        fun fromRaw(value: String?): LoginStatus =
            entries.firstOrNull { it.name.equals(value?.trim(), ignoreCase = true) } ?: UNKNOWN
    }
}
