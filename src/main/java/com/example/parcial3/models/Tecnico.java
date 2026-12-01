package com.example.parcial3.models;

public record Tecnico(
        int id,
        String especialidadTecnico,
        String disponibilidadTecnico
) implements ConId {
}