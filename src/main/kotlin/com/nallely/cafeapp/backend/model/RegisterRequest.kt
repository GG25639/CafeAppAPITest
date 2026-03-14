package com.nallely.cafeapp.backend.model

data class RegisterRequest(
    val nombre: String,
    val correo: String,
    val contrasena: String
)
