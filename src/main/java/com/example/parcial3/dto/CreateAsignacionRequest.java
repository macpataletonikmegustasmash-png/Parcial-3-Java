package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record CreateAsignacionRequest(
        @JsonProperty("ID_solicitud") int idSolicitud,
        LocalDate fechaAsignacion,
        LocalDate fechaEntregaAsignacion,
        String condicionesEntregaAsignacion,
        String estadoAsignacion
) {
}
