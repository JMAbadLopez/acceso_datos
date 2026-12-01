plugins {
    kotlin("jvm") version "1.9.23"
    application
}

group = "es.jmabad"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    val exposedVersion = "0.52.0"

    // Exposed Core: base functionality
    implementation("org.jetbrains.exposed:exposed-core:${exposedVersion}")

    // Exposed JDBC: connection and query execution
    implementation("org.jetbrains.exposed:exposed-jdbc:${exposedVersion}")

    // Exposed DAO: Data Access Object layer
    implementation("org.jetbrains.exposed:exposed-dao:${exposedVersion}")

    // Date/time type mapping (LocalDate, etc.)
    implementation("org.jetbrains.exposed:exposed-java-time:${exposedVersion}")

    // MySQL JDBC driver
    implementation("com.mysql:mysql-connector-j:8.4.0")

    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8")
}

application {
    mainClass.set("MainKt")
}

kotlin {
    jvmToolchain(17)
}
