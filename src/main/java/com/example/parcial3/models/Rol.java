package com.example.parcial3.models;

// Un registro de la tabla Roles. Los campos se llaman igual que las columnas.
// La llave primaria se expone como "id".
public record Rol(
        int id,
        String nombreRol,
        String descripcionRol,
        String estadoRol
) implements ConId {
}
