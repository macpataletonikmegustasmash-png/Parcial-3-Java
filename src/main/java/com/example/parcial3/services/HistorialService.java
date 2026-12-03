package com.example.parcial3.services;

import com.example.parcial3.dto.CreateHistorialRequest;
import com.example.parcial3.models.Historial;
import com.example.parcial3.repositories.EquipoRepository;
import com.example.parcial3.repositories.HistorialRepository;
import com.example.parcial3.structures.DoublyLinkedList;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistorialService extends ServicioBase {

    private final HistorialRepository historialRepository;
    private final EquipoRepository equipoRepository;

    public HistorialService(HistorialRepository historialRepository, EquipoRepository equipoRepository) {
        this.historialRepository = historialRepository;
        this.equipoRepository = equipoRepository;
    }

    public List<Historial> listar() {
        return historialRepository.listar();
    }

    public Historial buscarPorId(int id) {
        return historialRepository.buscarPorId(id);
    }

    public List<Historial> listarPorEquipo(int idEquipo) {
        DoublyLinkedList<Historial> movimientos = new DoublyLinkedList<>();
        for (Historial movimiento : historialRepository.listarPorEquipo(idEquipo)) {
            movimientos.insertFirst(movimiento);
        }
        return movimientos.toList();
    }

    public Historial crear(CreateHistorialRequest datos) {
        validar(datos);
        return historialRepository.crear(datos);
    }

    public Historial actualizar(int id, CreateHistorialRequest datos) {
        if (historialRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return historialRepository.actualizar(id, datos);
    }

    private void validar(CreateHistorialRequest datos) {
        exigir(datos.fechaMovimiento() != null, "El campo fechaMovimiento es obligatorio");
        exigirTexto(datos.tipoMovimiento(), "tipoMovimiento");
        exigirTexto(datos.descripcionMovimiento(), "descripcionMovimiento");
        exigirTexto(datos.ubicacionAnterior(), "ubicacionAnterior");
        exigirTexto(datos.ubicacionNueva(), "ubicacionNueva");
        exigir(equipoRepository.buscarPorId(datos.idEquipo()) != null, "No existe el registro con ID_equipo " + datos.idEquipo());
    }
}
