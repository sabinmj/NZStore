import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class CodeQualityAnalysisPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        if (project == project.rootProject) {
            project.tasks.register("runCodeQualityAnalysis") {
                group = "verification"
                description = "Runs all code quality analysis tasks and generates a report."

                doLast {
                    val report = project.subprojects.joinToString("\n") { subproject ->
                        val detektReport = subproject.file("build/reports/detekt/detekt.md")
                        if (detektReport.exists()) {
                            val debt = parseDebt(detektReport.readText())
                            val score = calculateScore(debt)
                            "## Module: ${subproject.name}\n\n" +
                            "### Detekt\n\n" +
                            "**Code Quality Score:** $score/100\n\n" +
                            "**Technical Debt:** $debt\n\n" +
                            "${parseReport(detektReport.readText())}\n\n"
                        } else {
                            "## Module: ${subproject.name}\n\n" +
                            "### Detekt\n\n" +
                            "No detekt report found.\n\n"
                        }
                    }
                    project.file("build/reports/code-quality-analysis.md").writeText(report)
                }
            }
            project.subprojects {
                val sub = this
                sub.pluginManager.apply("io.gitlab.arturbosch.detekt")
                sub.dependencies.add("detektPlugins", "io.gitlab.arturbosch.detekt:detekt-formatting:1.23.6")
                sub.extensions.configure<DetektExtension> {
                    config.from(sub.files("${sub.rootDir}/detekt.yml"))
                    buildUponDefaultConfig = true
                }
                sub.tasks.withType(io.gitlab.arturbosch.detekt.Detekt::class.java).configureEach {
                    reports {
                        xml.required.set(true)
                        html.required.set(true)
                        txt.required.set(true)
                        sarif.required.set(true)
                        md.required.set(true)
                    }
                }
                project.tasks.named("runCodeQualityAnalysis").configure {
                    dependsOn(sub.tasks.withType(io.gitlab.arturbosch.detekt.Detekt::class.java))
                }
            }
        }
    }

    private fun parseDebt(report: String): Int {
        val debtRegex = "Overall debt: (\\d+)h (\\d+)min".toRegex()
        val match = debtRegex.find(report)
        return if (match != null) {
            val (hours, minutes) = match.destructured
            hours.toInt() * 60 + minutes.toInt()
        } else {
            0
        }
    }

    private fun calculateScore(debt: Int): Int {
        val maxDebt = 1000 // 1000 minutes of debt = 0 score
        val score = 100 - (debt * 100 / maxDebt)
        return if (score < 0) 0 else score
    }

    private fun parseReport(report: String): String {
        return report.substringAfter("Overall debt:")
    }
}
