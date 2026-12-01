package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record CreateReparacionRequest(
        @JsonProperty("ID_diagnostico") int idDiagnostico,
        LocalDate fechaInicioReparacion,
        LocalDate fechaTerminoReparacion,
        String descripcionReparacion,
        int costoEstimadoReparacion,
        Integer costoFinalReparacion,
        String estadoReparacion
) {
}
