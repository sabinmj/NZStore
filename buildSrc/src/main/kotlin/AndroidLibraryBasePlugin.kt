import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidLibraryBasePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.pluginManager.apply("com.android.library")
        project.pluginManager.apply("org.jetbrains.kotlin.android")
        project.pluginManager.apply("org.jetbrains.kotlin.kapt")
        project.pluginManager.apply("blueb.code.quality.analysis")

        project.extensions.configure<LibraryExtension> {
            configureAndroidDefaults(project)
            configJava()
            setupBuildVariants()
        }
    }
}
