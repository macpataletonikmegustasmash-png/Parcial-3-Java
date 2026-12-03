package com.example.parcial3.services;

import com.example.parcial3.dto.CreateTecnicoRequest;
import com.example.parcial3.models.Tecnico;
import com.example.parcial3.repositories.TecnicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica del módulo Tecnicos: valida los datos y le pide al repository que los guarde en la base de datos.
@Service
public class TecnicoService extends ServicioBase {

    private final TecnicoRepository tecnicoRepository;

    // Inyección por constructor
    public TecnicoService(TecnicoRepository tecnicoRepository) {
        this.tecnicoRepository = tecnicoRepository;
    }

    public List<Tecnico> listar() {
        return tecnicoRepository.listar();
    }

    // Regresa null si no existe (el controller responde 404)
    public Tecnico buscarPorId(int id) {
        return tecnicoRepository.buscarPorId(id);
    }

    public Tecnico crear(CreateTecnicoRequest datos) {
        validar(datos);
        return tecnicoRepository.crear(datos);
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Tecnico actualizar(int id, CreateTecnicoRequest datos) {
        if (tecnicoRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return tecnicoRepository.actualizar(id, datos);
    }

    // Revisa obligatorios; si algo falla responde 400
    private void validar(CreateTecnicoRequest datos) {
        exigirTexto(datos.especialidadTecnico(), "especialidadTecnico");
        exigirTexto(datos.disponibilidadTecnico(), "disponibilidadTecnico");
    }
}
