plugins {
    id("java")
    id("de.eldoria.plugin-yml.bukkit") version "0.8.0"
    id("xyz.jpenilla.run-paper") version "3.0.0"
    id("com.gradleup.shadow") version "9.4.1"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://repo.faststats.dev/releases")
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")
    implementation("dev.faststats.metrics:bukkit:0.22.0")
}

tasks.test {
    useJUnitPlatform()
}

tasks.runServer {
    minecraftVersion("1.21.11")
}

tasks.shadowJar {
    addMultiReleaseAttribute = false
    relocate("dev.faststats", "${project.group}.lib.dev.faststats")
}

bukkit {
    main = "org.example.TestPlugin"
    foliaSupported = false
    apiVersion = "1.21"
    authors = listOf("Thorinwasher")
    name = rootProject.name
}