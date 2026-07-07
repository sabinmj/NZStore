import org.gradle.api.Plugin
import org.gradle.api.Project

class ComposeBasePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        // Apply the base Android Library setup
        project.pluginManager.apply("blueb.library.base")

        // Apply Compose + KSP plugins
        project.pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        project.pluginManager.apply("com.google.devtools.ksp")

        // Optional: if you want to enforce some compose compiler configs globally
        project.extensions.findByName("android")?.let { ext ->
            (ext as? com.android.build.api.dsl.LibraryExtension)?.apply {
                buildFeatures.compose = true
            }
        }
    }
}
