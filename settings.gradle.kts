pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        maven { url = uri("https://repo1.maven.org/maven2/") }
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenLocal()
        google()
        maven { url = uri("https://repo1.maven.org/maven2/") }
        maven {
            url = uri("https://maven.pkg.github.com/sabinmj/cmp-common-libs")
            credentials {
                username = System.getenv("GITHUB_ACTOR") ?: "sabinmj"
                password = System.getenv("GITHUB_TOKEN") ?: ""
            }
        }
    }
}

rootProject.name = "NZStore"
include(":app")
include(":features:home")