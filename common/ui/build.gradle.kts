plugins {
    id("com.fd.producer.android.feature")
}

android {
    namespace = "com.fd.producer.common.ui"
}

dependencies {
    implementation(project(":common:utils"))
}
