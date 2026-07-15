import com.fd.producer.configureBuildTypesForLibrary
import com.android.build.api.variant.LibraryAndroidComponentsExtension
import com.android.build.api.dsl.LibraryExtension
import com.fd.producer.configureKotlinAndroid
import com.fd.producer.disableUnnecessaryAndroidTests
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class LibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {

        with(pluginManager) {
            apply("com.android.library")
            // To avoid warning 'The following options were not recognized by any processor...',
            // Skipping hilt for some modules where we do not require it.
            if (name != "test_utils") {
                apply("com.fd.producer.android.hilt")
            }
            apply("com.fd.producer.android.detekt")
            apply("com.fd.producer.unit.test.dependencies")
            apply("com.fd.producer.android.jacoco")
        }

        extensions.configure<LibraryExtension> {

            defaultConfig {
                consumerProguardFiles("consumer-rules.pro")
            }

            configureKotlinAndroid(this)

            configureBuildTypesForLibrary(this)
        }

        extensions.configure<LibraryAndroidComponentsExtension> {
            disableUnnecessaryAndroidTests(target)
        }
    }
}
