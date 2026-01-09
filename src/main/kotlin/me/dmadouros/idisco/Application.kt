package me.dmadouros.idisco

import io.ktor.server.application.Application
import io.ktor.server.netty.EngineMain
import me.dmadouros.eligibility.configureEligibility
import me.dmadouros.pastatus.configurePaStatus

fun main(args: Array<String>) = EngineMain.main(args)

fun Application.module() {
    configureRouting()
     configurePaStatus()
     configureEligibility()
}
