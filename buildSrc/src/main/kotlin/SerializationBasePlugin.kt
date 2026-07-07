import org.gradle.api.Plugin
import org.gradle.api.Project

class SerializationBasePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        // Apply Kotlin serialization plugin
        project.pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")
    }
}
