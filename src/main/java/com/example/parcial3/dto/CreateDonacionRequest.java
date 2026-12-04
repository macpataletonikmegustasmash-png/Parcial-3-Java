package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateDonacionRequest(
        @JsonProperty("ID_donador")
        @Min(value = 1, message = "El campo ID_donador es obligatorio")
        int idDonador,
        @NotNull(message = "El campo fechaDonacion es obligatorio")
        LocalDate fechaDonacion,
        @NotBlank(message = "El campo tipoEntregaDonacion es obligatorio")
        @Size(max = 30, message = "El campo tipoEntregaDonacion admite máximo 30 caracteres")
        String tipoEntregaDonacion,
        @Size(max = 200, message = "El campo observacionesDonacion admite máximo 200 caracteres")
        String observacionesDonacion,
        @NotBlank(message = "El campo estadoDonacion es obligatorio")
        @Size(max = 20, message = "El campo estadoDonacion admite máximo 20 caracteres")
        String estadoDonacion
) {
}