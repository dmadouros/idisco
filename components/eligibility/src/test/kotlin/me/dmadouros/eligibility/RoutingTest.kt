package me.dmadouros.eligibility

import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.testApplication
import me.dmadouros.eligibility.configureEligibility
import kotlin.test.Test
import kotlin.test.assertEquals

class RoutingTest {

    @Test
    fun testRoot() = testApplication {
        application {
            configureEligibility()
        }
        client.get("/eligibility").apply {
            assertEquals(HttpStatusCode.OK, status)
            assertEquals(bodyAsText(), "Hello Eligibility!")
        }
    }
}