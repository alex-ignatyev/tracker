plugins {
    kotlin("kapt")
    alias(libs.plugins.android.common.library)
    alias(libs.plugins.compose)
}

android {
    namespace = "ru.mikhailgorbach.base"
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
    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.kotlinCompilerExt.get()
    }
}

dependencies {

    //Compose
    implementation(platform(libs.androidx.compose))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)

    //Common
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime)

    //Navigation
    implementation(libs.hilt.navigation.compose)
    implementation(libs.androidx.navigation)

    //Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.android.compiler)

    //Coroutines
    implementation(libs.kotlinx.coroutines.android)

    implementation(project(":core:ui"))
    implementation(project(":core:navigation"))

    implementation(libs.decompose)
    implementation(libs.decompose.compose)
    implementation(libs.decompose.compose.experimental)
    implementation(libs.decompose.component.context)

    implementation(libs.koin.android)
    implementation(libs.koin.compose)
}

kapt {
    correctErrorTypes = true
}
