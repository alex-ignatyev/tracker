plugins {
    alias(libs.plugins.android.common.library)
}

android {
    namespace = "ru.mikhailgorbach.res"

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}
