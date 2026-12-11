plugins {
    kotlin("multiplatform") version "2.0.20"
    `maven-publish`
}

group = "io.github.ghosalmartin"
version = "0.1.0-SNAPSHOT"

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
    publications.withType<MavenPublication> {
        pom {
            name.set("Kotlin Lexicon")
            description.set("Runtime for Kotlin code generated from a Lexicon: tags (L), their interfaces (I) and indexed tags (K).")
            url.set("https://github.com/ghosalmartin/Lexicon")
        }
    }
}
