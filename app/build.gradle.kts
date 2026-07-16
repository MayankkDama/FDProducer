plugins {
    id("com.fd.producer.android.application")
}

android {
    namespace = "com.fd.producer.app"

    defaultConfig {
        applicationId = "com.fd.producer.app"
        versionCode = 17
        versionName = "2.0.0"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        debug {
            // Add any debug-specific build config fields here
        }
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    implementation(libs.androidx.core.splashscreen)

    implementation(project(":common:ui"))
    implementation(project(":common:utils"))
    implementation(project(":common:domain"))
    implementation(project(":home:ui"))
    implementation(project(":onboarding:ui"))
    implementation(project(":onboarding:data"))
}
