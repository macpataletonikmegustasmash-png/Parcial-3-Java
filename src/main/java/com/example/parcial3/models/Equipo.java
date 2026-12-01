package com.example.parcial3.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

// Un registro de la tabla Equipos. Los campos se llaman igual que las columnas.
// La llave primaria se expone como "id" y cada llave foránea con el nombre de su columna (ID_...).
public record Equipo(
        int id,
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
) implements ConId {
}
