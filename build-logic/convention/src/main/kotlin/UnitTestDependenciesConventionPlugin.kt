import com.fd.producer.hasAndroidTestSourceSet
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

class UnitTestDependenciesConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")
        val hasAndroidTests = hasAndroidTestSourceSet()

        if (hasAndroidTests) {
            tasks.register("testClasses") {
                dependsOn(tasks.named("connectedAndroidTest"))
            }
        }

        dependencies {
            // Unit Testing
            add(
                "testImplementation",
                libs.findLibrary("junit").get()
            )
            add(
                "testImplementation",
                libs.findLibrary("test-mockk").get()
            )

            if (hasAndroidTests) {
                add(
                    "androidTestImplementation",
                    libs.findLibrary("androidx-junit-ktx").get()
                )
                add(
                    "androidTestImplementation",
                    libs.findLibrary("androidx-ui-test-junit4-android").get()
                )
                // Instrumented Testing
                add(
                    "androidTestImplementation",
                    libs.findLibrary("androidx-junit").get()
                )
                add(
                    "androidTestImplementation",
                    libs.findLibrary("androidx-espresso-core").get()
                )
                add(
                    "androidTestImplementation",
                    libs.findLibrary("androidx-navigation-testing").get()
                )
            }
        }
    }
}
