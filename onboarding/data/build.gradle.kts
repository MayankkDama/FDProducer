plugins {
    id("com.fd.producer.android.remote.client")
}

android {
    namespace = "com.fd.producer.onboarding.data"
}

dependencies {
    implementation(project(":common:data"))
    implementation(project(":common:utils"))
    implementation(project(":onboarding:domain"))
}
