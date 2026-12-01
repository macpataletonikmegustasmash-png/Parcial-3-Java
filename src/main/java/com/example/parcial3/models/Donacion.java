package com.example.parcial3.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

// Un registro de la tabla Donaciones. Los campos se llaman igual que las columnas.
// La llave primaria se expone como "id" y cada llave foránea con el nombre de su columna (ID_...).
public record Donacion(
        int id,
        @JsonProperty("ID_donador") int idDonador,
        LocalDate fechaDonacion,
        String tipoEntregaDonacion,
        String observacionesDonacion,
        String estadoDonacion
) implements ConId {
}
