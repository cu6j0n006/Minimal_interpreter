plugins {
    id("java")
    id("antlr")
}

group = "fr.univ_amu.l3mi"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.12.0")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.assertj:assertj-core:3.27.2")
    antlr("org.antlr:antlr4:4.13.2")
    testImplementation("org.apache.commons:commons-exec:1.4.0")
    testImplementation("org.assertj:assertj-core:3.27.2")
    testImplementation("org.junit.jupiter:junit-jupiter-params:5.12.0")
}



tasks.generateGrammarSource {
    arguments = arguments + listOf("-visitor")
}



tasks.test {
    useJUnitPlatform()
}