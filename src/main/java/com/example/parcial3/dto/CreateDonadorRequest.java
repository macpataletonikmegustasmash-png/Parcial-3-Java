package com.example.parcial3.dto;

// Lo que manda el cliente para crear o editar un registro de Donadores. No lleva id.
public record CreateDonadorRequest(
        String tipoDonador,
        String calleDonador,
        int numeroDonador,
        int cpDonador
) {
}
