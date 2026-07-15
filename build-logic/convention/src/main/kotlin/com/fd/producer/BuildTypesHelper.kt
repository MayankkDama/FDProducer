package com.fd.producer

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Project
import java.util.Properties

internal fun Project.configureBuildTypesForApp(
    extension: ApplicationExtension,
) = extension.apply {
    val releaseProperties: Properties? = rootProject.file(".signing/release.properties")
        .takeIf { it.exists() && it.isFile }
        ?.inputStream()
        ?.use {
            Properties().apply {
                load(it)
            }
        }

    val debugProperties: Properties? = rootProject.file(".signing/debug.properties")
        .takeIf { it.exists() && it.isFile }
        ?.inputStream()
        ?.use {
            Properties().apply {
                load(it)
            }
        }

    signingConfigs {
        if (debugProperties != null) {
            getByName("debug") {
                storeFile = rootProject.file(debugProperties["KEY_STORE_FILE"] as String)
                storePassword = debugProperties["KEY_STORE_PASSWORD"] as String
                keyAlias = debugProperties["KEY_ALIAS"] as String
                keyPassword = debugProperties["KEY_PASSWORD"] as String
            }
        }

        if (releaseProperties != null) {
            create("release") {
                storeFile = rootProject.file(releaseProperties["KEY_STORE_FILE"] as String)
                storePassword = releaseProperties["KEY_STORE_PASSWORD"] as String
                keyAlias = releaseProperties["KEY_ALIAS"] as String
                keyPassword = releaseProperties["KEY_PASSWORD"] as String
            }
        }

    }

    buildTypes {
        getByName("debug") {
            isMinifyEnabled = false
            isShrinkResources = false
            versionNameSuffix = "-Debug"
            applicationIdSuffix = ".debug"
            isDebuggable = true
            signingConfig = signingConfigs.findByName("debug")
        }
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = signingConfigs.findByName("release")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

internal fun Project.configureBuildTypesForLibrary(
    extension: LibraryExtension,
) = extension.apply {
    buildTypes {
        getByName("debug") {
            isMinifyEnabled = false
        }
        getByName("release") {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            consumerProguardFiles(
                "consumer-rules.pro"
            )
        }
    }
}
