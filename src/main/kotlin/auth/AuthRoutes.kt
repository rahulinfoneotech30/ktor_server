package com.rahul.auth

import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.authRoutes() {

    route("/auth") {

        post("/login") {
            val request = call.receive<LoginRequest>()

            if (request.email == "test@gmail.com" && request.password == "123456") {

                val token = JwtConfig.generateToken(userId = "1")

                call.respond(LoginResponse(token))
            } else {
                call.respond(HttpStatusCode.Unauthorized, "Invalid credentials")
            }
        }
    }
}
