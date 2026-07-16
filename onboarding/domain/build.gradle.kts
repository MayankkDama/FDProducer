plugins {
    id("com.fd.producer.android.library")
}

android {
    namespace = "com.fd.producer.onboarding.domain"
}

dependencies {
    api(project(":common:domain"))
}
