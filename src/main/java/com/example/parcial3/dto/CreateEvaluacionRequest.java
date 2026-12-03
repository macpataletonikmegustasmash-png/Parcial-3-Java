package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateEvaluacionRequest(
        @JsonProperty("ID_donacion")
        @Min(value = 1, message = "El campo ID_donacion es obligatorio")
        int idDonacion,
        @JsonProperty("ID_beneficiario")
        @Min(value = 1, message = "El campo ID_beneficiario es obligatorio")
        int idBeneficiario,
        @NotNull(message = "El campo fechaEvaluacion es obligatorio")
        LocalDate fechaEvaluacion,
        @NotBlank(message = "El campo estadoFuncionamientoEvaluacion es obligatorio")
        @Size(max = 50, message = "El campo estadoFuncionamientoEvaluacion admite máximo 50 caracteres")
        String estadoFuncionamientoEvaluacion,
        @Size(max = 200, message = "El campo observacionesEvaluacion admite máximo 200 caracteres")
        String observacionesEvaluacion,
        @Min(value = 1, message = "La calificación debe ser del 1 al 10")
        @Max(value = 10, message = "La calificación debe ser del 1 al 10")
        int calificacionEvaluacion
) {
}
