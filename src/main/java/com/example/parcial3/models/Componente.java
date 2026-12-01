package com.example.parcial3.models;

public record Componente(
        int id,
        String nombreComponente,
        String marcaComponente,
        String modeloComponente,
        String descripcionComponente,
        int precioComponente,
        String existenciaComponente
) implements ConId {
}