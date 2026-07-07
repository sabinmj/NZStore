import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import com.android.build.api.dsl.CommonExtension
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinAndroidTarget

internal fun CommonAndroidExtension.setupBuildVariants() {
    when (this) {
        is ApplicationExtension -> setupAppVariants()
        is LibraryExtension -> setupLibraryVariants()
        else -> error("Unsupported Android module type: ${this::class.java.simpleName}")
    }
}


private fun ApplicationExtension.setupAppVariants() {
    buildTypes {
        getByName("debug") {
            isDebuggable = true
            isMinifyEnabled = false
        }
        // Removed conflicting preprod build type. preprod is handled via productFlavors.
        getByName("release") {
            isDebuggable = false
            isMinifyEnabled = true
        }
    }

    flavorDimensions += "environment"

    productFlavors {
        create("dev") {
            dimension = "environment"
            applicationIdSuffix = ".dev"
            versionNameSuffix = "-dev"
        }
        create("preprodEnv") {
            dimension = "environment"
            applicationIdSuffix = ".preprod"
            versionNameSuffix = "-preprod"
        }
        create("prod") {
            dimension = "environment"
        }
    }
}

private fun LibraryExtension.setupLibraryVariants() {
    buildTypes {
        getByName("debug") { isMinifyEnabled = false }
        getByName("release") { isMinifyEnabled = true }
    }

    // Most libraries don't need flavors.
    // They will match the App's flavor via build type.
}
