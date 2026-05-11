plugins {
    id("java")
    id("net.serenity-bdd.serenity-gradle-plugin") version "3.7.0"
}

group = "com.travelbooking"
version = "1.0.0"

repositories {
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    // Serenity BDD Core
    implementation("net.serenity-bdd:serenity-core:4.1.0")
    testImplementation("net.serenity-bdd:serenity-junit:4.1.0")
    testImplementation("net.serenity-bdd:serenity-cucumber:4.1.0")

    // Cucumber
    testImplementation("io.cucumber:cucumber-java:7.14.0")
    testImplementation("io.cucumber:cucumber-junit:7.14.0")

    // Selenium WebDriver
    implementation("org.seleniumhq.selenium:selenium-java:4.15.0")
    implementation("org.seleniumhq.selenium:selenium-support:4.15.0")

    // WebDriver Manager
    implementation("io.github.bonigarcia:webdrivermanager:5.6.2")

    // JUnit
    testImplementation("junit:junit:4.13.2")

    // Logging
    implementation("org.slf4j:slf4j-simple:2.0.9")
    implementation("org.slf4j:slf4j-api:2.0.9")

    // JSON for handling test data
    implementation("com.google.code.gson:gson:2.10.1")

    // Apache Commons for file operations
    implementation("org.apache.commons:commons-io:1.3.2")
}

tasks.test {
    useJUnit()
}