plugins {
    id("com.fd.producer.android.remote.client")
}

android {
    namespace = "com.fd.producer.common.data"

    buildFeatures {
        buildConfig = true
    }

    // Example: Add API configuration from properties file
    // val apiKeyProperties = rootProject.file(".signing/release.properties")
    //     .takeIf { it.exists() && it.isFile }
    //     ?.inputStream()
    //     ?.use { Properties().apply { load(it) } }
    // val apiBaseUrl = apiKeyProperties?.getProperty("BASE_URL")

    buildTypes {
        getByName("debug") {
            // Add debug-specific build config fields here
            // buildConfigField("String", "BASE_URL", "\"https://api.example.com\"")
        }
        getByName("release") {
            // Add release-specific build config fields here
            // buildConfigField("String", "BASE_URL", "\"https://api.example.com\"")
        }
    }
}

dependencies {
    implementation(project(":common:utils"))
}
