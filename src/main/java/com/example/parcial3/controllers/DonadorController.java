package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateDonadorRequest;
import com.example.parcial3.models.Donador;
import com.example.parcial3.services.DonadorService;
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
@RequestMapping("/api/donadores")
public class DonadorController {

    private final DonadorService donadorService;

    // Inyección de dependencias por constructor: Spring nos pasa los services
    public DonadorController(DonadorService donadorService) {
        this.donadorService = donadorService;
    }

    // GET /api/donadores -> 200 con la lista (vacía si no hay registros)
    @GetMapping
    public List<Donador> listar() {
        return donadorService.listar();
    }

    // GET /api/donadores/{id} -> 200 con el registro, o 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Donador> buscarPorId(@PathVariable int id) {
        Donador registro = donadorService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    // POST /api/donadores -> 201 con el registro creado (400 si los datos no son válidos)
    @PostMapping
    public ResponseEntity<Donador> crear(@RequestBody CreateDonadorRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(donadorService.crear(datos));
    }

    // PUT /api/donadores/{id} -> 200 con el registro editado, o 404 si no existe
    @PutMapping("/{id}")
    public ResponseEntity<Donador> actualizar(@PathVariable int id, @RequestBody CreateDonadorRequest datos) {
        Donador actualizado = donadorService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }
}
