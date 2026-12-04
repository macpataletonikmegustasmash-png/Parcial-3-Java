package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateDetalleComponenteRequest;
import com.example.parcial3.models.DetalleComponente;
import com.example.parcial3.services.DetalleComponenteService;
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
@RequestMapping("/api/detalle-componentes")
public class DetalleComponenteController {

    private final DetalleComponenteService detalleComponenteService;

    public DetalleComponenteController(DetalleComponenteService detalleComponenteService) {
        this.detalleComponenteService = detalleComponenteService;
    }

    @GetMapping
    public List<DetalleComponente> listar() {
        return detalleComponenteService.listar();
    }

    @GetMapping("/{id}")
    public DetalleComponente buscarPorId(@PathVariable int id) {
        return detalleComponenteService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<DetalleComponente> crear(@Valid @RequestBody CreateDetalleComponenteRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleComponenteService.crear(datos));
    }

    @PutMapping("/{id}")
    public DetalleComponente actualizar(@PathVariable int id, @Valid @RequestBody CreateDetalleComponenteRequest datos) {
        return detalleComponenteService.actualizar(id, datos);
    }
}
