package com.example.parcial3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateBeneficiarioRequest(
        @NotBlank(message = "El campo tipoBeneficiario es obligatorio")
        @Size(max = 30, message = "El campo tipoBeneficiario admite máximo 30 caracteres")
        String tipoBeneficiario,
        @NotBlank(message = "El campo institucionBeneficiario es obligatorio")
        @Size(max = 50, message = "El campo institucionBeneficiario admite máximo 50 caracteres")
        String institucionBeneficiario,
        @NotBlank(message = "El campo necesidadBeneficiario es obligatorio")
        @Size(max = 200, message = "El campo necesidadBeneficiario admite máximo 200 caracteres")
        String necesidadBeneficiario
) {
}
