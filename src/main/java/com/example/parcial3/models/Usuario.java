package com.example.parcial3.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

// Un registro de la tabla Usuarios, con los mismos nombres de columna que el script.
// @JsonIgnore: la contraseña (ya cifrada) nunca sale en las respuestas.
public record Usuario(
        int id,
        @JsonProperty("ID_rol") int idRol,
        String nombreUsuario,
        String apUsuario,
        String amUsuario,
        String correoUsuario,
        @JsonIgnore String contrasenaUsuario,
        String telefonoUsuario,
        LocalDate fechaRegistroUsuario,
        String estadoUsuario
) implements ConId {
}
