package com.fd.producer

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.kotlin
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

internal fun Project.configureKotlinAndroid(
    commonExtension: ApplicationExtension,
) {
    commonExtension.apply {
        compileSdk = 37

        defaultConfig {
            minSdk = 24
        }

        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_17
            targetCompatibility = JavaVersion.VERSION_17
            isCoreLibraryDesugaringEnabled = true
        }
    }

    configureKotlinAndroidCommon()
}

internal fun Project.configureKotlinAndroid(
    commonExtension: LibraryExtension,
) {
    commonExtension.apply {
        compileSdk = 37

        defaultConfig {
            minSdk = 24
        }

        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_17
            targetCompatibility = JavaVersion.VERSION_17
            isCoreLibraryDesugaringEnabled = true
        }
    }

    configureKotlinAndroidCommon()
}

private fun Project.configureKotlinAndroidCommon(
) {
    val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")
    val hasAndroidTests = hasAndroidTestSourceSet()

    // Use withType to workaround https://youtrack.jetbrains.com/issue/KT-55947
    tasks.withType<KotlinCompile>().configureEach {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
            freeCompilerArgs.addAll(
                "-opt-in=kotlinx.coroutines.ExperimentalCoroutinesApi",
                "-opt-in=kotlinx.coroutines.FlowPreview",
            )
        }
    }

    dependencies {
        add(
            "coreLibraryDesugaring",
            libs.findLibrary("android-desugar-jdk-libs").get(),
        )
        // Kotlin
        add(
            "implementation",
            platform(libs.findLibrary("jetbrains-kotlin-bom").get())
        )
        add(
            "implementation",
            libs.findLibrary("kotlinx-coroutines-android").get()
        )
        add(
            "testImplementation",
            libs.findLibrary("kotlinx-coroutines-test").get()
        )
        // Unit Testing
        add("testImplementation", kotlin("test"))
        if (hasAndroidTests) {
            // Instrumented Testing
            add("androidTestImplementation", kotlin("test"))
        }
    }
}
