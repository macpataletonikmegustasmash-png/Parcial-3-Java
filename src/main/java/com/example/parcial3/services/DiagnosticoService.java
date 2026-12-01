package com.example.parcial3.services;

import com.example.parcial3.dto.CreateDiagnosticoRequest;
import com.example.parcial3.models.Diagnostico;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DiagnosticoService extends ServicioEnMemoria<Diagnostico> {

    private final TecnicoService tecnicoService;
    private final EquipoService equipoService;

    public DiagnosticoService(TecnicoService tecnicoService, EquipoService equipoService) {
        this.tecnicoService = tecnicoService;
        this.equipoService = equipoService;
        agregar(new Diagnostico(nuevoId(), 1, 1, LocalDate.parse("2026-09-22"), "El equipo es lento y se congela al abrir varios programas", "Completado", "Ampliar RAM a 16 GB", "El disco SSD está en buen estado"));
        agregar(new Diagnostico(nuevoId(), 4, 3, LocalDate.parse("2026-10-03"), "La pantalla muestra líneas verticales", "Completado", "Cambio de pantalla LCD", "El cable flex está en buen estado"));
        agregar(new Diagnostico(nuevoId(), 1, 3, LocalDate.parse("2026-10-03"), "La batería no carga y el equipo solo enciende conectado", "Completado", "Reemplazo de batería", "La batería original está inflada"));
        agregar(new Diagnostico(nuevoId(), 2, 4, LocalDate.parse("2026-10-07"), "El sistema tarda varios minutos en iniciar", "Completado", "Cambiar disco duro por SSD", "Se recomienda reinstalar el sistema"));
        agregar(new Diagnostico(nuevoId(), 2, 4, LocalDate.parse("2026-10-07"), "Varias teclas del teclado no responden", "Completado", "Reemplazo de teclado", "El teclado tiene líquido derramado"));
    }

    public Diagnostico crear(CreateDiagnosticoRequest datos) {
        validar(datos);
        return agregar(new Diagnostico(nuevoId(), datos.idTecnico(), datos.idEquipo(), datos.fechaDiagnostico(), datos.problemaDiagnostico(), datos.estadoDiagnostico(), datos.reparacionDiagnostico(), datos.observacionesDiagnostico()));
    }

    public Diagnostico actualizar(int id, CreateDiagnosticoRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Diagnostico(id, datos.idTecnico(), datos.idEquipo(), datos.fechaDiagnostico(), datos.problemaDiagnostico(), datos.estadoDiagnostico(), datos.reparacionDiagnostico(), datos.observacionesDiagnostico()));
    }

    private void validar(CreateDiagnosticoRequest datos) {
        exigir(datos.fechaDiagnostico() != null, "El campo fechaDiagnostico es obligatorio");
        exigirTexto(datos.problemaDiagnostico(), "problemaDiagnostico");
        exigirTexto(datos.estadoDiagnostico(), "estadoDiagnostico");
        exigirTexto(datos.reparacionDiagnostico(), "reparacionDiagnostico");
        exigir(tecnicoService.buscarPorId(datos.idTecnico()) != null, "No existe el registro con ID_tecnico " + datos.idTecnico());
        exigir(equipoService.buscarPorId(datos.idEquipo()) != null, "No existe el registro con ID_equipo " + datos.idEquipo());
    }
}
