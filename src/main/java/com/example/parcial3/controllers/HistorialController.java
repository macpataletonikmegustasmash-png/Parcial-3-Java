package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateHistorialRequest;
import com.example.parcial3.models.Historial;
import com.example.parcial3.services.HistorialService;
import jakarta.validation.Valid;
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

    public HistorialController(HistorialService historialService) {
        this.historialService = historialService;
    }

    @GetMapping
    public List<Historial> listar() {
        return historialService.listar();
    }

    @GetMapping("/{id}")
    public Historial buscarPorId(@PathVariable int id) {
        return historialService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Historial> crear(@Valid @RequestBody CreateHistorialRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(historialService.crear(datos));
    }

    @PutMapping("/{id}")
    public Historial actualizar(@PathVariable int id, @Valid @RequestBody CreateHistorialRequest datos) {
        return historialService.actualizar(id, datos);
    }
}