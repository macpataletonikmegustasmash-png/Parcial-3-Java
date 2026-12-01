package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

// Lo que manda el cliente para crear o editar un registro de Historiales. No lleva id.
public record CreateHistorialRequest(
        @JsonProperty("ID_equipo") int idEquipo,
        LocalDate fechaMovimiento,
        String tipoMovimiento,
        String descripcionMovimiento,
        String ubicacionAnterior,
        String ubicacionNueva
) {
}
