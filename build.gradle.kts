plugins {
    kotlin("jvm") version "2.5.0"
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("io.cucumber:cucumber-java:8.1.0")
    testImplementation("io.cucumber:cucumber-junit-platform-engine:8.1.0")
    testImplementation("io.rest-assured:rest-assured:7.0.0")
    testImplementation("io.rest-assured:json-path:7.0.0")
    testImplementation("io.rest-assured:json-schema-validator:7.0.0")
    testImplementation("org.junit.platform:junit-platform-suite:6.1.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:6.1.3")
    testRuntimeOnly("org.slf4j:slf4j-simple:2.0.20")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
    providers.gradleProperty("api.baseUrl").orNull?.let {
        systemProperty("api.baseUrl", it)
    }
    providers.gradleProperty("cucumberTags").orNull?.let {
        systemProperty("cucumber.filter.tags", it)
    }
}
