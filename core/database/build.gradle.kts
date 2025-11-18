plugins {
    kotlin("kapt")
    alias(libs.plugins.android.common.library)
}

android {
    namespace = "com.tracker.database"

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

kapt {
    correctErrorTypes = true
}

dependencies {
    // Room
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    kapt(libs.androidx.room.compiler) // TODO переехать на ksp
    testImplementation(libs.androidx.room.testing)

    implementation(libs.koin.android)
}