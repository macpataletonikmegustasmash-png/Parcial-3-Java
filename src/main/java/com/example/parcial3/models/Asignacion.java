package com.example.parcial3.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record Asignacion(
        int id,
        @JsonProperty("ID_solicitud") int idSolicitud,
        LocalDate fechaAsignacion,
        LocalDate fechaEntregaAsignacion,
        String condicionesEntregaAsignacion,
        String estadoAsignacion
) implements ConId {
}
