package com.example.parcial3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCategoriaRequest(
        @NotBlank(message = "El campo nombreCategoria es obligatorio")
        @Size(max = 30, message = "El campo nombreCategoria admite máximo 30 caracteres")
        String nombreCategoria,
        @NotBlank(message = "El campo descripcionCategoria es obligatorio")
        @Size(max = 200, message = "El campo descripcionCategoria admite máximo 200 caracteres")
        String descripcionCategoria,
        @NotBlank(message = "El campo estadoCategoria es obligatorio")
        @Size(max = 20, message = "El campo estadoCategoria admite máximo 20 caracteres")
        String estadoCategoria
) {
}