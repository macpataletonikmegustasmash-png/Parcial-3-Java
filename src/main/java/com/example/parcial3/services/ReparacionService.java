package com.example.parcial3.services;

import com.example.parcial3.dto.CreateReparacionRequest;
import com.example.parcial3.models.Reparacion;
import com.example.parcial3.repositories.DiagnosticoRepository;
import com.example.parcial3.repositories.ReparacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReparacionService extends ServicioBase {

    private final ReparacionRepository reparacionRepository;
    private final DiagnosticoRepository diagnosticoRepository;

    public ReparacionService(ReparacionRepository reparacionRepository, DiagnosticoRepository diagnosticoRepository) {
        this.reparacionRepository = reparacionRepository;
        this.diagnosticoRepository = diagnosticoRepository;
    }

    public List<Reparacion> listar() {
        return reparacionRepository.listar();
    }

    public Reparacion buscarPorId(int id) {
        Reparacion reparacion = reparacionRepository.buscarPorId(id);
        exigirExiste(reparacion, "No existe la reparación " + id);
        return reparacion;
    }

    public List<Reparacion> listarPorDiagnostico(int idDiagnostico) {
        exigirExiste(diagnosticoRepository.buscarPorId(idDiagnostico), "No existe el diagnóstico " + idDiagnostico);
        return reparacionRepository.listarPorDiagnostico(idDiagnostico);
    }

    public Reparacion crear(CreateReparacionRequest datos) {
        validar(datos);
        return reparacionRepository.crear(datos);
    }

    public Reparacion actualizar(int id, CreateReparacionRequest datos) {
        buscarPorId(id);
        validar(datos);
        return reparacionRepository.actualizar(id, datos);
    }

    private void validar(CreateReparacionRequest datos) {
        exigir(diagnosticoRepository.buscarPorId(datos.idDiagnostico()) != null, "No existe el diagnóstico " + datos.idDiagnostico());
    }
}
