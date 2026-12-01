package com.example.parcial3.models;

public record Beneficiario(
        int id,
        String tipoBeneficiario,
        String institucionBeneficiario,
        String necesidadBeneficiario
) implements ConId {
}
