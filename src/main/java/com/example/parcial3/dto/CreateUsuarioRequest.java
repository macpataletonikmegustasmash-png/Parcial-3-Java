package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateUsuarioRequest(
        @JsonProperty("ID_rol")
        @Min(value = 1, message = "El campo ID_rol es obligatorio")
        int idRol,
        @NotBlank(message = "El campo nombreUsuario es obligatorio")
        @Size(max = 50, message = "El campo nombreUsuario admite máximo 50 caracteres")
        String nombreUsuario,
        @NotBlank(message = "El campo apUsuario es obligatorio")
        @Size(max = 50, message = "El campo apUsuario admite máximo 50 caracteres")
        String apUsuario,
        @NotBlank(message = "El campo amUsuario es obligatorio")
        @Size(max = 50, message = "El campo amUsuario admite máximo 50 caracteres")
        String amUsuario,
        @NotBlank(message = "El campo correoUsuario es obligatorio")
        @Email(message = "El correo no es válido")
        @Size(max = 50, message = "El campo correoUsuario admite máximo 50 caracteres")
        String correoUsuario,
        String contrasenaUsuario,
        @NotBlank(message = "El campo telefonoUsuario es obligatorio")
        @Size(max = 15, message = "El campo telefonoUsuario admite máximo 15 caracteres")
        String telefonoUsuario,
        LocalDate fechaRegistroUsuario,
        @NotBlank(message = "El campo estadoUsuario es obligatorio")
        @Pattern(regexp = "activo|baja", message = "El estado debe ser activo o baja")
        String estadoUsuario
) {
}