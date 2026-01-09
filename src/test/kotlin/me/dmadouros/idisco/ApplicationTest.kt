package me.dmadouros.idisco

import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.testApplication
import kotlin.test.Test
import kotlin.test.assertEquals

class ApplicationTest {

    @Test
    fun testRoot() = testApplication {
        application {
            module()
        }
        client.get("/").apply {
            assertEquals(HttpStatusCode.OK, status)
            assertEquals(bodyAsText(), "Hello Root!")
        }
    }

    @Test
    fun testPaStatus() = testApplication {
        application {
            module()
        }
        client.get("/pa-status").apply {
            assertEquals(HttpStatusCode.OK, status)
            assertEquals(bodyAsText(), "Hello PA Status!")
        }
    }

    @Test
    fun testEligibility() = testApplication {
        application {
            module()
        }
        client.get("/eligibility").apply {
            assertEquals(HttpStatusCode.OK, status)
            assertEquals(bodyAsText(), "Hello Eligibility!")
        }
    }
}