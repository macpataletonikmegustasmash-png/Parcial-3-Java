package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

// Lo que manda el cliente para crear o editar un registro de Equipos. No lleva id.
public record CreateEquipoRequest(
        @JsonProperty("ID_donacion") int idDonacion,
        @JsonProperty("ID_categoria") int idCategoria,
        int codigoInventarioEquipo,
        String marcaEquipo,
        String modeloEquipo,
        String numeroSerieEquipo,
        String procesadorEquipo,
        String memoriaRamEquipo,
        String almacenamientoEquipo,
        String osEquipo,
        LocalDate fechaRegistroEquipo,
        String estadoEquipo
) {
}
