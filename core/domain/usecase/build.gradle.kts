plugins {
    kotlin("kapt")
    alias(libs.plugins.android.common.library)
}

android {
    namespace = "ru.mikhailgorbach.usecase"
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

    //Coroutines
    implementation(libs.kotlinx.coroutines.android)

    //Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.android.compiler)

    implementation(project(":core:domain:model"))
    implementation(project(":core:data"))
}
kapt {
    correctErrorTypes = true
}
