package com.fd.producer

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

/**
 * Configure Compose-specific options
 */
internal fun Project.configureAndroidCompose(
    commonExtension: ApplicationExtension,
) {
    val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")
    val hasAndroidTests = hasAndroidTestSourceSet()

    pluginManager.apply(libs.findPlugin("compose-compiler").get().get().pluginId)

    commonExtension.apply {
        buildFeatures {
            compose = true
        }

        dependencies {
            // Compose
            add(
                "implementation",
                libs.findLibrary("androidx-activity-compose").get()
            )
            // Compose-bom
            add(
                "implementation",
                platform(libs.findLibrary("androidx-compose-bom").get())
            )
            add(
                "implementation",
                libs.findLibrary("androidx-ui").get()
            )
            add(
                "implementation",
                libs.findLibrary("androidx-ui-graphics").get()
            )
            add(
                "implementation",
                libs.findLibrary("androidx-ui-tooling-preview").get()
            )
            add(
                "implementation",
                libs.findLibrary("androidx-lifecycle-runtime-compose").get()
            )
            add(
                "implementation",
                libs.findLibrary("androidx-material3").get()
            )
            add(
                "implementation",
                libs.findLibrary("material").get()
            )
            add(
                "implementation",
                libs.findLibrary("androidx-compose-material-icons-extended").get()
            )
            add(
                "implementation",
                libs.findLibrary("androidx-compose-material").get()
            )

            // Navigation in Compose
            add(
                "implementation",
                libs.findLibrary("androidx-navigation-compose").get()
            )
            add(
                "implementation",
                libs.findLibrary("androidx-hilt-navigation-compose").get()
            )
            // Compose debug
            add(
                "debugImplementation",
                libs.findLibrary("androidx-ui-tooling").get()
            )
            add(
                "debugImplementation",
                libs.findLibrary("androidx-ui-test-manifest").get()
            )
            // Coil
            add(
                "implementation",
                libs.findLibrary("coil-compose").get()
            )
            add(
                "implementation",
                libs.findLibrary("coil-kt-svg").get()
            )
            if (hasAndroidTests) {
                // Compose instrumented testing
                add(
                    "androidTestImplementation",
                    platform(libs.findLibrary("androidx-compose-bom").get())
                )
                add(
                    "androidTestImplementation",
                    libs.findLibrary("androidx-ui-test-junit4").get()
                )
            }
        }
    }

    configureComposeCompilerOptions()
}

internal fun Project.configureAndroidCompose(
    commonExtension: LibraryExtension,
) {
    val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")
    val hasAndroidTests = hasAndroidTestSourceSet()

    pluginManager.apply(libs.findPlugin("compose-compiler").get().get().pluginId)

    commonExtension.apply {
        buildFeatures {
            compose = true
        }
    }

    dependencies {
        // Compose
        add(
            "implementation",
            libs.findLibrary("androidx-activity-compose").get()
        )
        // Compose-bom
        add(
            "implementation",
            platform(libs.findLibrary("androidx-compose-bom").get())
        )
        add(
            "implementation",
            libs.findLibrary("androidx-ui").get()
        )
        add(
            "implementation",
            libs.findLibrary("androidx-ui-graphics").get()
        )
        add(
            "implementation",
            libs.findLibrary("androidx-ui-tooling-preview").get()
        )
        add(
            "implementation",
            libs.findLibrary("androidx-lifecycle-runtime-compose").get()
        )
        add(
            "implementation",
            libs.findLibrary("androidx-material3").get()
        )
        add(
            "implementation",
            libs.findLibrary("material").get()
        )
        add(
            "implementation",
            libs.findLibrary("androidx-compose-material-icons-extended").get()
        )
        add(
            "implementation",
            libs.findLibrary("androidx-compose-material").get()
        )

        // Navigation in Compose
        add(
            "implementation",
            libs.findLibrary("androidx-navigation-compose").get()
        )
        add(
            "implementation",
            libs.findLibrary("androidx-hilt-navigation-compose").get()
        )
        // Compose debug
        add(
            "debugImplementation",
            libs.findLibrary("androidx-ui-tooling").get()
        )
        add(
            "debugImplementation",
            libs.findLibrary("androidx-ui-test-manifest").get()
        )
        // Coil
        add(
            "implementation",
            libs.findLibrary("coil-compose").get()
        )
        add(
            "implementation",
            libs.findLibrary("coil-kt-svg").get()
        )
        if (hasAndroidTests) {
            // Compose instrumented testing
            add(
                "androidTestImplementation",
                platform(libs.findLibrary("androidx-compose-bom").get())
            )
            add(
                "androidTestImplementation",
                libs.findLibrary("androidx-ui-test-junit4").get()
            )
        }
    }

    configureComposeCompilerOptions()
}

private fun Project.configureComposeCompilerOptions() {
    // Use withType to workaround https://youtrack.jetbrains.com/issue/KT-55947
    tasks.withType<KotlinCompile>().configureEach {
        compilerOptions {
            freeCompilerArgs.addAll(
                "-opt-in=androidx.compose.material3.ExperimentalMaterial3Api",
                "-opt-in=androidx.compose.material.ExperimentalMaterialApi",
                "-opt-in=androidx.compose.ui.ExperimentalComposeUiApi",
                "-opt-in=androidx.compose.foundation.layout.ExperimentalLayoutApi",
            )
        }
    }
}
