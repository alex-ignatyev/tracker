plugins {
    kotlin("kapt")
    alias(libs.plugins.android.common.library)
}

android {
    namespace = "ru.mikhailgorbach.utils"

    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.kotlinCompilerExt.get()
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

dependencies {

    //DI
    implementation(libs.koin.android)

    //Compose
    implementation(platform(libs.androidx.compose))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)

    //Core
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
}

kapt {
    correctErrorTypes = true
}
