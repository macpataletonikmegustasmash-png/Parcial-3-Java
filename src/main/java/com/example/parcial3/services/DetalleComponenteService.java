package com.example.parcial3.services;

import com.example.parcial3.dto.CreateDetalleComponenteRequest;
import com.example.parcial3.models.DetalleComponente;
import com.example.parcial3.repositories.ComponenteRepository;
import com.example.parcial3.repositories.DetalleComponenteRepository;
import com.example.parcial3.repositories.ReparacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica del módulo DetalleComponentes: valida los datos y le pide al repository que los guarde en la base de datos.
@Service
public class DetalleComponenteService extends ServicioBase {

    private final DetalleComponenteRepository detalleComponenteRepository;
    private final ComponenteRepository componenteRepository;
    private final ReparacionRepository reparacionRepository;

    // Inyección por constructor (también los repositories de las llaves foráneas para validarlas)
    public DetalleComponenteService(DetalleComponenteRepository detalleComponenteRepository, ComponenteRepository componenteRepository, ReparacionRepository reparacionRepository) {
        this.detalleComponenteRepository = detalleComponenteRepository;
        this.componenteRepository = componenteRepository;
        this.reparacionRepository = reparacionRepository;
    }

    public List<DetalleComponente> listar() {
        return detalleComponenteRepository.listar();
    }

    // Regresa null si no existe (el controller responde 404)
    public DetalleComponente buscarPorId(int id) {
        return detalleComponenteRepository.buscarPorId(id);
    }

    public List<DetalleComponente> listarPorReparacion(int idReparacion) {
        return detalleComponenteRepository.listarPorReparacion(idReparacion);
    }

    public DetalleComponente crear(CreateDetalleComponenteRequest datos) {
        validar(datos);
        return detalleComponenteRepository.crear(datos);
    }

    // Regresa null si el id no existe (el controller responde 404)
    public DetalleComponente actualizar(int id, CreateDetalleComponenteRequest datos) {
        if (detalleComponenteRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return detalleComponenteRepository.actualizar(id, datos);
    }

    // Revisa obligatorios y que las llaves foráneas existan (como una FOREIGN KEY); si algo falla responde 400
    private void validar(CreateDetalleComponenteRequest datos) {
        exigir(componenteRepository.buscarPorId(datos.idComponente()) != null, "No existe el registro con ID_componente " + datos.idComponente());
        exigir(reparacionRepository.buscarPorId(datos.idReparacion()) != null, "No existe el registro con ID_reparacion " + datos.idReparacion());
        exigir(datos.cantidadUtilizadaDetalle() >= 1, "La cantidad utilizada debe ser al menos 1");
    }
}
