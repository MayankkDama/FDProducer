import com.android.build.api.dsl.ApplicationExtension
import com.fd.producer.configureAndroidCompose
import com.fd.producer.configureBuildTypesForApp
import com.fd.producer.configureKotlinAndroid
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class ApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {

        with(pluginManager) {
            apply("com.android.application")
            apply("com.fd.producer.android.hilt")
            apply("com.fd.producer.android.detekt")
            apply("com.fd.producer.git.hooks")
            apply("com.fd.producer.android.ui.dependencies")
            apply("com.fd.producer.unit.test.dependencies")
            apply("com.fd.producer.android.jacoco")
        }

        extensions.configure<ApplicationExtension> {

            defaultConfig {
                targetSdk = 37
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                vectorDrawables {
                    useSupportLibrary = true
                }
            }

            configureKotlinAndroid(this)

            configureBuildTypesForApp(this)

            configureAndroidCompose(this)
        }
    }
}
