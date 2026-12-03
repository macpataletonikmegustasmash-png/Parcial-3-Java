package com.example.parcial3.services;

import com.example.parcial3.dto.CreateTecnicoRequest;
import com.example.parcial3.models.Tecnico;
import com.example.parcial3.repositories.TecnicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TecnicoService extends ServicioBase {

    private final TecnicoRepository tecnicoRepository;

    public TecnicoService(TecnicoRepository tecnicoRepository) {
        this.tecnicoRepository = tecnicoRepository;
    }

    public List<Tecnico> listar() {
        return tecnicoRepository.listar();
    }

    public Tecnico buscarPorId(int id) {
        Tecnico tecnico = tecnicoRepository.buscarPorId(id);
        exigirExiste(tecnico, "No existe el técnico " + id);
        return tecnico;
    }

    public Tecnico crear(CreateTecnicoRequest datos) {
        return tecnicoRepository.crear(datos);
    }

    public Tecnico actualizar(int id, CreateTecnicoRequest datos) {
        buscarPorId(id);
        return tecnicoRepository.actualizar(id, datos);
    }
}
