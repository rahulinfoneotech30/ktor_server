package com.rahul.user

import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get

fun Route.userRoutes() {

    authenticate("auth-jwt") {
        get("/profile") {
            val principal = call.principal<JWTPrincipal>()
            val userId = principal!!
                .payload
                .getClaim("userId")
                .asString()

            call.respond(
                mapOf(
                    "userId" to userId,
                    "message" to "Authorized ✅"
                )
            )
        }
    }

}
