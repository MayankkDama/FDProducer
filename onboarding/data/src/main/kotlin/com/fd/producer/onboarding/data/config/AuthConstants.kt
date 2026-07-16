package com.fd.producer.onboarding.data.config

/**
 * Farmer (FDProducer) auth constants from the login implementation guide.
 * Secrets/URLs are placeholders until BuildConfig / DevOps values are wired.
 */
internal object AuthConstants {
    const val APP_TYPE = "F"
    const val TARGET_PLATFORM = "A"
    const val OAUTH_SCOPE = "Customer"
    const val CLIENT_ID = "changepond.client"

    /** Placeholder — replace with encrypted Farmer client_secret from backend. */
    const val CLIENT_SECRET = "PLACEHOLDER_FARMER_CLIENT_SECRET"

    const val GRANT_TYPE_PASSWORD = "password"
    const val GRANT_TYPE_REFRESH = "refresh_token"

    /** Placeholder app version sent in CustomerAppVersion header. */
    const val APP_VERSION = "1.0.0"

    /** Placeholder environment for VersionURL (QA | UAT | PROD). */
    const val ENVIRONMENT = "QA"

    /**
     * Stub FCM token until Firebase is integrated.
     * Login API still expects a non-empty field in many environments.
     */
    const val DEMO_FCM_TOKEN = "demo-fcm-token"

    const val GENERATE_OTC_SUCCESS = "Success"
    const val REGISTER_DEVICE_SUCCESS = "Success"
    const val MOBILE_NOT_EXISTS = "Mobile Number does not exist"
}
