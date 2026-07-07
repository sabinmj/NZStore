import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KmpApplicationBasePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        project.pluginManager.apply("com.android.application")
        project.pluginManager.apply("blueb.code.quality.analysis")
        // Note: We avoid applying org.jetbrains.kotlin.android as it conflicts with multiplatform

        project.extensions.configure<KotlinMultiplatformExtension> {
            applyDefaultHierarchyTemplate()

            androidTarget {
                // Application usually doesn't publish library variants like this, but we need androidTarget
            }
            iosX64()
            iosArm64()
            iosSimulatorArm64()

            sourceSets.apply {
                commonMain.dependencies {
                }
                androidMain.dependencies {
                }
                iosMain.dependencies {
                }
            }
        }

        project.extensions.configure<ApplicationExtension> {
            configureAndroidDefaults(project)
            configJava()
            setupBuildVariants()
            setupFlavorBuildConfig()
        }

        setupGoogleServicesPerFlavor(project)
    }
}
