package com.example.parcial3.services;

import com.example.parcial3.dto.CreateComponenteRequest;
import com.example.parcial3.models.Componente;
import com.example.parcial3.repositories.ComponenteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComponenteService extends ServicioBase {

    private final ComponenteRepository componenteRepository;

    public ComponenteService(ComponenteRepository componenteRepository) {
        this.componenteRepository = componenteRepository;
    }

    public List<Componente> listar() {
        return componenteRepository.listar();
    }

    public Componente buscarPorId(int id) {
        Componente componente = componenteRepository.buscarPorId(id);
        exigirExiste(componente, "No existe el componente " + id);
        return componente;
    }

    public Componente crear(CreateComponenteRequest datos) {
        return componenteRepository.crear(datos);
    }

    public Componente actualizar(int id, CreateComponenteRequest datos) {
        buscarPorId(id);
        return componenteRepository.actualizar(id, datos);
    }
}
