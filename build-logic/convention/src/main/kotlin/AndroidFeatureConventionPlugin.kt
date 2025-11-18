import com.android.build.gradle.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

class AndroidFeatureConventionPlugin : Plugin<Project> {

    override fun apply(project: Project) {
        val versionCatalog = project.rootProject.extensions.getByType<VersionCatalogsExtension>().named(LIBS)
        with(project) {
            with(pluginManager) {
                apply(versionCatalog.getPlugin(ANDROID_LIBRARY))
                apply(versionCatalog.getPlugin(KOTLIN))
                apply(versionCatalog.getPlugin(COMPOSE))
            }
            extensions.configure<LibraryExtension> {
                configureKotlinAndroid(this, versionCatalog)
            }
        }
    }

    private fun Project.configureKotlinAndroid(
        libraryExtension: LibraryExtension,
        versionCatalog: VersionCatalog
    ) {
        libraryExtension.apply {
            compileSdk = versionCatalog.getIntVersion(COMPILE_SDK)
            defaultConfig {
                minSdk = versionCatalog.getIntVersion(MIN_SDK)
            }
            composeOptions {
                kotlinCompilerExtensionVersion = versionCatalog.getStringVersion(KOTLIN_COMPILER_EXT)
            }
            compileOptions {
                sourceCompatibility = JavaVersion.toVersion(versionCatalog.getStringVersion(JVM_TARGET))
                targetCompatibility = JavaVersion.toVersion(versionCatalog.getStringVersion(JVM_TARGET))
            }
        }

        tasks.withType<KotlinCompile>().configureEach {
            kotlinOptions {
                jvmTarget = versionCatalog.getStringVersion(JVM_TARGET)
            }
        }

        dependencies.apply {

            //Compose
            add(IMPL, platform(versionCatalog.getLibrary(ANDROIDX_COMPOSE)))
            add(IMPL, versionCatalog.getLibrary(ANDROIDX_COMPOSE_UI))
            add(IMPL, versionCatalog.getLibrary(ANDROIDX_COMPOSE_M3))

            //Tooling
            add(DEBUG_IMPL, versionCatalog.getLibrary(ANDROIDX_COMPOSE_UI_TOOLING))
        }
    }
}
