package com.example.parcial3.dto;

// Lo que manda el cliente para crear o editar un registro de Categorias. No lleva id.
public record CreateCategoriaRequest(
        String nombreCategoria,
        String descripcionCategoria,
        String estadoCategoria
) {
}
