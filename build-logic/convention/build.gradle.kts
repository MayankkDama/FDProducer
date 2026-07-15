import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `kotlin-dsl`
}

group = "com.fd.producer.build.logic"

// Configure the build-logic plugins to target JDK 17
// This matches the JDK used to build the project, and is not related to what is running on device.
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
tasks.withType<KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.detekt.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("appPlugin") {
            id = "com.fd.producer.android.application"
            implementationClass = "ApplicationConventionPlugin"
        }
        register("libraryPlugin") {
            id = "com.fd.producer.android.library"
            implementationClass = "LibraryConventionPlugin"
        }
        register("featurePlugin") {
            id = "com.fd.producer.android.feature"
            implementationClass = "FeatureConventionPlugin"
        }
        register("uiDependenciesPlugin") {
            id = "com.fd.producer.android.ui.dependencies"
            implementationClass = "UIDependenciesConventionPlugin"
        }
        register("unitTestDependenciesPlugin") {
            id = "com.fd.producer.unit.test.dependencies"
            implementationClass = "UnitTestDependenciesConventionPlugin"
        }
        register("hiltPlugin") {
            id = "com.fd.producer.android.hilt"
            implementationClass = "HiltConventionPlugin"
        }
        register("detektPlugin") {
            id = "com.fd.producer.android.detekt"
            implementationClass = "DetektConventionPlugin"
        }
        register("gitHooksPlugin") {
            id = "com.fd.producer.git.hooks"
            implementationClass = "GitHooksConventionPlugin"
        }
        register("remoteClientPlugin") {
            id = "com.fd.producer.android.remote.client"
            implementationClass = "RemoteDataConventionPlugin"
        }
        register("jacocoPlugin") {
            id = "com.fd.producer.android.jacoco"
            implementationClass = "JacocoConventionPlugin"
        }
    }
}
