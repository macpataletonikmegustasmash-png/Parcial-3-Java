package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateReparacionRequest(
        @JsonProperty("ID_diagnostico")
        @Min(value = 1, message = "El campo ID_diagnostico es obligatorio")
        int idDiagnostico,
        @NotNull(message = "El campo fechaInicioReparacion es obligatorio")
        LocalDate fechaInicioReparacion,
        LocalDate fechaTerminoReparacion,
        @NotBlank(message = "El campo descripcionReparacion es obligatorio")
        @Size(max = 200, message = "El campo descripcionReparacion admite máximo 200 caracteres")
        String descripcionReparacion,
        int costoEstimadoReparacion,
        Integer costoFinalReparacion,
        @NotBlank(message = "El campo estadoReparacion es obligatorio")
        @Size(max = 20, message = "El campo estadoReparacion admite máximo 20 caracteres")
        String estadoReparacion
) {
}
