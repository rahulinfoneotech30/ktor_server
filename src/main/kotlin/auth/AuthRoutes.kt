package com.rahul.auth

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.authRoutes() {

    route("/auth") {

        // ✅ REGISTER
        post("/register") {
            try {
                val request = call.receive<RegisterRequest>()
                println("REGISTER REQUEST: $request")

                val hashed = PasswordHasher.hash(request.password)
                println("PASSWORD HASHED")

                val user = UserRepository.register(request.email, hashed)
                println("USER SAVED: $user")

                call.respond(HttpStatusCode.Created, user)

            } catch (e: Exception) {
                e.printStackTrace()
                call.respond(HttpStatusCode.InternalServerError, e.message ?: "error")
            }
        }


        // ✅ LOGIN
        post("/login") {
            val request = call.receive<LoginRequest>()

            val user = UserRepository.findByEmail(request.email)
                ?: return@post call.respond(HttpStatusCode.Unauthorized)

            if (!PasswordHasher.verify(request.password, user.passwordHash)) {
                call.respond(HttpStatusCode.Unauthorized)
                return@post
            }

            UserRepository.markLogin(request.email)

            val token = JwtConfig.generateToken(user.id)
            call.respond(AuthResponse(token, user.id))
        }
    }
}
