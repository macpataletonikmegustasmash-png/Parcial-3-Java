package com.example.parcial3.dto;

// Lo que manda el cliente para crear o editar un registro de Componentes. No lleva id.
public record CreateComponenteRequest(
        String nombreComponente,
        String marcaComponente,
        String modeloComponente,
        String descripcionComponente,
        int precioComponente,
        String existenciaComponente
) {
}