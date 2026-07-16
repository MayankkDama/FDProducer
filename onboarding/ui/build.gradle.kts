plugins {
    id("com.fd.producer.android.feature")
}

android {
    namespace = "com.fd.producer.onboarding.ui"
}

dependencies {
    implementation(project(":common:ui"))
    implementation(project(":onboarding:domain"))
}
