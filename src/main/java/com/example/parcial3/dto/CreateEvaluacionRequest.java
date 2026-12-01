package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record CreateEvaluacionRequest(
        @JsonProperty("ID_donacion") int idDonacion,
        @JsonProperty("ID_beneficiario") int idBeneficiario,
        LocalDate fechaEvaluacion,
        String estadoFuncionamientoEvaluacion,
        String observacionesEvaluacion,
        int calificacionEvaluacion
) {
}
