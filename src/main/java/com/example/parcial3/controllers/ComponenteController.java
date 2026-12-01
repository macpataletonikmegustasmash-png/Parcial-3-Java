package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateComponenteRequest;
import com.example.parcial3.models.Componente;
import com.example.parcial3.services.ComponenteService;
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

    // Inyección de dependencias por constructor: Spring nos pasa los services
    public ComponenteController(ComponenteService componenteService) {
        this.componenteService = componenteService;
    }

    // GET /api/componentes -> 200 con la lista (vacía si no hay registros)
    @GetMapping
    public List<Componente> listar() {
        return componenteService.listar();
    }

    // GET /api/componentes/{id} -> 200 con el registro, o 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Componente> buscarPorId(@PathVariable int id) {
        Componente registro = componenteService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    @PostMapping
    public ResponseEntity<Componente> crear(@RequestBody CreateComponenteRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(componenteService.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Componente> actualizar(@PathVariable int id, @RequestBody CreateComponenteRequest datos) {
        Componente actualizado = componenteService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }
}