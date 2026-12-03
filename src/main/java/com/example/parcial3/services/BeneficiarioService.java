package com.example.parcial3.services;

import com.example.parcial3.dto.CreateBeneficiarioRequest;
import com.example.parcial3.models.Beneficiario;
import com.example.parcial3.repositories.BeneficiarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BeneficiarioService extends ServicioBase {

    private final BeneficiarioRepository beneficiarioRepository;

    public BeneficiarioService(BeneficiarioRepository beneficiarioRepository) {
        this.beneficiarioRepository = beneficiarioRepository;
    }

    public List<Beneficiario> listar() {
        return beneficiarioRepository.listar();
    }

    public Beneficiario buscarPorId(int id) {
        Beneficiario beneficiario = beneficiarioRepository.buscarPorId(id);
        exigirExiste(beneficiario, "No existe el beneficiario " + id);
        return beneficiario;
    }

    public Beneficiario crear(CreateBeneficiarioRequest datos) {
        return beneficiarioRepository.crear(datos);
    }

    public Beneficiario actualizar(int id, CreateBeneficiarioRequest datos) {
        buscarPorId(id);
        return beneficiarioRepository.actualizar(id, datos);
    }
}
