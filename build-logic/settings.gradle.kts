dependencyResolutionManagement {
    @Suppress("UnstableApiUsage") //TODO - Monitor Gradle release notes for when dependencyResolutionManagement.repositories becomes stable
    repositories {
        mavenLocal()
        google()
        mavenCentral()
    }
    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
}

rootProject.name = "build-logic"
include(":convention")
