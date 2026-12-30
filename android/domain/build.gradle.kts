import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("org.jetbrains.kotlin.jvm")
    jacoco
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

dependencyLocking {
    lockMode = LockMode.STRICT
}

configurations.configureEach {
    if (name in setOf("compileClasspath", "runtimeClasspath", "testCompileClasspath", "testRuntimeClasspath", "jacocoAgent")) {
        resolutionStrategy.activateDependencyLocking()
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}

tasks.processTestResources {
    from(rootProject.file("../research/fixtures")) {
        include("low-stock.csv", "arithmetic.csv", "business-days.csv")
    }
}
