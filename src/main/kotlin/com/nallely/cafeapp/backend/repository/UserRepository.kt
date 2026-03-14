package com.nallely.cafeapp.backend.repository

import com.nallely.cafeapp.backend.model.Usuario
import java.sql.DriverManager

class UserRepository {

    private val connection = DriverManager.getConnection(
        "jdbc:sqlserver://localhost:1433;databaseName=AppCafeDB",
        "cafeAdmin",
        "cafeapp123"
    )

    fun insertUser(usuario: Usuario): Boolean {
        val sql = "INSERT INTO Usuario (nombre, correo, contrasena) VALUES (?, ?, ?)"
        connection.prepareStatement(sql).use { stmt ->
            stmt.setString(1, usuario.nombre)
            stmt.setString(2, usuario.correo)
            stmt.setString(3, usuario.contrasena)
            return stmt.executeUpdate() > 0
        }
    }

    fun findByCorreo(correo: String): Usuario? {
        val sql = "SELECT * FROM Usuario WHERE correo = ?"
        connection.prepareStatement(sql).use { stmt ->
            stmt.setString(1, correo)
            val rs = stmt.executeQuery()
            return if (rs.next()) {
                Usuario(
                    id_usuario = rs.getInt("id_usuario"),
                    nombre = rs.getString("nombre"),
                    correo = rs.getString("correo"),
                    contrasena = rs.getString("contrasena")
                )
            } else null
        }
    }
}