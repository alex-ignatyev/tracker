plugins {
    kotlin("kapt")
    alias(libs.plugins.android.feature.library)
    kotlin("plugin.serialization") version "2.2.0"
}

android {
    namespace = "ru.tracker.daily"
}

kapt {
    correctErrorTypes = true
}

dependencies {

    implementation(project(":feature:daily:api"))

    implementation(project(":core:ui"))
    implementation(project(":core:database"))
    implementation(project(":core:utils"))
    implementation(project(":core:navigation"))

    implementation(project(":core:base"))
    implementation(project(":core:res"))
    implementation(project(":core:domain:usecase"))
    implementation(project(":core:domain:model"))
    implementation(project(":core:domain:attribute"))

    implementation(libs.androidx.compose.icons)

    implementation(libs.decompose)
    implementation(libs.decompose.compose)
    implementation(libs.decompose.compose.experimental)
    implementation(libs.decompose.component.context)

    implementation(libs.koin.android)
    implementation(libs.koin.compose)
}
