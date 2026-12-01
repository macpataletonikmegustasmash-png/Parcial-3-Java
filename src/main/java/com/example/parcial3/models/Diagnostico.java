package com.example.parcial3.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record Diagnostico(
        int id,
        @JsonProperty("ID_tecnico") int idTecnico,
        @JsonProperty("ID_equipo") int idEquipo,
        LocalDate fechaDiagnostico,
        String problemaDiagnostico,
        String estadoDiagnostico,
        String reparacionDiagnostico,
        String observacionesDiagnostico
) implements ConId {
}
