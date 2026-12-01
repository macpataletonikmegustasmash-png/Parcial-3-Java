package com.example.parcial3.services;

import com.example.parcial3.dto.CreateSolicitudRequest;
import com.example.parcial3.models.Solicitud;
import com.example.parcial3.structures.LinkedQueue;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SolicitudService extends ServicioEnMemoria<Solicitud> {

    private static final String PENDIENTE = "Pendiente";
    private static final String APROBADA = "Aprobada";

    private final BeneficiarioService beneficiarioService;

    private final LinkedQueue<Integer> pendientes = new LinkedQueue<>();

    public SolicitudService(BeneficiarioService beneficiarioService) {
        this.beneficiarioService = beneficiarioService;
        formar(new Solicitud(nuevoId(), 1, LocalDate.parse("2026-09-25"), "Los alumnos no cuentan con dispositivos para clases digitales", "Clases en el salón", "Alta", "Aprobada", "Requieren 30 tabletas para un grupo completo"));
        formar(new Solicitud(nuevoId(), 2, LocalDate.parse("2026-09-28"), "Los equipos del taller son obsoletos", "Taller de informática", "Alta", "Aprobada", "Requieren 3 laptops"));
        formar(new Solicitud(nuevoId(), 3, LocalDate.parse("2026-09-30"), "No cuentan con equipos para sus cursos", "Capacitación comunitaria", "Media", "Aprobada", "Requieren 2 laptops"));
        formar(new Solicitud(nuevoId(), 4, LocalDate.parse("2026-10-10"), "No tiene computadora en casa", "Tareas escolares", "Media", "Aprobada", "Ninguna"));
        formar(new Solicitud(nuevoId(), 5, LocalDate.parse("2026-10-12"), "Los equipos de consulta están dañados", "Consulta pública", "Baja", "Aprobada", "Esperan computadoras de escritorio reparadas"));
    }

    public Solicitud crear(CreateSolicitudRequest datos) {
        validar(datos);
        return formar(new Solicitud(nuevoId(), datos.idBeneficiario(), datos.fechaSolicitud(), datos.motivoSolicitud(), datos.usoDestinadoSolicitud(), datos.prioridadSolicitud(), datos.estadoSolicitud(), datos.observacionesSolicitud()));
    }

    public Solicitud actualizar(int id, CreateSolicitudRequest datos) {
        Solicitud actual = buscarPorId(id);
        if (actual == null) {
            return null;
        }
        validar(datos);
        Solicitud editada = reemplazar(id, new Solicitud(id, datos.idBeneficiario(), datos.fechaSolicitud(), datos.motivoSolicitud(), datos.usoDestinadoSolicitud(), datos.prioridadSolicitud(), datos.estadoSolicitud(), datos.observacionesSolicitud()));

        if (PENDIENTE.equals(editada.estadoSolicitud()) && !PENDIENTE.equals(actual.estadoSolicitud())) {
            pendientes.enqueue(id);
        }
        return editada;
    }

    public List<Solicitud> listarPendientes() {
        List<Solicitud> resultado = new ArrayList<>();
        for (Integer id : pendientes.toList()) {
            Solicitud solicitud = buscarPorId(id);
            if (solicitud != null && PENDIENTE.equals(solicitud.estadoSolicitud())) {
                resultado.add(solicitud);
            }
        }
        return resultado;
    }

    public Solicitud atenderSiguiente() {
        while (!pendientes.isEmpty()) {
            Solicitud siguiente = buscarPorId(pendientes.dequeue());
            if (siguiente != null && PENDIENTE.equals(siguiente.estadoSolicitud())) {
                return reemplazar(siguiente.id(), new Solicitud(siguiente.id(), siguiente.idBeneficiario(),
                        siguiente.fechaSolicitud(), siguiente.motivoSolicitud(), siguiente.usoDestinadoSolicitud(),
                        siguiente.prioridadSolicitud(), APROBADA, siguiente.observacionesSolicitud()));
            }
        }
        return null;
    }

    private Solicitud formar(Solicitud solicitud) {
        agregar(solicitud);
        if (PENDIENTE.equals(solicitud.estadoSolicitud())) {
            pendientes.enqueue(solicitud.id());
        }
        return solicitud;
    }

    private void validar(CreateSolicitudRequest datos) {
        exigir(datos.fechaSolicitud() != null, "El campo fechaSolicitud es obligatorio");
        exigirTexto(datos.motivoSolicitud(), "motivoSolicitud");
        exigirTexto(datos.usoDestinadoSolicitud(), "usoDestinadoSolicitud");
        exigirTexto(datos.prioridadSolicitud(), "prioridadSolicitud");
        exigirTexto(datos.estadoSolicitud(), "estadoSolicitud");
        exigir(beneficiarioService.buscarPorId(datos.idBeneficiario()) != null, "No existe el registro con ID_beneficiario " + datos.idBeneficiario());
    }
}