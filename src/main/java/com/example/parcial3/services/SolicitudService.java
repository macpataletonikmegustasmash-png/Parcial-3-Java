package com.example.parcial3.services;

import com.example.parcial3.dto.CreateSolicitudRequest;
import com.example.parcial3.models.Solicitud;
import com.example.parcial3.repositories.BeneficiarioRepository;
import com.example.parcial3.repositories.SolicitudRepository;
import com.example.parcial3.structures.LinkedQueue;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SolicitudService extends ServicioBase {

    private static final String APROBADA = "Aprobada";

    private final SolicitudRepository solicitudRepository;
    private final BeneficiarioRepository beneficiarioRepository;

    public SolicitudService(SolicitudRepository solicitudRepository, BeneficiarioRepository beneficiarioRepository) {
        this.solicitudRepository = solicitudRepository;
        this.beneficiarioRepository = beneficiarioRepository;
    }

    public List<Solicitud> listar() {
        return solicitudRepository.listar();
    }

    public Solicitud buscarPorId(int id) {
        Solicitud solicitud = solicitudRepository.buscarPorId(id);
        exigirExiste(solicitud, "No existe la solicitud " + id);
        return solicitud;
    }

    public Solicitud crear(CreateSolicitudRequest datos) {
        validar(datos);
        return solicitudRepository.crear(datos);
    }

    public Solicitud actualizar(int id, CreateSolicitudRequest datos) {
        buscarPorId(id);
        validar(datos);
        return solicitudRepository.actualizar(id, datos);
    }

    // Las pendientes, de la más antigua a la más nueva, formadas en una cola
    private LinkedQueue<Solicitud> colaDePendientes() {
        LinkedQueue<Solicitud> cola = new LinkedQueue<>();
        for (Solicitud solicitud : solicitudRepository.listarPendientes()) {
            cola.enqueue(solicitud);
        }
        return cola;
    }

    public List<Solicitud> listarPendientes() {
        return colaDePendientes().toList();
    }

    // Atiende la primera de la cola (la que lleva más tiempo esperando) y la marca como "Aprobada"
    public Solicitud atenderSiguiente() {
        LinkedQueue<Solicitud> cola = colaDePendientes();
        if (cola.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay solicitudes pendientes");
        }
        Solicitud siguiente = cola.dequeue();
        return solicitudRepository.cambiarEstado(siguiente.id(), APROBADA);
    }

    private void validar(CreateSolicitudRequest datos) {
        exigir(beneficiarioRepository.buscarPorId(datos.idBeneficiario()) != null, "No existe el beneficiario " + datos.idBeneficiario());
    }
}
