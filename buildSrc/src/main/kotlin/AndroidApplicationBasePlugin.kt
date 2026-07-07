import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

// FIXED
class AndroidApplicationBasePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.pluginManager.apply("com.android.application")
        project.pluginManager.apply("org.jetbrains.kotlin.android")
        project.pluginManager.apply("org.jetbrains.kotlin.kapt")
        project.pluginManager.apply("blueb.code.quality.analysis")


        project.extensions.configure<ApplicationExtension> {
            configureAndroidDefaults(project)
            configJava()
            setupBuildVariants()
            setupFlavorBuildConfig()
        }
        // TODO make it inside extensions
        setupGoogleServicesPerFlavor(project)
    }
}
