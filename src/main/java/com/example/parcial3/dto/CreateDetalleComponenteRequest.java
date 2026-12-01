package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CreateDetalleComponenteRequest(
        @JsonProperty("ID_componente") int idComponente,
        @JsonProperty("ID_reparacion") int idReparacion,
        int cantidadUtilizadaDetalle,
        int costoUnitarioDetalle
) {
}
