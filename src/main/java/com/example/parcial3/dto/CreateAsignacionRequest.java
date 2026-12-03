package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateAsignacionRequest(
        @JsonProperty("ID_solicitud")
        @Min(value = 1, message = "El campo ID_solicitud es obligatorio")
        int idSolicitud,
        @NotNull(message = "El campo fechaAsignacion es obligatorio")
        LocalDate fechaAsignacion,
        LocalDate fechaEntregaAsignacion,
        @NotBlank(message = "El campo condicionesEntregaAsignacion es obligatorio")
        @Size(max = 50, message = "El campo condicionesEntregaAsignacion admite máximo 50 caracteres")
        String condicionesEntregaAsignacion,
        @NotBlank(message = "El campo estadoAsignacion es obligatorio")
        @Size(max = 20, message = "El campo estadoAsignacion admite máximo 20 caracteres")
        String estadoAsignacion
) {
}
