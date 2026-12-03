package com.example.parcial3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateRolRequest(
        @NotBlank(message = "El campo nombreRol es obligatorio")
        @Size(max = 30, message = "El campo nombreRol admite máximo 30 caracteres")
        String nombreRol,
        @NotBlank(message = "El campo descripcionRol es obligatorio")
        @Size(max = 200, message = "El campo descripcionRol admite máximo 200 caracteres")
        String descripcionRol,
        @NotBlank(message = "El campo estadoRol es obligatorio")
        @Size(max = 20, message = "El campo estadoRol admite máximo 20 caracteres")
        String estadoRol
) {
}