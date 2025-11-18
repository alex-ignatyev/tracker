plugins {
    kotlin("kapt")
    alias(libs.plugins.android.common.library)
}

android {
    namespace = "ru.mikhailgorbach.data"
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

    //Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.android.compiler)

    //Datastore
    implementation(libs.androidx.datastore)

    implementation(project(":core:store"))
    implementation(project(":core:domain:model"))
}
kapt {
    correctErrorTypes = true
}
