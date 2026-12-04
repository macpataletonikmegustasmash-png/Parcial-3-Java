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
        Historial historial = historialRepository.buscarPorId(id);
        exigirExiste(historial, "No existe el movimiento de historial " + id);
        return historial;
    }

    // Del movimiento más reciente al más antiguo: la base de datos los da en orden de fecha
    // e insertFirst los va dejando al revés
    public List<Historial> listarPorEquipo(int idEquipo) {
        exigirExiste(equipoRepository.buscarPorId(idEquipo), "No existe el equipo " + idEquipo);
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
        buscarPorId(id);
        validar(datos);
        return historialRepository.actualizar(id, datos);
    }

    private void validar(CreateHistorialRequest datos) {
        exigir(equipoRepository.buscarPorId(datos.idEquipo()) != null, "No existe el equipo " + datos.idEquipo());
    }
}