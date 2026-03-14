package com.nallely.cafeapp.backend.model

data class LoginRequest(
    val correo: String,
    val contrasena: String
)