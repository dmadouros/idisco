package me.dmadouros.eligibility

import io.ktor.server.application.Application
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

fun Application.configureEligibility() {
    routing {
        get("/eligibility") {
            call.respondText("Hello Eligibility!")
        }
    }
}
