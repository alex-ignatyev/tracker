plugins {
    kotlin("kapt")
    alias(libs.plugins.android.common.library)
}

android {
    namespace = "ru.mikhailgorbach.model"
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

    //Datastore
    implementation(libs.androidx.datastore)

    //Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.android.compiler)

    //Coroutines
    implementation(libs.kotlinx.coroutines.android)
}
kapt {
    correctErrorTypes = true
}
