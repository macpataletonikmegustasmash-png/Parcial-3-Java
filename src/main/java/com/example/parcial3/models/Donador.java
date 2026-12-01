package com.example.parcial3.models;

// Un registro de la tabla Donadores. Los campos se llaman igual que las columnas.
// La llave primaria se expone como "id".
public record Donador(
        int id,
        String tipoDonador,
        String calleDonador,
        int numeroDonador,
        int cpDonador
) implements ConId {
}
