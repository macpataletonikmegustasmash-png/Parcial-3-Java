package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateComponenteRequest;
import com.example.parcial3.models.Componente;
import com.example.parcial3.services.ComponenteService;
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
@RequestMapping("/api/componentes")
public class ComponenteController {

    private final ComponenteService componenteService;

    public ComponenteController(ComponenteService componenteService) {
        this.componenteService = componenteService;
    }

    @GetMapping
    public List<Componente> listar() {
        return componenteService.listar();
    }

    @GetMapping("/{id}")
    public Componente buscarPorId(@PathVariable int id) {
        return componenteService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Componente> crear(@Valid @RequestBody CreateComponenteRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(componenteService.crear(datos));
    }

    @PutMapping("/{id}")
    public Componente actualizar(@PathVariable int id, @Valid @RequestBody CreateComponenteRequest datos) {
        return componenteService.actualizar(id, datos);
    }
}
