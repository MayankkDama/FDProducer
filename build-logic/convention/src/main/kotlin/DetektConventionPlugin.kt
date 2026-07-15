import io.gitlab.arturbosch.detekt.Detekt
import io.gitlab.arturbosch.detekt.DetektCreateBaselineTask
import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.withType

class DetektConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

        with(pluginManager) {
            apply(libs.findPlugin("detekt").get().get().pluginId)
        }

        // Configuration information can be found here:
        // https://detekt.dev/docs/gettingstarted/gradle/#options-for-detekt-configuration-closure
        extensions.configure<DetektExtension> {
            parallel = true
            config.setFrom("$rootDir/config/detekt/detekt.yml")
            buildUponDefaultConfig = true
        // Apply formatting-rule fixes (Indentation, trailing commas, wrapping) on detekt tasks.
            autoCorrect = true
        }

        // Type Resolution: https://detekt.dev/docs/gettingstarted/gradle/#using-type-resolution
        tasks.withType<Detekt>().configureEach {
            jvmTarget = JavaVersion.VERSION_17.toString()
            reports {
                xml.required.set(false)
                html.required.set(true)
                txt.required.set(false)
                sarif.required.set(true)
                md.required.set(false)
            }
        }
        tasks.withType<DetektCreateBaselineTask>().configureEach {
            jvmTarget = JavaVersion.VERSION_17.toString()
        }
        dependencies {
            add(
                "detektPlugins",
                libs.findLibrary("detekt-formatting").get()
            )
        }
    }
}
