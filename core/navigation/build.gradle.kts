plugins {
    kotlin("kapt")
    alias(libs.plugins.android.common.library)
    kotlin("plugin.serialization") version "2.2.0"
}

android {
    namespace = "ru.mikhailgorbach.navigation"
    defaultConfig {
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}

dependencies {
    implementation(libs.decompose)
    implementation(libs.decompose.compose)
    implementation(libs.decompose.compose.experimental)
    implementation(libs.decompose.component.context)
}

kapt {
    correctErrorTypes = true
}
