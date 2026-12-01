import org.jetbrains.kotlin.gradle.ExperimentalJsTestDsl

plugins {
    kotlin("multiplatform") version "2.4.21"
    id("de.infix.testBalloon") version "1.2.0"
}

group = "ru.ought.kotx"
version = "0.0.1"

kotlin {
    js {
        browser {
            @OptIn(ExperimentalJsTestDsl::class)
            test {
                headless = true
                chromium()
            }
        }
    }

    sourceSets {
        jsMain.dependencies {
            implementation("ru.ought.kotx:kotx:0.0.1")
            api("org.jetbrains.kotlin-wrappers:kotlin-react:2026.9.0-19.2.8")
        }
        jsTest.dependencies {
            implementation("de.infix.testBalloon:testBalloon-framework-core:1.2.0")
            implementation("de.infix.testBalloon:testBalloon-integration-kotest-assertions:1.2.0")
            implementation("org.jetbrains.kotlin-wrappers:kotlin-react-dom:2026.9.0-19.2.8")
        }
    }
}
