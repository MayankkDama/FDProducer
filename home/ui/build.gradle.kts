plugins {
    id("com.fd.producer.android.feature")
    id("com.fd.producer.android.ui.dependencies")
    id("com.fd.producer.unit.test.dependencies")
}

android {
    namespace = "com.fd.producer.home.ui"
}

dependencies {
    implementation(project(":common:ui"))
    implementation(project(":common:domain"))
}
