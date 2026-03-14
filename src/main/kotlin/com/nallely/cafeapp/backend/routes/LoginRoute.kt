package com.nallely.cafeapp.backend.routes

import com.nallely.cafeapp.backend.model.LoginRequest
import com.nallely.cafeapp.backend.repository.UserRepository
import com.nallely.cafeapp.backend.service.UserService
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.request.*
import io.ktor.server.routing.*
import io.ktor.http.*

fun Application.loginRoutes() {

    val userRepository = UserRepository()
    val userService = UserService(userRepository)

    routing {
        post("/login") {
            val request = call.receive<LoginRequest>()
            val user = userService.login(request.correo, request.contrasena)
            if (user != null) {
                call.respond(HttpStatusCode.OK, mapOf(
                    "message" to "Login exitoso",
                    "id_usuario" to user.id_usuario,
                    "nombre" to user.nombre
                ))
            } else {
                call.respond(HttpStatusCode.Unauthorized, mapOf("message" to "Usuario o contraseña incorrectos"))
            }
        }
    }
}