package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateTecnicoRequest;
import com.example.parcial3.models.Tecnico;
import com.example.parcial3.services.TecnicoService;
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
@RequestMapping("/api/tecnicos")
public class TecnicoController {

    private final TecnicoService tecnicoService;

    // Inyección de dependencias por constructor: Spring nos pasa los services
    public TecnicoController(TecnicoService tecnicoService) {
        this.tecnicoService = tecnicoService;
    }

    // GET /api/tecnicos -> 200 con la lista (vacía si no hay registros)
    @GetMapping
    public List<Tecnico> listar() {
        return tecnicoService.listar();
    }

    // GET /api/tecnicos/{id} -> 200 con el registro, o 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Tecnico> buscarPorId(@PathVariable int id) {
        Tecnico registro = tecnicoService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    // POST /api/tecnicos -> 201 con el registro creado (400 si los datos no son válidos)
    @PostMapping
    public ResponseEntity<Tecnico> crear(@RequestBody CreateTecnicoRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tecnicoService.crear(datos));
    }

    // PUT /api/tecnicos/{id} -> 200 con el registro editado, o 404 si no existe
    @PutMapping("/{id}")
    public ResponseEntity<Tecnico> actualizar(@PathVariable int id, @RequestBody CreateTecnicoRequest datos) {
        Tecnico actualizado = tecnicoService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }
}