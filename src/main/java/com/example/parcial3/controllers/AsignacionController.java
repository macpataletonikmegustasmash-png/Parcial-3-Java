package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateAsignacionRequest;
import com.example.parcial3.models.Asignacion;
import com.example.parcial3.services.AsignacionService;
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
    public ResponseEntity<Asignacion> buscarPorId(@PathVariable int id) {
        Asignacion registro = asignacionService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    @PostMapping
    public ResponseEntity<Asignacion> crear(@RequestBody CreateAsignacionRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(asignacionService.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Asignacion> actualizar(@PathVariable int id, @RequestBody CreateAsignacionRequest datos) {
        Asignacion actualizado = asignacionService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }
}
