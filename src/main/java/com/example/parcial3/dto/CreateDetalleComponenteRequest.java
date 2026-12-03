package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;

public record CreateDetalleComponenteRequest(
        @JsonProperty("ID_componente")
        @Min(value = 1, message = "El campo ID_componente es obligatorio")
        int idComponente,
        @JsonProperty("ID_reparacion")
        @Min(value = 1, message = "El campo ID_reparacion es obligatorio")
        int idReparacion,
        @Min(value = 1, message = "La cantidad utilizada debe ser al menos 1")
        int cantidadUtilizadaDetalle,
        int costoUnitarioDetalle
) {
}
