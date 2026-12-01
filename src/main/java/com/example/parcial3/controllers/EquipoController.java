package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateEquipoRequest;
import com.example.parcial3.models.Equipo;
import com.example.parcial3.models.Historial;
import com.example.parcial3.services.EquipoService;
import com.example.parcial3.services.HistorialService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    private final EquipoService equipoService;
    private final HistorialService historialService;

    // Inyección de dependencias por constructor: Spring nos pasa los services
    public EquipoController(EquipoService equipoService, HistorialService historialService) {
        this.equipoService = equipoService;
        this.historialService = historialService;
    }

    // GET /api/equipos -> 200 con la lista (vacía si no hay registros)
    @GetMapping
    public List<Equipo> listar() {
        return equipoService.listar();
    }

    // GET /api/equipos/{id} -> 200 con el registro, o 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Equipo> buscarPorId(@PathVariable int id) {
        Equipo registro = equipoService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    // POST /api/equipos -> 201 con el registro creado (400 si los datos no son válidos)
    @PostMapping
    public ResponseEntity<Equipo> crear(@RequestBody CreateEquipoRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(equipoService.crear(datos));
    }

    // PUT /api/equipos/{id} -> 200 con el registro editado, o 404 si no existe
    @PutMapping("/{id}")
    public ResponseEntity<Equipo> actualizar(@PathVariable int id, @RequestBody CreateEquipoRequest datos) {
        Equipo actualizado = equipoService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    // GET /api/equipos/{id}/historial -> 200 con sus movimientos, o 404 si no existe
    @GetMapping("/{id}/historial")
    public ResponseEntity<List<Historial>> listarHistorial(@PathVariable int id) {
        if (equipoService.buscarPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(historialService.listarPorEquipo(id));
    }
}
