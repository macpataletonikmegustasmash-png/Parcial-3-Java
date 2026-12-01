package com.example.parcial3.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record Solicitud(
        int id,
        @JsonProperty("ID_beneficiario") int idBeneficiario,
        LocalDate fechaSolicitud,
        String motivoSolicitud,
        String usoDestinadoSolicitud,
        String prioridadSolicitud,
        String estadoSolicitud,
        String observacionesSolicitud
) implements ConId {
}