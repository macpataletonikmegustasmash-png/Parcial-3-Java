package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateEquipoRequest;
import com.example.parcial3.models.Equipo;
import com.example.parcial3.models.Historial;
import com.example.parcial3.services.EquipoService;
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
@RequestMapping("/api/equipos")
public class EquipoController {

    private final EquipoService equipoService;
    private final HistorialService historialService;

    public EquipoController(EquipoService equipoService, HistorialService historialService) {
        this.equipoService = equipoService;
        this.historialService = historialService;
    }

    @GetMapping
    public List<Equipo> listar() {
        return equipoService.listar();
    }

    @GetMapping("/{id}")
    public Equipo buscarPorId(@PathVariable int id) {
        return equipoService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Equipo> crear(@Valid @RequestBody CreateEquipoRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(equipoService.crear(datos));
    }

    @PutMapping("/{id}")
    public Equipo actualizar(@PathVariable int id, @Valid @RequestBody CreateEquipoRequest datos) {
        return equipoService.actualizar(id, datos);
    }

    @GetMapping("/{id}/historial")
    public List<Historial> listarHistorial(@PathVariable int id) {
        return historialService.listarPorEquipo(id);
    }
}