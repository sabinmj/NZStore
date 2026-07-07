plugins {
    `kotlin-dsl`
}

repositories {
    google()
    maven { url = uri("https://repo1.maven.org/maven2/") }
    gradlePluginPortal()
}

// Force specific versions to avoid KSP/KAPT conflicts
allprojects {
    configurations.all {
        resolutionStrategy {
            force("com.squareup:javapoet:1.13.0")
        }
    }
}

dependencies {
    implementation(libs.gradle) // AGP
    implementation(libs.kotlin.gradle.plugin) // Kotlin plugin
    implementation(libs.detekt.gradle.plugin)
    implementation(libs.ktlint.gradle)
    implementation(libs.dependency.check.gradle)
}


gradlePlugin {
    plugins {
        register("applicationBase") {
            id = "blueb.application.base"
            implementationClass = "AndroidApplicationBasePlugin"
        }
        register("adminApplicationBase") {
            id = "blueb.application.admin.base"
            implementationClass = "AndroidAdminApplicationBasePlugin"
        }
        register("libraryBase") {
            id = "blueb.library.base"
            implementationClass = "AndroidLibraryBasePlugin"
        }
        register("libraryComposePlugin") {
            id = "blueb.library.compose"
            implementationClass = "ComposeBasePlugin"
        }
        register("librarySerializationPlugin") {
            id = "blueb.serialization"
            implementationClass = "SerializationBasePlugin"
        }
        register("codeQualityAnalysis") {
            id = "blueb.code.quality.analysis"
            implementationClass = "CodeQualityAnalysisPlugin"
        }
        register("koinBase") {
            id = "blueb.koin.base"
            implementationClass = "KoinBasePlugin"
        }
        register("kmpLibrary") {
            id = "blueb.kmp.library"
            implementationClass = "KmpLibraryBasePlugin"
        }
        register("kmpApplication") {
            id = "blueb.kmp.application"
            implementationClass = "KmpApplicationBasePlugin"
        }
    }
}
