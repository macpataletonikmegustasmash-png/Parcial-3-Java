package com.example.parcial3.services;

import com.example.parcial3.dto.CreateAsignacionRequest;
import com.example.parcial3.models.Asignacion;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AsignacionService extends ServicioEnMemoria<Asignacion> {

    private final SolicitudService solicitudService;

    public AsignacionService(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
        agregar(new Asignacion(nuevoId(), 1, LocalDate.parse("2026-10-15"), LocalDate.parse("2026-10-20"), "Entregar con cargadores y fundas", "Entregada"));
        agregar(new Asignacion(nuevoId(), 2, LocalDate.parse("2026-10-28"), LocalDate.parse("2026-11-03"), "Entregar con cargador y Windows activado", "Entregada"));
        agregar(new Asignacion(nuevoId(), 3, LocalDate.parse("2026-10-28"), LocalDate.parse("2026-11-05"), "Entregar con cargador y firma de recibido", "Entregada"));
        agregar(new Asignacion(nuevoId(), 4, LocalDate.parse("2026-10-20"), LocalDate.parse("2026-11-08"), "Entregar con cargador y mochila", "Entregada"));
        agregar(new Asignacion(nuevoId(), 5, LocalDate.parse("2026-11-10"), LocalDate.parse("2026-11-30"), "Entregar con teclado, mouse y cables", "Pendiente"));
    }

    public Asignacion crear(CreateAsignacionRequest datos) {
        validar(datos);
        return agregar(new Asignacion(nuevoId(), datos.idSolicitud(), datos.fechaAsignacion(), datos.fechaEntregaAsignacion(), datos.condicionesEntregaAsignacion(), datos.estadoAsignacion()));
    }

    public Asignacion actualizar(int id, CreateAsignacionRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Asignacion(id, datos.idSolicitud(), datos.fechaAsignacion(), datos.fechaEntregaAsignacion(), datos.condicionesEntregaAsignacion(), datos.estadoAsignacion()));
    }

    private void validar(CreateAsignacionRequest datos) {
        exigir(datos.fechaAsignacion() != null, "El campo fechaAsignacion es obligatorio");
        exigirTexto(datos.condicionesEntregaAsignacion(), "condicionesEntregaAsignacion");
        exigirTexto(datos.estadoAsignacion(), "estadoAsignacion");
        exigir(solicitudService.buscarPorId(datos.idSolicitud()) != null, "No existe el registro con ID_solicitud " + datos.idSolicitud());
    }
}
