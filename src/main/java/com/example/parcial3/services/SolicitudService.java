package com.example.parcial3.services;

import com.example.parcial3.dto.CreateSolicitudRequest;
import com.example.parcial3.models.Solicitud;
import com.example.parcial3.repositories.BeneficiarioRepository;
import com.example.parcial3.repositories.SolicitudRepository;
import com.example.parcial3.structures.LinkedQueue;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica del módulo Solicitudes: valida los datos y le pide al repository que los guarde en la base de datos.
// Las solicitudes "Pendiente" se atienden con una cola (LinkedQueue): la primera que llegó es la primera que sale.
@Service
public class SolicitudService extends ServicioBase {

    private static final String APROBADA = "Aprobada";

    private final SolicitudRepository solicitudRepository;
    private final BeneficiarioRepository beneficiarioRepository;

    // Inyección por constructor (también los repositories de las llaves foráneas para validarlas)
    public SolicitudService(SolicitudRepository solicitudRepository, BeneficiarioRepository beneficiarioRepository) {
        this.solicitudRepository = solicitudRepository;
        this.beneficiarioRepository = beneficiarioRepository;
    }

    public List<Solicitud> listar() {
        return solicitudRepository.listar();
    }

    // Regresa null si no existe (el controller responde 404)
    public Solicitud buscarPorId(int id) {
        return solicitudRepository.buscarPorId(id);
    }

    public Solicitud crear(CreateSolicitudRequest datos) {
        validar(datos);
        return solicitudRepository.crear(datos);
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Solicitud actualizar(int id, CreateSolicitudRequest datos) {
        if (solicitudRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return solicitudRepository.actualizar(id, datos);
    }

    // Forma la cola con las pendientes, en el orden en que llegaron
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

    // Saca la primera de la cola (la que lleva más tiempo esperando) y la marca como "Aprobada".
    // Regresa null si no hay solicitudes pendientes.
    public Solicitud atenderSiguiente() {
        LinkedQueue<Solicitud> cola = colaDePendientes();
        if (cola.isEmpty()) {
            return null;
        }
        Solicitud siguiente = cola.dequeue();
        return solicitudRepository.cambiarEstado(siguiente.id(), APROBADA);
    }

    // Revisa obligatorios y que las llaves foráneas existan (como una FOREIGN KEY); si algo falla responde 400
    private void validar(CreateSolicitudRequest datos) {
        exigir(datos.fechaSolicitud() != null, "El campo fechaSolicitud es obligatorio");
        exigirTexto(datos.motivoSolicitud(), "motivoSolicitud");
        exigirTexto(datos.usoDestinadoSolicitud(), "usoDestinadoSolicitud");
        exigirTexto(datos.prioridadSolicitud(), "prioridadSolicitud");
        exigirTexto(datos.estadoSolicitud(), "estadoSolicitud");
        exigir(beneficiarioRepository.buscarPorId(datos.idBeneficiario()) != null, "No existe el registro con ID_beneficiario " + datos.idBeneficiario());
    }
}
