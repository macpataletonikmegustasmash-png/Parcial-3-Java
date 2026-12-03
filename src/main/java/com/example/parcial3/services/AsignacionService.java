package com.example.parcial3.services;

import com.example.parcial3.dto.CreateAsignacionRequest;
import com.example.parcial3.models.Asignacion;
import com.example.parcial3.repositories.AsignacionRepository;
import com.example.parcial3.repositories.SolicitudRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica del módulo Asignaciones: valida los datos y le pide al repository que los guarde en la base de datos.
@Service
public class AsignacionService extends ServicioBase {

    private final AsignacionRepository asignacionRepository;
    private final SolicitudRepository solicitudRepository;

    // Inyección por constructor (también los repositories de las llaves foráneas para validarlas)
    public AsignacionService(AsignacionRepository asignacionRepository, SolicitudRepository solicitudRepository) {
        this.asignacionRepository = asignacionRepository;
        this.solicitudRepository = solicitudRepository;
    }

    public List<Asignacion> listar() {
        return asignacionRepository.listar();
    }

    // Regresa null si no existe (el controller responde 404)
    public Asignacion buscarPorId(int id) {
        return asignacionRepository.buscarPorId(id);
    }

    public Asignacion crear(CreateAsignacionRequest datos) {
        validar(datos);
        return asignacionRepository.crear(datos);
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Asignacion actualizar(int id, CreateAsignacionRequest datos) {
        if (asignacionRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return asignacionRepository.actualizar(id, datos);
    }

    // Revisa obligatorios y que las llaves foráneas existan (como una FOREIGN KEY); si algo falla responde 400
    private void validar(CreateAsignacionRequest datos) {
        exigir(datos.fechaAsignacion() != null, "El campo fechaAsignacion es obligatorio");
        exigirTexto(datos.condicionesEntregaAsignacion(), "condicionesEntregaAsignacion");
        exigirTexto(datos.estadoAsignacion(), "estadoAsignacion");
        exigir(solicitudRepository.buscarPorId(datos.idSolicitud()) != null, "No existe el registro con ID_solicitud " + datos.idSolicitud());
    }
}
