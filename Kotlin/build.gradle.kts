plugins {
    kotlin("jvm") version "2.0.20"
    `maven-publish`
}

group = "io.github.ghosalmartin"
version = "0.1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

sourceSets.test {
    // The generator's expected output, compiled and exercised here.
    kotlin.srcDir("../Tests/KotlinLexiconTests/Resources")
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(17)
    explicitApi()
}

java {
    withSourcesJar()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "kotlin-lexicon"
            from(components["java"])
            pom {
                name.set("Kotlin Lexicon")
                description.set("Runtime for Kotlin code generated from a Lexicon: tags (L), their interfaces (I) and indexed tags (K).")
                url.set("https://github.com/ghosalmartin/Lexicon")
            }
        }
    }
}
