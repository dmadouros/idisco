plugins {
    alias(libs.plugins.kotlin.jvm)
}

group = "me.dmadouros"
version = "0.0.1"

dependencies {
    implementation(libs.ktor.server.core)

    testImplementation(libs.ktor.server.test.host)
    testImplementation(libs.kotlin.test.junit)
}
