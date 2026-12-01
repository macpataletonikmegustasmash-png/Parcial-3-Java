package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateDonacionRequest;
import com.example.parcial3.models.Donacion;
import com.example.parcial3.models.Equipo;
import com.example.parcial3.services.DonacionService;
import com.example.parcial3.services.EquipoService;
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

    // Inyección de dependencias por constructor: Spring nos pasa los services
    public DonacionController(DonacionService donacionService, EquipoService equipoService) {
        this.donacionService = donacionService;
        this.equipoService = equipoService;
    }

    // GET /api/donaciones -> 200 con la lista (vacía si no hay registros)
    @GetMapping
    public List<Donacion> listar() {
        return donacionService.listar();
    }

    // GET /api/donaciones/{id} -> 200 con el registro, o 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Donacion> buscarPorId(@PathVariable int id) {
        Donacion registro = donacionService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    // POST /api/donaciones -> 201 con el registro creado (400 si los datos no son válidos)
    @PostMapping
    public ResponseEntity<Donacion> crear(@RequestBody CreateDonacionRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(donacionService.crear(datos));
    }

    // PUT /api/donaciones/{id} -> 200 con el registro editado, o 404 si no existe
    @PutMapping("/{id}")
    public ResponseEntity<Donacion> actualizar(@PathVariable int id, @RequestBody CreateDonacionRequest datos) {
        Donacion actualizado = donacionService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    // GET /api/donaciones/{id}/equipos -> 200 con sus equipos, o 404 si no existe
    @GetMapping("/{id}/equipos")
    public ResponseEntity<List<Equipo>> listarEquipos(@PathVariable int id) {
        if (donacionService.buscarPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(equipoService.listarPorDonacion(id));
    }
}
