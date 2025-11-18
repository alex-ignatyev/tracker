pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "tracker"

// App
include(":app")

// Core
include(":core:database")

include(":core:res")
include(":core:ui")
include(":core:store")
include(":core:domain:usecase")
include(":core:domain:model")
include(":core:data:api")
include(":core:data:impl")
include(":core:utils")
include(":core:base")
include(":core:navigation")
include(":core:ui")
include(":core:domain:attribute")

// Features
include(":feature:daily:api")
include(":feature:daily:impl")

