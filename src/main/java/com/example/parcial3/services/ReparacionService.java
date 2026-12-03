package com.example.parcial3.services;

import com.example.parcial3.dto.CreateReparacionRequest;
import com.example.parcial3.models.Reparacion;
import com.example.parcial3.repositories.DiagnosticoRepository;
import com.example.parcial3.repositories.ReparacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica del módulo Reparaciones: valida los datos y le pide al repository que los guarde en la base de datos.
@Service
public class ReparacionService extends ServicioBase {

    private final ReparacionRepository reparacionRepository;
    private final DiagnosticoRepository diagnosticoRepository;

    // Inyección por constructor (también los repositories de las llaves foráneas para validarlas)
    public ReparacionService(ReparacionRepository reparacionRepository, DiagnosticoRepository diagnosticoRepository) {
        this.reparacionRepository = reparacionRepository;
        this.diagnosticoRepository = diagnosticoRepository;
    }

    public List<Reparacion> listar() {
        return reparacionRepository.listar();
    }

    // Regresa null si no existe (el controller responde 404)
    public Reparacion buscarPorId(int id) {
        return reparacionRepository.buscarPorId(id);
    }

    public List<Reparacion> listarPorDiagnostico(int idDiagnostico) {
        return reparacionRepository.listarPorDiagnostico(idDiagnostico);
    }

    public Reparacion crear(CreateReparacionRequest datos) {
        validar(datos);
        return reparacionRepository.crear(datos);
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Reparacion actualizar(int id, CreateReparacionRequest datos) {
        if (reparacionRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reparacionRepository.actualizar(id, datos);
    }

    // Revisa obligatorios y que las llaves foráneas existan (como una FOREIGN KEY); si algo falla responde 400
    private void validar(CreateReparacionRequest datos) {
        exigir(datos.fechaInicioReparacion() != null, "El campo fechaInicioReparacion es obligatorio");
        exigirTexto(datos.descripcionReparacion(), "descripcionReparacion");
        exigirTexto(datos.estadoReparacion(), "estadoReparacion");
        exigir(diagnosticoRepository.buscarPorId(datos.idDiagnostico()) != null, "No existe el registro con ID_diagnostico " + datos.idDiagnostico());
    }
}
