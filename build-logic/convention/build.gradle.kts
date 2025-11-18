import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `kotlin-dsl`
}

group = "ru.mikhailgorbach.gradleconventionplugins.buildlogic"

java {
    sourceCompatibility = JavaVersion.toVersion(libs.versions.jvmTarget.get())
    targetCompatibility = JavaVersion.toVersion(libs.versions.jvmTarget.get())
}
tasks.withType<KotlinCompile>().configureEach {
    kotlinOptions {
        jvmTarget = libs.versions.jvmTarget.get()
    }
}

dependencies {

    //Gradle
    compileOnly(libs.android.gradle)
    compileOnly(libs.kotlin.gradle)
}

gradlePlugin {
    plugins {
        register("androidFeatureLibrary") {
            id = "android-feature-library"
            implementationClass = "AndroidFeatureConventionPlugin"
        }
        register("androidCommonLibrary") {
            id = "android-common-library"
            implementationClass = "AndroidCommonConventionPlugin"
        }
    }
}
