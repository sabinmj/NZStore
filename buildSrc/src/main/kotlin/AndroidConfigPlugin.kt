import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Project

/**
 * Configure common Android settings like compileSdk and defaultConfig
 * Works for both Application and Library modules
 */
internal fun CommonAndroidExtension.configureAndroidDefaults(project: Project) {
    compileSdk = ProjectConfig.compileSdk

    when (this) {
        is ApplicationExtension -> defaultConfig {
            minSdk = ProjectConfig.minSdk
            targetSdk = ProjectConfig.targetSdk
            versionCode = Versioning.getVersionCode(project)
            versionName = Versioning.getVersionName(project)
            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            // Application modules should usually define their own flavors,
            // but if they don't, we can provide a default strategy for transitive deps.
            missingDimensionStrategy("environment", "prod")
        }
        is LibraryExtension -> defaultConfig {
            minSdk = ProjectConfig.minSdk
            // Most libraries don't have flavors, but they need to know what to pick
            // when depending on libraries that DO have flavors (like dev-settings).
            missingDimensionStrategy("environment", "prod")
        }
        else -> throw IllegalStateException("Unsupported Android module type")
    }

    buildFeatures {
        buildConfig = true
    }
}
