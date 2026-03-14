package com.nallely.cafeapp.backend.routes

import com.nallely.cafeapp.backend.model.RegisterRequest
import com.nallely.cafeapp.backend.repository.UserRepository
import com.nallely.cafeapp.backend.service.UserService
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.request.*
import io.ktor.server.routing.*
import io.ktor.http.*

fun Application.registerRoutes() {

    val userRepository = UserRepository()
    val userService = UserService(userRepository)

    routing {
        post("/register") {
            val request = call.receive<RegisterRequest>()
            val success = userService.register(request.nombre, request.correo, request.contrasena)
            if (success) {
                call.respond(HttpStatusCode.Created, mapOf("message" to "Usuario registrado correctamente"))
            } else {
                call.respond(HttpStatusCode.Conflict, mapOf("message" to "Error: correo ya existe o datos inválidos"))
            }
        }
    }
}