package me.dmadouros.pastatus

import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.testApplication
import kotlin.test.Test
import kotlin.test.assertEquals

class RoutingTest {

    @Test
    fun testRoot() = testApplication {
        application {
            configurePaStatus()
        }
        client.get("/pa-status").apply {
            assertEquals(HttpStatusCode.OK, status)
            assertEquals(bodyAsText(), "Hello PA Status!")
        }
    }
}