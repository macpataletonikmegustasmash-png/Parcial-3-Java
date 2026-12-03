package com.example.parcial3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTecnicoRequest(
        @NotBlank(message = "El campo especialidadTecnico es obligatorio")
        @Size(max = 30, message = "El campo especialidadTecnico admite máximo 30 caracteres")
        String especialidadTecnico,
        @NotBlank(message = "El campo disponibilidadTecnico es obligatorio")
        @Size(max = 20, message = "El campo disponibilidadTecnico admite máximo 20 caracteres")
        String disponibilidadTecnico
) {
}
