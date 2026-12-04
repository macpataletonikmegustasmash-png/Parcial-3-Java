package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateDiagnosticoRequest(
        @JsonProperty("ID_tecnico")
        @Min(value = 1, message = "El campo ID_tecnico es obligatorio")
        int idTecnico,
        @JsonProperty("ID_equipo")
        @Min(value = 1, message = "El campo ID_equipo es obligatorio")
        int idEquipo,
        @NotNull(message = "El campo fechaDiagnostico es obligatorio")
        LocalDate fechaDiagnostico,
        @NotBlank(message = "El campo problemaDiagnostico es obligatorio")
        @Size(max = 200, message = "El campo problemaDiagnostico admite máximo 200 caracteres")
        String problemaDiagnostico,
        @NotBlank(message = "El campo estadoDiagnostico es obligatorio")
        @Size(max = 20, message = "El campo estadoDiagnostico admite máximo 20 caracteres")
        String estadoDiagnostico,
        @NotBlank(message = "El campo reparacionDiagnostico es obligatorio")
        @Size(max = 100, message = "El campo reparacionDiagnostico admite máximo 100 caracteres")
        String reparacionDiagnostico,
        @Size(max = 200, message = "El campo observacionesDiagnostico admite máximo 200 caracteres")
        String observacionesDiagnostico
) {
}
