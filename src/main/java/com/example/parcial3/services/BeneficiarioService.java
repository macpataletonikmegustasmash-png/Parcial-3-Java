package com.example.parcial3.services;

import com.example.parcial3.dto.CreateBeneficiarioRequest;
import com.example.parcial3.models.Beneficiario;
import com.example.parcial3.repositories.BeneficiarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica del módulo Beneficiarios: valida los datos y le pide al repository que los guarde en la base de datos.
@Service
public class BeneficiarioService extends ServicioBase {

    private final BeneficiarioRepository beneficiarioRepository;

    // Inyección por constructor
    public BeneficiarioService(BeneficiarioRepository beneficiarioRepository) {
        this.beneficiarioRepository = beneficiarioRepository;
    }

    public List<Beneficiario> listar() {
        return beneficiarioRepository.listar();
    }

    // Regresa null si no existe (el controller responde 404)
    public Beneficiario buscarPorId(int id) {
        return beneficiarioRepository.buscarPorId(id);
    }

    public Beneficiario crear(CreateBeneficiarioRequest datos) {
        validar(datos);
        return beneficiarioRepository.crear(datos);
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Beneficiario actualizar(int id, CreateBeneficiarioRequest datos) {
        if (beneficiarioRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return beneficiarioRepository.actualizar(id, datos);
    }

    // Revisa obligatorios; si algo falla responde 400
    private void validar(CreateBeneficiarioRequest datos) {
        exigirTexto(datos.tipoBeneficiario(), "tipoBeneficiario");
        exigirTexto(datos.institucionBeneficiario(), "institucionBeneficiario");
        exigirTexto(datos.necesidadBeneficiario(), "necesidadBeneficiario");
    }
}
