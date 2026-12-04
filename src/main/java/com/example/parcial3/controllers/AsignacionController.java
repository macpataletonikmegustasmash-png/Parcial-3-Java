package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateAsignacionRequest;
import com.example.parcial3.models.Asignacion;
import com.example.parcial3.services.AsignacionService;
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
@RequestMapping("/api/asignaciones")
public class AsignacionController {

    private final AsignacionService asignacionService;

    public AsignacionController(AsignacionService asignacionService) {
        this.asignacionService = asignacionService;
    }

    @GetMapping
    public List<Asignacion> listar() {
        return asignacionService.listar();
    }

    @GetMapping("/{id}")
    public Asignacion buscarPorId(@PathVariable int id) {
        return asignacionService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Asignacion> crear(@Valid @RequestBody CreateAsignacionRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(asignacionService.crear(datos));
    }

    @PutMapping("/{id}")
    public Asignacion actualizar(@PathVariable int id, @Valid @RequestBody CreateAsignacionRequest datos) {
        return asignacionService.actualizar(id, datos);
    }
}
