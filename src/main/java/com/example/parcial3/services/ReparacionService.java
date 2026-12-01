package com.example.parcial3.services;

import com.example.parcial3.dto.CreateReparacionRequest;
import com.example.parcial3.models.Reparacion;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReparacionService extends ServicioEnMemoria<Reparacion> {

    private final DiagnosticoService diagnosticoService;

    public ReparacionService(DiagnosticoService diagnosticoService) {
        this.diagnosticoService = diagnosticoService;
        agregar(new Reparacion(nuevoId(), 1, LocalDate.parse("2026-09-23"), LocalDate.parse("2026-09-24"), "Se agregó un módulo de RAM de 8 GB", 500, 450, "Terminada"));
        agregar(new Reparacion(nuevoId(), 2, LocalDate.parse("2026-10-05"), LocalDate.parse("2026-10-06"), "Se sustituyó la pantalla LCD de 15.6 pulgadas", 1200, 1150, "Terminada"));
        agregar(new Reparacion(nuevoId(), 3, LocalDate.parse("2026-10-05"), LocalDate.parse("2026-10-05"), "Se cambió la batería por una nueva", 850, 780, "Terminada"));
        agregar(new Reparacion(nuevoId(), 4, LocalDate.parse("2026-10-08"), LocalDate.parse("2026-10-09"), "Se instaló un SSD y se reinstaló Windows", 600, 520, "Terminada"));
        agregar(new Reparacion(nuevoId(), 5, LocalDate.parse("2026-11-10"), null, "Se reemplaza el teclado del equipo", 400, null, "En proceso"));
    }

    public Reparacion crear(CreateReparacionRequest datos) {
        validar(datos);
        return agregar(new Reparacion(nuevoId(), datos.idDiagnostico(), datos.fechaInicioReparacion(), datos.fechaTerminoReparacion(), datos.descripcionReparacion(), datos.costoEstimadoReparacion(), datos.costoFinalReparacion(), datos.estadoReparacion()));
    }

    public Reparacion actualizar(int id, CreateReparacionRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Reparacion(id, datos.idDiagnostico(), datos.fechaInicioReparacion(), datos.fechaTerminoReparacion(), datos.descripcionReparacion(), datos.costoEstimadoReparacion(), datos.costoFinalReparacion(), datos.estadoReparacion()));
    }

    public List<Reparacion> listarPorDiagnostico(int idDiagnostico) {
        return listarPor(registro -> registro.idDiagnostico() == idDiagnostico);
    }

    private void validar(CreateReparacionRequest datos) {
        exigir(datos.fechaInicioReparacion() != null, "El campo fechaInicioReparacion es obligatorio");
        exigirTexto(datos.descripcionReparacion(), "descripcionReparacion");
        exigirTexto(datos.estadoReparacion(), "estadoReparacion");
        exigir(diagnosticoService.buscarPorId(datos.idDiagnostico()) != null, "No existe el registro con ID_diagnostico " + datos.idDiagnostico());
    }
}
