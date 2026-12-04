package com.example.parcial3.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateComponenteRequest(
        @NotBlank(message = "El campo nombreComponente es obligatorio")
        @Size(max = 50, message = "El campo nombreComponente admite máximo 50 caracteres")
        String nombreComponente,
        @NotBlank(message = "El campo marcaComponente es obligatorio")
        @Size(max = 30, message = "El campo marcaComponente admite máximo 30 caracteres")
        String marcaComponente,
        @NotBlank(message = "El campo modeloComponente es obligatorio")
        @Size(max = 30, message = "El campo modeloComponente admite máximo 30 caracteres")
        String modeloComponente,
        @Size(max = 200, message = "El campo descripcionComponente admite máximo 200 caracteres")
        String descripcionComponente,
        @Min(value = 0, message = "El precio no puede ser negativo")
        int precioComponente,
        @NotBlank(message = "El campo existenciaComponente es obligatorio")
        @Size(max = 20, message = "El campo existenciaComponente admite máximo 20 caracteres")
        @Pattern(regexp = "Disponible|Pocas piezas|Agotado", message = "La existencia debe ser Disponible, Pocas piezas o Agotado")
        String existenciaComponente
) {
}
