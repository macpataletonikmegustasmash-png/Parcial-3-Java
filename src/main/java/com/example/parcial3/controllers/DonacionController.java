package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateDonacionRequest;
import com.example.parcial3.models.Donacion;
import com.example.parcial3.models.Equipo;
import com.example.parcial3.services.DonacionService;
import com.example.parcial3.services.EquipoService;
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
@RequestMapping("/api/donaciones")
public class DonacionController {

    private final DonacionService donacionService;
    private final EquipoService equipoService;

    public DonacionController(DonacionService donacionService, EquipoService equipoService) {
        this.donacionService = donacionService;
        this.equipoService = equipoService;
    }

    @GetMapping
    public List<Donacion> listar() {
        return donacionService.listar();
    }

    @GetMapping("/{id}")
    public Donacion buscarPorId(@PathVariable int id) {
        return donacionService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Donacion> crear(@Valid @RequestBody CreateDonacionRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(donacionService.crear(datos));
    }

    @PutMapping("/{id}")
    public Donacion actualizar(@PathVariable int id, @Valid @RequestBody CreateDonacionRequest datos) {
        return donacionService.actualizar(id, datos);
    }

    @GetMapping("/{id}/equipos")
    public List<Equipo> listarEquipos(@PathVariable int id) {
        return equipoService.listarPorDonacion(id);
    }
}