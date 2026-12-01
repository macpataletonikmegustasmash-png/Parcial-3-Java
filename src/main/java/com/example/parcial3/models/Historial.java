package com.example.parcial3.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

// Un registro de la tabla Historiales. Los campos se llaman igual que las columnas.
// La llave primaria se expone como "id" y cada llave foránea con el nombre de su columna (ID_...).
public record Historial(
        int id,
        @JsonProperty("ID_equipo") int idEquipo,
        LocalDate fechaMovimiento,
        String tipoMovimiento,
        String descripcionMovimiento,
        String ubicacionAnterior,
        String ubicacionNueva
) implements ConId {
}
