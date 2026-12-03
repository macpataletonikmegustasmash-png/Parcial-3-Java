package com.example.parcial3.services;

import com.example.parcial3.dto.CreateEvaluacionRequest;
import com.example.parcial3.models.Evaluacion;
import com.example.parcial3.repositories.BeneficiarioRepository;
import com.example.parcial3.repositories.DonacionRepository;
import com.example.parcial3.repositories.EvaluacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica del módulo Evaluaciones: valida los datos y le pide al repository que los guarde en la base de datos.
@Service
public class EvaluacionService extends ServicioBase {

    private final EvaluacionRepository evaluacionRepository;
    private final DonacionRepository donacionRepository;
    private final BeneficiarioRepository beneficiarioRepository;

    // Inyección por constructor (también los repositories de las llaves foráneas para validarlas)
    public EvaluacionService(EvaluacionRepository evaluacionRepository, DonacionRepository donacionRepository, BeneficiarioRepository beneficiarioRepository) {
        this.evaluacionRepository = evaluacionRepository;
        this.donacionRepository = donacionRepository;
        this.beneficiarioRepository = beneficiarioRepository;
    }

    public List<Evaluacion> listar() {
        return evaluacionRepository.listar();
    }

    // Regresa null si no existe (el controller responde 404)
    public Evaluacion buscarPorId(int id) {
        return evaluacionRepository.buscarPorId(id);
    }

    public Evaluacion crear(CreateEvaluacionRequest datos) {
        validar(datos);
        return evaluacionRepository.crear(datos);
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Evaluacion actualizar(int id, CreateEvaluacionRequest datos) {
        if (evaluacionRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return evaluacionRepository.actualizar(id, datos);
    }

    // Revisa obligatorios y que las llaves foráneas existan (como una FOREIGN KEY); si algo falla responde 400
    private void validar(CreateEvaluacionRequest datos) {
        exigir(datos.fechaEvaluacion() != null, "El campo fechaEvaluacion es obligatorio");
        exigirTexto(datos.estadoFuncionamientoEvaluacion(), "estadoFuncionamientoEvaluacion");
        exigir(donacionRepository.buscarPorId(datos.idDonacion()) != null, "No existe el registro con ID_donacion " + datos.idDonacion());
        exigir(beneficiarioRepository.buscarPorId(datos.idBeneficiario()) != null, "No existe el registro con ID_beneficiario " + datos.idBeneficiario());
        exigir(datos.calificacionEvaluacion() >= 1 && datos.calificacionEvaluacion() <= 10,
                "La calificación debe ser del 1 al 10");
    }
}
