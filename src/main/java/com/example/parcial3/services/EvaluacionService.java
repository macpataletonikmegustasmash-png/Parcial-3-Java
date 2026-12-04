package com.example.parcial3.services;

import com.example.parcial3.dto.CreateEvaluacionRequest;
import com.example.parcial3.models.Evaluacion;
import com.example.parcial3.repositories.BeneficiarioRepository;
import com.example.parcial3.repositories.DonacionRepository;
import com.example.parcial3.repositories.EvaluacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionService extends ServicioBase {

    private final EvaluacionRepository evaluacionRepository;
    private final DonacionRepository donacionRepository;
    private final BeneficiarioRepository beneficiarioRepository;

    public EvaluacionService(EvaluacionRepository evaluacionRepository, DonacionRepository donacionRepository, BeneficiarioRepository beneficiarioRepository) {
        this.evaluacionRepository = evaluacionRepository;
        this.donacionRepository = donacionRepository;
        this.beneficiarioRepository = beneficiarioRepository;
    }

    public List<Evaluacion> listar() {
        return evaluacionRepository.listar();
    }

    public Evaluacion buscarPorId(int id) {
        Evaluacion evaluacion = evaluacionRepository.buscarPorId(id);
        exigirExiste(evaluacion, "No existe la evaluación " + id);
        return evaluacion;
    }

    public Evaluacion crear(CreateEvaluacionRequest datos) {
        validar(datos);
        return evaluacionRepository.crear(datos);
    }

    public Evaluacion actualizar(int id, CreateEvaluacionRequest datos) {
        buscarPorId(id);
        validar(datos);
        return evaluacionRepository.actualizar(id, datos);
    }

    private void validar(CreateEvaluacionRequest datos) {
        exigir(donacionRepository.buscarPorId(datos.idDonacion()) != null, "No existe la donación " + datos.idDonacion());
        exigir(beneficiarioRepository.buscarPorId(datos.idBeneficiario()) != null, "No existe el beneficiario " + datos.idBeneficiario());
    }
}
