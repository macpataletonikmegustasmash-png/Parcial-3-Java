package com.example.parcial3.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record Reparacion(
        int id,
        @JsonProperty("ID_diagnostico") int idDiagnostico,
        LocalDate fechaInicioReparacion,
        LocalDate fechaTerminoReparacion,
        String descripcionReparacion,
        int costoEstimadoReparacion,
        Integer costoFinalReparacion,
        String estadoReparacion
) implements ConId {
}
