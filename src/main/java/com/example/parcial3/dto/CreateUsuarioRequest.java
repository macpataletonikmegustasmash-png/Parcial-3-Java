package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

// Lo que manda el formulario de usuario-form.html. Aquí la contraseña sí se recibe (en texto plano).
// fechaRegistroUsuario es opcional: si no viene, se usa la fecha de hoy.
public record CreateUsuarioRequest(
        @JsonProperty("ID_rol") int idRol,
        String nombreUsuario,
        String apUsuario,
        String amUsuario,
        String correoUsuario,
        String contrasenaUsuario,
        String telefonoUsuario,
        LocalDate fechaRegistroUsuario,
        String estadoUsuario
) {
}
