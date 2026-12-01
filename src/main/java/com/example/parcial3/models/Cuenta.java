package com.example.parcial3.models;

import java.time.LocalDate;

// La cuenta con la que se inicia sesión (la lee UsuarioRepository de la base de datos).
// Antes se llamaba Usuario; se renombró para que el módulo Usuarios use ese nombre con las columnas finales.
public record Cuenta(
        int id,
        String nombreUsuario,
        String correo,
        String contrasenaUsuario,
        String telefono,
        LocalDate fechaRegistro,
        String estado,
        String rol
) {
}