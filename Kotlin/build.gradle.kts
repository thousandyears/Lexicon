plugins {
    kotlin("multiplatform") version "2.0.20"
    `maven-publish`
}

// On JitPack, published as com.github.ghosalmartin.Lexicon at the version of the tag it builds; otherwise as
// io.github.ghosalmartin, at RELEASE_VERSION when the release job publishes a version to GitHub Packages.
val jitpack = System.getenv("JITPACK") == "true"
group = if (jitpack) "com.github.ghosalmartin.Lexicon" else "io.github.ghosalmartin"
version = System.getenv("RELEASE_VERSION") ?: System.getenv("VERSION")?.takeIf { jitpack } ?: "0.1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

kotlin {
    explicitApi()
    jvmToolchain(17)

    jvm()
    iosArm64()
    iosSimulatorArm64()
    macosArm64()

    sourceSets {
        commonTest {
            // The generator's expected output, compiled and exercised here.
            kotlin.srcDir("../Tests/KotlinLexiconTests/Resources")
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
}

publishing {
    // GitHub Packages, where the release job publishes each version: see .github/release.sh.
    repositories {
        maven("https://maven.pkg.github.com/ghosalmartin/Lexicon") {
            name = "GitHubPackages"
            credentials {
                username = System.getenv("GITHUB_ACTOR")
                password = System.getenv("GITHUB_TOKEN")
            }
        }
    }
    publications.withType<MavenPublication> {
        pom {
            name.set("Kotlin Lexicon")
            description.set("Runtime for Kotlin code generated from a Lexicon: tags (L), their interfaces (I) and indexed tags (K).")
            url.set("https://github.com/ghosalmartin/Lexicon")
        }
    }
}
