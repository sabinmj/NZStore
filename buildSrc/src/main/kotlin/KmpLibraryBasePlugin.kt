import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KmpLibraryBasePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        project.pluginManager.apply("com.android.library")
        project.pluginManager.apply("blueb.code.quality.analysis")

        project.extensions.configure<KotlinMultiplatformExtension> {
            applyDefaultHierarchyTemplate()

            androidTarget {
            }
            iosX64()
            iosArm64()
            iosSimulatorArm64()

            sourceSets.apply {
                commonMain.dependencies {
                    // dependencies are usually added in build.gradle.kts
                }
                androidMain.dependencies {
                }
                iosMain.dependencies {
                }
            }
        }

        project.extensions.configure<LibraryExtension> {
            configureAndroidDefaults(project)
            configJava()
            setupBuildVariants()
        }
    }
}
