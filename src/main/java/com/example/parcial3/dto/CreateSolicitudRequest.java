package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateSolicitudRequest(
        @JsonProperty("ID_beneficiario")
        @Min(value = 1, message = "El campo ID_beneficiario es obligatorio")
        int idBeneficiario,
        @NotNull(message = "El campo fechaSolicitud es obligatorio")
        LocalDate fechaSolicitud,
        @NotBlank(message = "El campo motivoSolicitud es obligatorio")
        @Size(max = 200, message = "El campo motivoSolicitud admite máximo 200 caracteres")
        String motivoSolicitud,
        @NotBlank(message = "El campo usoDestinadoSolicitud es obligatorio")
        @Size(max = 30, message = "El campo usoDestinadoSolicitud admite máximo 30 caracteres")
        String usoDestinadoSolicitud,
        @NotBlank(message = "El campo prioridadSolicitud es obligatorio")
        @Size(max = 20, message = "El campo prioridadSolicitud admite máximo 20 caracteres")
        String prioridadSolicitud,
        @NotBlank(message = "El campo estadoSolicitud es obligatorio")
        @Size(max = 20, message = "El campo estadoSolicitud admite máximo 20 caracteres")
        String estadoSolicitud,
        @Size(max = 200, message = "El campo observacionesSolicitud admite máximo 200 caracteres")
        String observacionesSolicitud
) {
}
