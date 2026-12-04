package com.example.parcial3.services;

import com.example.parcial3.dto.CreateDetalleComponenteRequest;
import com.example.parcial3.models.DetalleComponente;
import com.example.parcial3.repositories.ComponenteRepository;
import com.example.parcial3.repositories.DetalleComponenteRepository;
import com.example.parcial3.repositories.ReparacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleComponenteService extends ServicioBase {

    private final DetalleComponenteRepository detalleComponenteRepository;
    private final ComponenteRepository componenteRepository;
    private final ReparacionRepository reparacionRepository;

    public DetalleComponenteService(DetalleComponenteRepository detalleComponenteRepository, ComponenteRepository componenteRepository, ReparacionRepository reparacionRepository) {
        this.detalleComponenteRepository = detalleComponenteRepository;
        this.componenteRepository = componenteRepository;
        this.reparacionRepository = reparacionRepository;
    }

    public List<DetalleComponente> listar() {
        return detalleComponenteRepository.listar();
    }

    public DetalleComponente buscarPorId(int id) {
        DetalleComponente detalleComponente = detalleComponenteRepository.buscarPorId(id);
        exigirExiste(detalleComponente, "No existe el detalle de componente " + id);
        return detalleComponente;
    }

    public List<DetalleComponente> listarPorReparacion(int idReparacion) {
        exigirExiste(reparacionRepository.buscarPorId(idReparacion), "No existe la reparación " + idReparacion);
        return detalleComponenteRepository.listarPorReparacion(idReparacion);
    }

    public DetalleComponente crear(CreateDetalleComponenteRequest datos) {
        validar(datos);
        return detalleComponenteRepository.crear(datos);
    }

    public DetalleComponente actualizar(int id, CreateDetalleComponenteRequest datos) {
        buscarPorId(id);
        validar(datos);
        return detalleComponenteRepository.actualizar(id, datos);
    }

    private void validar(CreateDetalleComponenteRequest datos) {
        exigir(componenteRepository.buscarPorId(datos.idComponente()) != null, "No existe el componente " + datos.idComponente());
        exigir(reparacionRepository.buscarPorId(datos.idReparacion()) != null, "No existe la reparación " + datos.idReparacion());
    }
}
