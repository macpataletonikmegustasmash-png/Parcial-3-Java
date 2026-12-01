package com.example.parcial3.models;

// Un registro de la tabla Categorias. Los campos se llaman igual que las columnas.
// La llave primaria se expone como "id".
public record Categoria(
        int id,
        String nombreCategoria,
        String descripcionCategoria,
        String estadoCategoria
) implements ConId {
}
