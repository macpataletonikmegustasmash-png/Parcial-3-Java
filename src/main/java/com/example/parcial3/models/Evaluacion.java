package com.example.parcial3.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record Evaluacion(
        int id,
        @JsonProperty("ID_donacion") int idDonacion,
        @JsonProperty("ID_beneficiario") int idBeneficiario,
        LocalDate fechaEvaluacion,
        String estadoFuncionamientoEvaluacion,
        String observacionesEvaluacion,
        int calificacionEvaluacion
) implements ConId {
}
