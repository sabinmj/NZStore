import org.gradle.api.Project
import com.android.build.api.dsl.CommonExtension

data class FlavorConfig(
    val baseUrl: String,
    val apiKey: String? = null,
    val otherSecret: String? = null,
    val isNativeLogin: Boolean = true,
    val webLoginUrl: String = ""
)

object Configurations {
    private val defaultConfigs = mapOf(
        "dev" to FlavorConfig("mallunz.sabinmj.com", "6b2e11c6d8138cd060f83fec2db9a58ff6bd32fc0b239030968f7add65bc09cd", webLoginUrl = "https://mallunzwebapp.sabinmj.com/login",isNativeLogin = true),
        "preprodEnv" to FlavorConfig("us-1037098170825.us-central1.run.app", "6b2e11c6d8138cd060f83fec2db9a58ff6bd32fc0b239030968f7add65bc09cd", webLoginUrl = "https://app-sigma-one-11.vercel.app/login"),
        "prod" to FlavorConfig("mallunz.sabinmj.com", "6b2e11c6d8138cd060f83fec2db9a58ff6bd32fc0b239030968f7add65bc09cd", webLoginUrl = "https://mallunz.sabinmj.com/login")
    )

    fun forFlavor(flavor: String): FlavorConfig {
        val ciBaseUrl = System.getenv("BASE_URL")
        val ciApiKey = System.getenv("API_KEY")
        val ciIsNativeLogin = System.getenv("IS_NATIVE_LOGIN")?.toBooleanStrictOrNull()
        val ciWebLoginUrl = System.getenv("WEB_LOGIN_URL")

        val flavorConfig = defaultConfigs[flavor] ?: error("No configuration for flavor: $flavor")
        return flavorConfig.copy(
            baseUrl = ciBaseUrl ?: flavorConfig.baseUrl,
            apiKey = ciApiKey ?: flavorConfig.apiKey,
            isNativeLogin = ciIsNativeLogin ?: flavorConfig.isNativeLogin,
            webLoginUrl = ciWebLoginUrl ?: flavorConfig.webLoginUrl
        )
    }
}

fun CommonAndroidExtension.setupFlavorBuildConfig() {
    productFlavors.forEach { flavor ->
        val config = Configurations.forFlavor(flavor.name)
        flavor.buildConfigField("String", "BASE_URL", "\"${config.baseUrl}\"")
        flavor.buildConfigField("String", "API_KEY", "\"${config.apiKey ?: ""}\"")
        flavor.buildConfigField("boolean", "IS_NATIVE_LOGIN", config.isNativeLogin.toString())
        flavor.buildConfigField("String", "WEB_LOGIN_URL", "\"${config.webLoginUrl}\"")
    }
}
