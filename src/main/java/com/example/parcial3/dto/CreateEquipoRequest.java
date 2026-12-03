package com.example.parcial3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateEquipoRequest(
        @JsonProperty("ID_donacion")
        @Min(value = 1, message = "El campo ID_donacion es obligatorio")
        int idDonacion,
        @JsonProperty("ID_categoria")
        @Min(value = 1, message = "El campo ID_categoria es obligatorio")
        int idCategoria,
        int codigoInventarioEquipo,
        @NotBlank(message = "El campo marcaEquipo es obligatorio")
        @Size(max = 30, message = "El campo marcaEquipo admite máximo 30 caracteres")
        String marcaEquipo,
        @NotBlank(message = "El campo modeloEquipo es obligatorio")
        @Size(max = 30, message = "El campo modeloEquipo admite máximo 30 caracteres")
        String modeloEquipo,
        @NotBlank(message = "El campo numeroSerieEquipo es obligatorio")
        @Size(max = 30, message = "El campo numeroSerieEquipo admite máximo 30 caracteres")
        String numeroSerieEquipo,
        @NotBlank(message = "El campo procesadorEquipo es obligatorio")
        @Size(max = 30, message = "El campo procesadorEquipo admite máximo 30 caracteres")
        String procesadorEquipo,
        @NotBlank(message = "El campo memoriaRamEquipo es obligatorio")
        @Size(max = 30, message = "El campo memoriaRamEquipo admite máximo 30 caracteres")
        String memoriaRamEquipo,
        @NotBlank(message = "El campo almacenamientoEquipo es obligatorio")
        @Size(max = 10, message = "El campo almacenamientoEquipo admite máximo 10 caracteres")
        String almacenamientoEquipo,
        @NotBlank(message = "El campo osEquipo es obligatorio")
        @Size(max = 30, message = "El campo osEquipo admite máximo 30 caracteres")
        String osEquipo,
        @NotNull(message = "El campo fechaRegistroEquipo es obligatorio")
        LocalDate fechaRegistroEquipo,
        @NotBlank(message = "El campo estadoEquipo es obligatorio")
        @Size(max = 30, message = "El campo estadoEquipo admite máximo 30 caracteres")
        String estadoEquipo
) {
}