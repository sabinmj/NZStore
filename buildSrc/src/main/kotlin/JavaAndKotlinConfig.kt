/**
 * Reusable object to configure Java and Kotlin compiler options
 * for both Application and Library modules.
 */


import org.gradle.api.JavaVersion
import org.gradle.api.plugins.ExtensionAware
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmCompilerOptions

internal fun CommonAndroidExtension.configJava() {
    // Java compile options (works for both Application & Library)
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    // Kotlin JVM target using new compilerOptions API
    (this as ExtensionAware).extensions
        .findByName("compilerOptions")
        ?.let { compilerOptions ->
            (compilerOptions as? KotlinJvmCompilerOptions)?.apply {
                jvmTarget.set(JvmTarget.JVM_21)
                allWarningsAsErrors.set(false) // optional
            }
        }
}
