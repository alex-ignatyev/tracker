import io.gitlab.arturbosch.detekt.extensions.DetektExtension

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin) apply false
    alias(libs.plugins.compose) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.detekt) apply false
}

allprojects.forEach { project ->
    project.afterEvaluate {
        plugins.apply(libs.plugins.detekt.get().pluginId)
        configure<DetektExtension> {
            config.setFrom(rootProject.files("default-detekt-config.yml"))
        }
    }
}
