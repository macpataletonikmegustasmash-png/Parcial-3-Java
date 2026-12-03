package com.example.parcial3.services;

import com.example.parcial3.dto.CreateDiagnosticoRequest;
import com.example.parcial3.models.Diagnostico;
import com.example.parcial3.repositories.DiagnosticoRepository;
import com.example.parcial3.repositories.EquipoRepository;
import com.example.parcial3.repositories.TecnicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica del módulo Diagnosticos: valida los datos y le pide al repository que los guarde en la base de datos.
@Service
public class DiagnosticoService extends ServicioBase {

    private final DiagnosticoRepository diagnosticoRepository;
    private final TecnicoRepository tecnicoRepository;
    private final EquipoRepository equipoRepository;

    // Inyección por constructor (también los repositories de las llaves foráneas para validarlas)
    public DiagnosticoService(DiagnosticoRepository diagnosticoRepository, TecnicoRepository tecnicoRepository, EquipoRepository equipoRepository) {
        this.diagnosticoRepository = diagnosticoRepository;
        this.tecnicoRepository = tecnicoRepository;
        this.equipoRepository = equipoRepository;
    }

    public List<Diagnostico> listar() {
        return diagnosticoRepository.listar();
    }

    // Regresa null si no existe (el controller responde 404)
    public Diagnostico buscarPorId(int id) {
        return diagnosticoRepository.buscarPorId(id);
    }

    public Diagnostico crear(CreateDiagnosticoRequest datos) {
        validar(datos);
        return diagnosticoRepository.crear(datos);
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Diagnostico actualizar(int id, CreateDiagnosticoRequest datos) {
        if (diagnosticoRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return diagnosticoRepository.actualizar(id, datos);
    }

    // Revisa obligatorios y que las llaves foráneas existan (como una FOREIGN KEY); si algo falla responde 400
    private void validar(CreateDiagnosticoRequest datos) {
        exigir(datos.fechaDiagnostico() != null, "El campo fechaDiagnostico es obligatorio");
        exigirTexto(datos.problemaDiagnostico(), "problemaDiagnostico");
        exigirTexto(datos.estadoDiagnostico(), "estadoDiagnostico");
        exigirTexto(datos.reparacionDiagnostico(), "reparacionDiagnostico");
        exigir(tecnicoRepository.buscarPorId(datos.idTecnico()) != null, "No existe el registro con ID_tecnico " + datos.idTecnico());
        exigir(equipoRepository.buscarPorId(datos.idEquipo()) != null, "No existe el registro con ID_equipo " + datos.idEquipo());
    }
}
