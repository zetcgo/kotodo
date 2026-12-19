plugins {
    kotlin("jvm") version "2.5.0"
    application
}

group = "io.zetcgo"
version = "0.0.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(25)
}

sourceSets {
    main {
        kotlin.setSrcDirs(listOf("src"))
    }
    test {
        kotlin.setSrcDirs(listOf("tests"))
    }
}

application {
    mainClass = "io.zetcgo.kotodo.EntrypointKt"
}

tasks.test {
    useJUnitPlatform()
}
