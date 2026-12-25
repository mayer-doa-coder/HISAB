plugins {
    base
    id("com.android.application") version "9.2.1" apply false
    id("org.jetbrains.kotlin.jvm") version "2.2.10" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.10" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.2.10" apply false
}

val ktlint by configurations.creating {
    isCanBeConsumed = false
    isTransitive = false
    resolutionStrategy.activateDependencyLocking()
}

dependencyLocking {
    lockMode = LockMode.STRICT
}

dependencies {
    ktlint("com.pinterest.ktlint:ktlint-cli:1.7.1:all")
}

fun JavaExec.configureKtlint() {
    classpath = ktlint
    mainClass = "com.pinterest.ktlint.Main"
    args("*.gradle.kts", "*/build.gradle.kts", "app/src/**/*.kt", "domain/src/**/*.kt")
}

tasks.register<JavaExec>("ktlintCheck") {
    group = "verification"
    configureKtlint()
}

tasks.register<JavaExec>("ktlintFormat") {
    group = "formatting"
    configureKtlint()
    args("--format")
}

tasks.register<Exec>("checkTranslations") {
    group = "verification"
    description = "Require explicit Bangla and English app text in every source set."
    val python = if (System.getProperty("os.name").startsWith("Windows")) "python" else "python3"
    commandLine(python, rootProject.file("../scripts/check_android_translations.py"))
}

tasks.check {
    dependsOn("checkTranslations", "ktlintCheck", ":app:check", ":domain:check")
}
