package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record CreateSolicitudRequest(
        @JsonProperty("ID_beneficiario") int idBeneficiario,
        LocalDate fechaSolicitud,
        String motivoSolicitud,
        String usoDestinadoSolicitud,
        String prioridadSolicitud,
        String estadoSolicitud,
        String observacionesSolicitud
) {
}