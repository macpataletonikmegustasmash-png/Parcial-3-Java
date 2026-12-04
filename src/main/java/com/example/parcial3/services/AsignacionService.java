package com.example.parcial3.services;

import com.example.parcial3.dto.CreateAsignacionRequest;
import com.example.parcial3.models.Asignacion;
import com.example.parcial3.repositories.AsignacionRepository;
import com.example.parcial3.repositories.SolicitudRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AsignacionService extends ServicioBase {

    private final AsignacionRepository asignacionRepository;
    private final SolicitudRepository solicitudRepository;

    public AsignacionService(AsignacionRepository asignacionRepository, SolicitudRepository solicitudRepository) {
        this.asignacionRepository = asignacionRepository;
        this.solicitudRepository = solicitudRepository;
    }

    public List<Asignacion> listar() {
        return asignacionRepository.listar();
    }

    public Asignacion buscarPorId(int id) {
        Asignacion asignacion = asignacionRepository.buscarPorId(id);
        exigirExiste(asignacion, "No existe la asignación " + id);
        return asignacion;
    }

    public Asignacion crear(CreateAsignacionRequest datos) {
        validar(datos);
        return asignacionRepository.crear(datos);
    }

    public Asignacion actualizar(int id, CreateAsignacionRequest datos) {
        buscarPorId(id);
        validar(datos);
        return asignacionRepository.actualizar(id, datos);
    }

    private void validar(CreateAsignacionRequest datos) {
        exigir(solicitudRepository.buscarPorId(datos.idSolicitud()) != null, "No existe la solicitud " + datos.idSolicitud());
    }
}
