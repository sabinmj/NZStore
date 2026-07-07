import org.gradle.api.Project

object Versioning {
    fun getVersionCode(project: Project): Int {
        val major = project.findProperty("version.major")?.toString()?.toIntOrNull() ?: 1
        val minor = project.findProperty("version.minor")?.toString()?.toIntOrNull() ?: 0
        val build = getBuildNumber()

        // Major * 10000000 + Minor * 100000 + Build
        // Allocates 100,000 for build number, 100 for minor.
        // Fits within Integer.MAX_VALUE (2B) for reasonable major versions (up to ~200).
        return major * 10000000 + minor * 100000 + build
    }

    fun getVersionName(project: Project): String {
        val major = project.findProperty("version.major")?.toString()?.toIntOrNull() ?: 1
        val minor = project.findProperty("version.minor")?.toString()?.toIntOrNull() ?: 0
        val build = getBuildNumber()

        return "$major.$minor.%02d".format(build)
    }

    private fun getBuildNumber(): Int {
        // GitLab Runner variable for pipeline internal ID (project scoped)
        System.getenv("CI_PIPELINE_IID")?.toIntOrNull()?.let { return it }
        // GitHub Actions variable for run number
        System.getenv("GITHUB_RUN_NUMBER")?.toIntOrNull()?.let { return it }

        return 1
    }
}
