package com.example.parcial3.dto;

// Lo que manda el cliente para crear o editar un registro de Roles. No lleva id.
public record CreateRolRequest(
        String nombreRol,
        String descripcionRol,
        String estadoRol
) {
}
