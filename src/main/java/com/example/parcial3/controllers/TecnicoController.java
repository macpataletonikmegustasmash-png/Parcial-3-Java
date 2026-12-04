package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateTecnicoRequest;
import com.example.parcial3.models.Tecnico;
import com.example.parcial3.services.TecnicoService;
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
@RequestMapping("/api/tecnicos")
public class TecnicoController {

    private final TecnicoService tecnicoService;

    public TecnicoController(TecnicoService tecnicoService) {
        this.tecnicoService = tecnicoService;
    }

    @GetMapping
    public List<Tecnico> listar() {
        return tecnicoService.listar();
    }

    @GetMapping("/{id}")
    public Tecnico buscarPorId(@PathVariable int id) {
        return tecnicoService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Tecnico> crear(@Valid @RequestBody CreateTecnicoRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tecnicoService.crear(datos));
    }

    @PutMapping("/{id}")
    public Tecnico actualizar(@PathVariable int id, @Valid @RequestBody CreateTecnicoRequest datos) {
        return tecnicoService.actualizar(id, datos);
    }
}
