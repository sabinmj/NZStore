import org.gradle.api.Project
import java.io.File

fun setupGoogleServicesPerFlavor(project: Project) {
    val flavors = listOf("dev", "preprodEnv", "prod")
    with(project) {
        afterEvaluate {
            flavors.forEach { flavor ->
                val flavorCap = flavor.replaceFirstChar { it.uppercase() }

                val copyTaskName = "copyGoogleServices${flavorCap}"
                val preBuildTaskName = "pre${flavorCap}Build"

                val folderName = if (flavor == "preprodEnv") "preprod" else flavor
                val src = File(rootDir, "firebase/$folderName/google-services.json")
                val destDir = File(projectDir, "src/$flavor")

                tasks.register(copyTaskName) {
                    doLast {
                        if (src.exists()) {
                            val dest = File(destDir, "google-services.json")
                            destDir.mkdirs()
                            src.copyTo(dest, overwrite = true)
                            println("✅ Copied google-services.json for flavor: $flavor → ${dest.path}")
                        } else {
                            println("⚠️ google-services.json not found for flavor: $flavor (expected at: ${src.path})")
                        }
                    }
                }

                // Attach the copy task to that flavor’s preBuild
                tasks.matching { it.name == preBuildTaskName }.configureEach {
                    dependsOn(copyTaskName)
                }
            }
        }
    }
}