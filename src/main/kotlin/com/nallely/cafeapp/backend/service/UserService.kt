package com.nallely.cafeapp.backend.service

import com.nallely.cafeapp.backend.model.Usuario
import com.nallely.cafeapp.backend.repository.UserRepository
import java.security.MessageDigest

class UserService(private val userRepository: UserRepository) {

    // Registrar usuario
    fun register(nombre: String, correo: String, contrasena: String): Boolean {
        // Validación básica
        if (nombre.isBlank() || correo.isBlank() || contrasena.isBlank()) return false
        if (userRepository.findByCorreo(correo) != null) return false // correo ya existe

        // Hashear contraseña
        val hashedPassword = hashPassword(contrasena)

        // Crear usuario y guardar
        val usuario = Usuario(nombre = nombre, correo = correo, contrasena = hashedPassword)
        return userRepository.insertUser(usuario)
    }

    // Login
    fun login(correo: String, contrasena: String): Usuario? {
        val user = userRepository.findByCorreo(correo) ?: return null
        return if (user.contrasena == hashPassword(contrasena)) user else null
    }

    // Función para hash simple (SHA-256)
    private fun hashPassword(password: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(password.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}