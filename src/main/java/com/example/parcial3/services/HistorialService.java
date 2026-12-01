package com.example.parcial3.services;

import com.example.parcial3.dto.CreateHistorialRequest;
import com.example.parcial3.models.Historial;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

// Guarda los registros de Historiales en memoria, dentro de la lista doblemente ligada de ServicioEnMemoria.
@Service
public class HistorialService extends ServicioEnMemoria<Historial> {

    private final EquipoService equipoService;

    // Inyección por constructor de los services de las llaves foráneas; empieza con los registros del script.
    public HistorialService(EquipoService equipoService) {
        this.equipoService = equipoService;
        agregar(new Historial(nuevoId(), 1, LocalDate.parse("2026-09-21"), "Ingreso", "El equipo llega de la donación y se registra en el inventario", "Recepción", "Taller"));
        agregar(new Historial(nuevoId(), 1, LocalDate.parse("2026-09-24"), "Reparación terminada", "Se amplió la memoria RAM y el equipo queda listo para asignarse", "Taller", "Almacén"));
        agregar(new Historial(nuevoId(), 2, LocalDate.parse("2026-10-20"), "Asignación", "La tableta se entrega a la Primaria Benito Juárez", "Almacén", "Primaria Benito Juárez"));
        agregar(new Historial(nuevoId(), 3, LocalDate.parse("2026-11-08"), "Asignación", "La laptop reparada se entrega al estudiante beneficiario", "Almacén", "Domicilio del beneficiario"));
        agregar(new Historial(nuevoId(), 5, LocalDate.parse("2026-11-16"), "Ingreso", "El celular llega de la donación y espera diagnóstico", "Recepción", "Taller"));
    }

    public Historial crear(CreateHistorialRequest datos) {
        validar(datos);
        return agregar(new Historial(nuevoId(), datos.idEquipo(), datos.fechaMovimiento(), datos.tipoMovimiento(), datos.descripcionMovimiento(), datos.ubicacionAnterior(), datos.ubicacionNueva()));
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Historial actualizar(int id, CreateHistorialRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Historial(id, datos.idEquipo(), datos.fechaMovimiento(), datos.tipoMovimiento(), datos.descripcionMovimiento(), datos.ubicacionAnterior(), datos.ubicacionNueva()));
    }

    // Los registros que pertenecen a un registro de Equipos
    public List<Historial> listarPorEquipo(int idEquipo) {
        return listarPor(registro -> registro.idEquipo() == idEquipo);
    }

    // Revisa obligatorios y que las llaves foráneas existan; si algo falla responde 400 con el mensaje
    private void validar(CreateHistorialRequest datos) {
        exigir(datos.fechaMovimiento() != null, "El campo fechaMovimiento es obligatorio");
        exigirTexto(datos.tipoMovimiento(), "tipoMovimiento");
        exigirTexto(datos.descripcionMovimiento(), "descripcionMovimiento");
        exigirTexto(datos.ubicacionAnterior(), "ubicacionAnterior");
        exigirTexto(datos.ubicacionNueva(), "ubicacionNueva");
        exigir(equipoService.buscarPorId(datos.idEquipo()) != null, "No existe el registro con ID_equipo " + datos.idEquipo());
    }
}
