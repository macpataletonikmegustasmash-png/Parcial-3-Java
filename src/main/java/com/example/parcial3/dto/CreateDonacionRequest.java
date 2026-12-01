package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

// Lo que manda el cliente para crear o editar un registro de Donaciones. No lleva id.
public record CreateDonacionRequest(
        @JsonProperty("ID_donador") int idDonador,
        LocalDate fechaDonacion,
        String tipoEntregaDonacion,
        String observacionesDonacion,
        String estadoDonacion
) {
}
