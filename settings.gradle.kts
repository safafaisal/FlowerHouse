pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS) // important
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "flowerhouse"
include(":app")