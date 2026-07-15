import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

class RemoteDataConventionPlugin : Plugin<Project> {

    override fun apply(target: Project) = with(target) {

        val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

        with(pluginManager) {

            apply(libs.findPlugin("ksp").get().get().pluginId)
            apply("com.fd.producer.android.library")
        }

        dependencies {
            add(
                "api",
                libs.findLibrary("retrofit2-retrofit").get()
            )
            add(
                "implementation",
                libs.findLibrary("retrofit2-converter-moshi").get()
            )
            add(
                "implementation",
                libs.findLibrary("retrofit2-scalars").get()
            )
            add(
                "implementation",
                libs.findLibrary("moshi-kotlin").get()
            )
            add(
                "ksp",
                libs.findLibrary("moshi-codegen").get()
            )
            add(
                "implementation",
                platform(libs.findLibrary("okhttp3-okHttpBom").get())
            )
            add(
                "implementation",
                libs.findLibrary("okhttp3-logging-interceptor").get()
            )
            add(
                "implementation",
                libs.findLibrary("okhttp3-okhttp").get()
            )
            add(
                "implementation",
                libs.findLibrary("preferences-data-store").get()
            )
        }
    }
}