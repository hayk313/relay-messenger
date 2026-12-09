dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
    // Share the root project's version catalog with the convention plugins.
    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
}

rootProject.name = "build-logic"
include(":convention")
