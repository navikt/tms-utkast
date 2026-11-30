import org.gradle.api.tasks.testing.logging.TestExceptionFormat

plugins {
    alias(managed.plugins.kotlin)
    alias(managed.plugins.tms.jarBundling)
    application
}

kotlin {
    jvmToolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

jarBundling {
    applicationName = "app"
    outputDirectory = "libs"
}

repositories {
    mavenCentral()
    maven {
        url = uri("https://github-package-registry-mirror.gc.nav.no/cached/maven-release")
    }
    mavenLocal()
}


dependencies {
    implementation(managed.bundles.database)
    implementation(managed.hikariCp)
    implementation(managed.kotlinLogging)
    implementation(managed.bundles.ktorServer)
    implementation(managed.ktor.serialization.jackson)
    implementation(managed.bundles.ktorClient)
    implementation(managed.logback.encoder)
    implementation(managed.tms.ktorTokenSupport.entraId.fetcher)
    implementation(managed.tms.ktorTokenSupport.userToken.exchange)
    implementation(managed.postgresql)
    implementation(managed.kotliQuery)
    implementation(managed.tms.commonLib.kubernetes)
    implementation(managed.tms.commonLib.observability)
    implementation(managed.tms.commonLib.postgres)
    implementation(managed.tms.commonLib.metrics)
    implementation(managed.tms.commonLib.utils)
    implementation(managed.tms.ktorTokenSupport.userToken.verification)
    implementation(managed.tms.commonLib.teamLogger )
    implementation(managed.micrometer.registry.prometheus)
    implementation(managed.bundles.jackson)
    implementation(managed.tms.kafka.application)
    implementation(managed.tms.ktorTokenSupport.entraId.verification )
    implementation(project(":lib"))

    testImplementation(managed.junit.launcher)
    testImplementation(managed.junit.api)
    testImplementation(managed.junit.engine)
    testImplementation(managed.mockk)
    testImplementation(managed.testContainers.postgresql)
    testImplementation(managed.kotest.runner)
    testImplementation(managed.kotest.assertion)
    testImplementation(managed.tms.ktorTokenSupport.userToken.verificationMock)
    testImplementation(managed.kotlinx.coroutines)
    testImplementation(managed.ktor.server.defaultHeaders)
    testImplementation(managed.ktor.test.clientMock)
    testImplementation(managed.ktor.test.server)
}

application {
    mainClass.set("no.nav.tms.utkast.ApplicationKt")
}

tasks {
    withType<Test> {
        useJUnitPlatform()
        testLogging {
            exceptionFormat = TestExceptionFormat.FULL
            events("passed", "skipped", "failed")
        }
    }
}

