package com.example.parcial3.dto;

public record CreateBeneficiarioRequest(
        String tipoBeneficiario,
        String institucionBeneficiario,
        String necesidadBeneficiario
) {
}
