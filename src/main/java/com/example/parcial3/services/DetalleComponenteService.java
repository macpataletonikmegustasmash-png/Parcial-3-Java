package com.example.parcial3.services;

import com.example.parcial3.dto.CreateDetalleComponenteRequest;
import com.example.parcial3.models.DetalleComponente;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleComponenteService extends ServicioEnMemoria<DetalleComponente> {

    private final ComponenteService componenteService;
    private final ReparacionService reparacionService;

    public DetalleComponenteService(ComponenteService componenteService, ReparacionService reparacionService) {
        this.componenteService = componenteService;
        this.reparacionService = reparacionService;
        agregar(new DetalleComponente(nuevoId(), 1, 1, 1, 450));
        agregar(new DetalleComponente(nuevoId(), 4, 2, 1, 1150));
        agregar(new DetalleComponente(nuevoId(), 3, 3, 1, 780));
        agregar(new DetalleComponente(nuevoId(), 2, 4, 1, 520));
        agregar(new DetalleComponente(nuevoId(), 5, 5, 1, 350));
    }

    public DetalleComponente crear(CreateDetalleComponenteRequest datos) {
        validar(datos);
        return agregar(new DetalleComponente(nuevoId(), datos.idComponente(), datos.idReparacion(), datos.cantidadUtilizadaDetalle(), datos.costoUnitarioDetalle()));
    }

    // Regresa null si el id no existe (el controller responde 404)
    public DetalleComponente actualizar(int id, CreateDetalleComponenteRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new DetalleComponente(id, datos.idComponente(), datos.idReparacion(), datos.cantidadUtilizadaDetalle(), datos.costoUnitarioDetalle()));
    }

    public List<DetalleComponente> listarPorReparacion(int idReparacion) {
        return listarPor(registro -> registro.idReparacion() == idReparacion);
    }

    private void validar(CreateDetalleComponenteRequest datos) {
        exigir(componenteService.buscarPorId(datos.idComponente()) != null, "No existe el registro con ID_componente " + datos.idComponente());
        exigir(reparacionService.buscarPorId(datos.idReparacion()) != null, "No existe el registro con ID_reparacion " + datos.idReparacion());
        exigir(datos.cantidadUtilizadaDetalle() >= 1, "La cantidad utilizada debe ser al menos 1");
    }
}
