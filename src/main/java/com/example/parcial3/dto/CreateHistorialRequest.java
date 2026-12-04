package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateHistorialRequest(
        @JsonProperty("ID_equipo")
        @Min(value = 1, message = "El campo ID_equipo es obligatorio")
        int idEquipo,
        @NotNull(message = "El campo fechaMovimiento es obligatorio")
        LocalDate fechaMovimiento,
        @NotBlank(message = "El campo tipoMovimiento es obligatorio")
        @Size(max = 30, message = "El campo tipoMovimiento admite máximo 30 caracteres")
        String tipoMovimiento,
        @NotBlank(message = "El campo descripcionMovimiento es obligatorio")
        @Size(max = 200, message = "El campo descripcionMovimiento admite máximo 200 caracteres")
        String descripcionMovimiento,
        @NotBlank(message = "El campo ubicacionAnterior es obligatorio")
        @Size(max = 50, message = "El campo ubicacionAnterior admite máximo 50 caracteres")
        String ubicacionAnterior,
        @NotBlank(message = "El campo ubicacionNueva es obligatorio")
        @Size(max = 50, message = "El campo ubicacionNueva admite máximo 50 caracteres")
        String ubicacionNueva
) {
}