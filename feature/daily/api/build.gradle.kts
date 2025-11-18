plugins {
    kotlin("kapt")
    alias(libs.plugins.android.feature.library)
}

android {
    namespace = "ru.tracker.dailyapi"
}

kapt {
    correctErrorTypes = true
}

dependencies {

    //Hilt
    implementation(libs.hilt.navigation.compose)
    kapt(libs.hilt.android.compiler)

    implementation(project(":core:base"))
}
