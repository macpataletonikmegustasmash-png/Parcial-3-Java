package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateReparacionRequest;
import com.example.parcial3.models.DetalleComponente;
import com.example.parcial3.models.Reparacion;
import com.example.parcial3.services.DetalleComponenteService;
import com.example.parcial3.services.ReparacionService;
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
@RequestMapping("/api/reparaciones")
public class ReparacionController {

    private final ReparacionService reparacionService;
    private final DetalleComponenteService detalleComponenteService;

    public ReparacionController(ReparacionService reparacionService, DetalleComponenteService detalleComponenteService) {
        this.reparacionService = reparacionService;
        this.detalleComponenteService = detalleComponenteService;
    }

    @GetMapping
    public List<Reparacion> listar() {
        return reparacionService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reparacion> buscarPorId(@PathVariable int id) {
        Reparacion registro = reparacionService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    @PostMapping
    public ResponseEntity<Reparacion> crear(@RequestBody CreateReparacionRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reparacionService.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reparacion> actualizar(@PathVariable int id, @RequestBody CreateReparacionRequest datos) {
        Reparacion actualizado = reparacionService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @GetMapping("/{id}/componentes")
    public ResponseEntity<List<DetalleComponente>> listarComponentes(@PathVariable int id) {
        if (reparacionService.buscarPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(detalleComponenteService.listarPorReparacion(id));
    }
}
