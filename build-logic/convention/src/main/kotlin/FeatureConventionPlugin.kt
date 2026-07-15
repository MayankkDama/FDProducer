import com.android.build.api.dsl.LibraryExtension
import com.fd.producer.configureAndroidCompose
import com.fd.producer.configureKotlinAndroid
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class FeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {

        with(pluginManager) {
            apply("com.fd.producer.android.library")
            apply("com.fd.producer.android.ui.dependencies")
            apply("com.fd.producer.android.jacoco")
        }

        extensions.configure<LibraryExtension> {

            defaultConfig {
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                vectorDrawables {
                    useSupportLibrary = true
                }
            }

            configureKotlinAndroid(this)

            configureAndroidCompose(this)
        }
    }
}
