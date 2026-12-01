package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateHistorialRequest;
import com.example.parcial3.models.Historial;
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
@RequestMapping("/api/historiales")
public class HistorialController {

    private final HistorialService historialService;

    // Inyección de dependencias por constructor: Spring nos pasa los services
    public HistorialController(HistorialService historialService) {
        this.historialService = historialService;
    }

    // GET /api/historiales -> 200 con la lista (vacía si no hay registros)
    @GetMapping
    public List<Historial> listar() {
        return historialService.listar();
    }

    // GET /api/historiales/{id} -> 200 con el registro, o 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Historial> buscarPorId(@PathVariable int id) {
        Historial registro = historialService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    // POST /api/historiales -> 201 con el registro creado (400 si los datos no son válidos)
    @PostMapping
    public ResponseEntity<Historial> crear(@RequestBody CreateHistorialRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(historialService.crear(datos));
    }

    // PUT /api/historiales/{id} -> 200 con el registro editado, o 404 si no existe
    @PutMapping("/{id}")
    public ResponseEntity<Historial> actualizar(@PathVariable int id, @RequestBody CreateHistorialRequest datos) {
        Historial actualizado = historialService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }
}
