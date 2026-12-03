package com.example.parcial3.services;

import com.example.parcial3.dto.CreateComponenteRequest;
import com.example.parcial3.models.Componente;
import com.example.parcial3.repositories.ComponenteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica del módulo Componentes: valida los datos y le pide al repository que los guarde en la base de datos.
@Service
public class ComponenteService extends ServicioBase {

    private final ComponenteRepository componenteRepository;

    // Inyección por constructor
    public ComponenteService(ComponenteRepository componenteRepository) {
        this.componenteRepository = componenteRepository;
    }

    public List<Componente> listar() {
        return componenteRepository.listar();
    }

    // Regresa null si no existe (el controller responde 404)
    public Componente buscarPorId(int id) {
        return componenteRepository.buscarPorId(id);
    }

    public Componente crear(CreateComponenteRequest datos) {
        validar(datos);
        return componenteRepository.crear(datos);
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Componente actualizar(int id, CreateComponenteRequest datos) {
        if (componenteRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return componenteRepository.actualizar(id, datos);
    }

    // Revisa obligatorios; si algo falla responde 400
    private void validar(CreateComponenteRequest datos) {
        exigirTexto(datos.nombreComponente(), "nombreComponente");
        exigirTexto(datos.marcaComponente(), "marcaComponente");
        exigirTexto(datos.modeloComponente(), "modeloComponente");
        exigirTexto(datos.existenciaComponente(), "existenciaComponente");
        exigir(datos.precioComponente() >= 0, "El precio no puede ser negativo");
        exigir(List.of("Disponible", "Pocas piezas", "Agotado").contains(datos.existenciaComponente()),
                "La existencia debe ser Disponible, Pocas piezas o Agotado");
    }
}
