package me.dmadouros.pastatus

import io.ktor.server.application.Application
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

fun Application.configurePaStatus() {
    routing {
        get("/pa-status") {
            call.respondText("Hello PA Status!")
        }
    }
}
