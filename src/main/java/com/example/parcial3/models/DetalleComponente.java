package com.example.parcial3.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DetalleComponente(
        int id,
        @JsonProperty("ID_componente") int idComponente,
        @JsonProperty("ID_reparacion") int idReparacion,
        int cantidadUtilizadaDetalle,
        int costoUnitarioDetalle
) implements ConId {
}
