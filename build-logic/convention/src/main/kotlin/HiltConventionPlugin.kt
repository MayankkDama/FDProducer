import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

/**
 * Integration documentation ref:
 * https://developer.android.com/training/dependency-injection/hilt-android#kts
 */
class HiltConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

        with(pluginManager) {
            apply("com.google.dagger.hilt.android")
            apply(libs.findPlugin("ksp").get().get().pluginId)
        }

        dependencies {
            add(
                "implementation",
                libs.findLibrary("hilt-android").get(),
            )
            add(
                "ksp",
                libs.findLibrary("hilt-compiler").get(),
            )
            // Keep Hilt's processor aligned with the active Kotlin metadata version.
            add(
                "ksp",
                libs.findLibrary("kotlin-metadata-jvm").get(),
            )
        }
    }
}
