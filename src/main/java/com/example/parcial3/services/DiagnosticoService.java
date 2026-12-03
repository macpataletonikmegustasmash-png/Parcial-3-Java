package com.example.parcial3.services;

import com.example.parcial3.dto.CreateDiagnosticoRequest;
import com.example.parcial3.models.Diagnostico;
import com.example.parcial3.repositories.DiagnosticoRepository;
import com.example.parcial3.repositories.EquipoRepository;
import com.example.parcial3.repositories.TecnicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiagnosticoService extends ServicioBase {

    private final DiagnosticoRepository diagnosticoRepository;
    private final TecnicoRepository tecnicoRepository;
    private final EquipoRepository equipoRepository;

    public DiagnosticoService(DiagnosticoRepository diagnosticoRepository, TecnicoRepository tecnicoRepository, EquipoRepository equipoRepository) {
        this.diagnosticoRepository = diagnosticoRepository;
        this.tecnicoRepository = tecnicoRepository;
        this.equipoRepository = equipoRepository;
    }

    public List<Diagnostico> listar() {
        return diagnosticoRepository.listar();
    }

    public Diagnostico buscarPorId(int id) {
        Diagnostico diagnostico = diagnosticoRepository.buscarPorId(id);
        exigirExiste(diagnostico, "No existe el diagnóstico " + id);
        return diagnostico;
    }

    public Diagnostico crear(CreateDiagnosticoRequest datos) {
        validar(datos);
        return diagnosticoRepository.crear(datos);
    }

    public Diagnostico actualizar(int id, CreateDiagnosticoRequest datos) {
        buscarPorId(id);
        validar(datos);
        return diagnosticoRepository.actualizar(id, datos);
    }

    private void validar(CreateDiagnosticoRequest datos) {
        exigir(tecnicoRepository.buscarPorId(datos.idTecnico()) != null, "No existe el técnico " + datos.idTecnico());
        exigir(equipoRepository.buscarPorId(datos.idEquipo()) != null, "No existe el equipo " + datos.idEquipo());
    }
}
