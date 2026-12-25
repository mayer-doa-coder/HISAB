plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "io.github.mayerdoacoder.hisab"
    compileSdk = 36

    defaultConfig {
        applicationId = "io.github.mayerdoacoder.hisab"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0-dev"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
        }
        create("preview") {
            applicationIdSuffix = ".preview"
            isDebuggable = true
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    // Debug and release share the enrollment gate. Only preview supplies a simulated shop.
    listOf("debug", "release").forEach { name ->
        sourceSets
            .getByName(name)
            .kotlin.directories
            .add("src/standard/kotlin")
    }
    testBuildType = "preview"

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        abortOnError = true
        checkReleaseBuilds = true
    }
}

dependencyLocking {
    lockMode = LockMode.STRICT
}

configurations.configureEach {
    if (name.endsWith("CompileClasspath") || name.endsWith("RuntimeClasspath")) {
        resolutionStrategy.activateDependencyLocking()
    }
}

dependencies {
    implementation(project(":domain"))
    implementation("androidx.activity:activity-compose:1.12.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("androidx.compose.material3:material3:1.4.0")
    implementation("androidx.navigation3:navigation3-runtime:1.0.1")
    implementation("androidx.navigation3:navigation3-ui:1.0.1")
    add("previewImplementation", "androidx.compose.ui:ui-tooling-preview:1.9.5")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4:1.9.5")
    androidTestImplementation("androidx.test:runner:1.7.0")
}
