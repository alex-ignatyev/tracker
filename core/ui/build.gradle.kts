plugins {
    alias(libs.plugins.android.feature.library)
}

android {
    namespace = "com.tracker.ui"

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.kotlinCompilerExt.get()
    }
}

dependencies {

    implementation(project(":core:res"))

    //Core
    implementation(libs.androidx.core.ktx)

    //Compose
    implementation(platform(libs.androidx.compose))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.graphics)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    //Splash
    implementation(libs.androidx.core.splashscreen)


    //Timber
    implementation(libs.timber)
}
