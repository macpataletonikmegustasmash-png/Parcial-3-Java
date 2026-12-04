package com.example.parcial3.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateDonadorRequest(
        @NotBlank(message = "El campo tipoDonador es obligatorio")
        @Size(max = 30, message = "El campo tipoDonador admite máximo 30 caracteres")
        String tipoDonador,
        @NotBlank(message = "El campo calleDonador es obligatorio")
        @Size(max = 50, message = "El campo calleDonador admite máximo 50 caracteres")
        String calleDonador,
        int numeroDonador,
        @Min(value = 10000, message = "El código postal debe tener 5 dígitos")
        @Max(value = 99999, message = "El código postal debe tener 5 dígitos")
        int cpDonador
) {
}