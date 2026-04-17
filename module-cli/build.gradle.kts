plugins {
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":module-core")) // зависимость от module-core
    implementation("org.fusesource.jansi:jansi:2.4.2") // JAnsi для цветного вывода (опционально)
    testImplementation("junit:junit:4.13.2")
}

application {
    mainClass = "by.gstu.project.cli.App"
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(11)
    }
}
dependencies {
    implementation(project(":module-core"))
    implementation("org.fusesource.jansi:jansi:2.4.2")
    implementation("com.google.guava:guava:33.0.0-jre") // <-- добавь эту строку
    testImplementation("junit:junit:4.13.2")
}