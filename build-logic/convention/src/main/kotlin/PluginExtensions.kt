import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.provider.Provider

internal const val LIBS = "libs"
internal const val COMPILE_SDK = "compileSdk"
internal const val MIN_SDK = "minSdk"
internal const val JVM_TARGET = "jvmTarget"
internal const val KOTLIN_COMPILER_EXT = "kotlinCompilerExt"

internal const val ANDROID_LIBRARY = "android-library"
internal const val KOTLIN = "kotlin"
internal const val COMPOSE = "compose"

internal const val ANDROIDX_COMPOSE = "androidx.compose"
internal const val ANDROIDX_COMPOSE_UI = "androidx.compose.ui"
internal const val ANDROIDX_COMPOSE_M3 = "androidx.compose.material3"
internal const val ANDROIDX_COMPOSE_UI_TOOLING = "androidx.compose.ui.tooling"

internal const val IMPL = "implementation"
internal const val KAPT = "kapt"
internal const val DEBUG_IMPL = "debugImplementation"

internal fun VersionCatalog.getIntVersion(key: String): Int = findVersion(key).get().toString().toInt()

internal fun VersionCatalog.getStringVersion(key: String): String = findVersion(key).get().toString()

internal fun VersionCatalog.getPlugin(key: String): String = findPlugin(key).get().get().pluginId

internal fun VersionCatalog.getLibrary(key: String): Provider<MinimalExternalModuleDependency> = findLibrary(key).get()
