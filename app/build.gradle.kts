plugins {
    kotlin("kapt")
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin)
    alias(libs.plugins.hilt)
    alias(libs.plugins.compose)
    kotlin("plugin.serialization") version "2.2.0"
}

android {
    namespace = "ru.mikhailgorbach.thread"
    compileSdk = libs.versions.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "ru.mikhailgorbach.thread"
        minSdk = libs.versions.minSdk.get().toInt()
        versionCode = libs.versions.versionCode.get().toInt()
        versionName = libs.versions.versionName.get()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.toVersion(libs.versions.jvmTarget.get())
        targetCompatibility = JavaVersion.toVersion(libs.versions.jvmTarget.get())
    }
    kotlinOptions {
        jvmTarget = libs.versions.jvmTarget.get()
    }
    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.kotlinCompilerExt.get()
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(project(":core:utils"))
    implementation(project(":core:ui"))
    implementation(project(":core:res"))
    implementation(project(":core:database"))
    implementation(project(":core:navigation"))

    implementation(project(":core:base"))
    implementation(project(":core:domain:usecase"))
    implementation(project(":core:domain:model"))
    implementation(project(":core:domain:attribute"))

    implementation(project(":feature:daily:api"))
    implementation(project(":feature:daily:impl"))

    //Core
    implementation(libs.androidx.core.ktx)

    //Lifecycle
    implementation(libs.androidx.lifecycle.runtime)

    //Compose
    implementation(platform(libs.androidx.compose))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    //Hilt
    implementation(libs.hilt.android)
    implementation(libs.hilt.navigation.compose)
    kapt(libs.hilt.android.compiler)
    implementation(libs.koin.android)
    implementation(libs.koin.compose)

    //Tooling
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    //Navigation
    implementation(libs.androidx.navigation)

    //Splash
    implementation(libs.androidx.core.splashscreen)

    //Timber
    implementation(libs.timber)

    implementation(libs.decompose)
    implementation(libs.decompose.compose)
    implementation(libs.decompose.compose.experimental)
    implementation(libs.decompose.component.context)
}

kapt {
    correctErrorTypes = true
}
