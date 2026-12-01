package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateCategoriaRequest;
import com.example.parcial3.models.Categoria;
import com.example.parcial3.services.CategoriaService;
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
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    // Inyección de dependencias por constructor: Spring nos pasa los services
    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // GET /api/categorias -> 200 con la lista (vacía si no hay registros)
    @GetMapping
    public List<Categoria> listar() {
        return categoriaService.listar();
    }

    // GET /api/categorias/{id} -> 200 con el registro, o 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> buscarPorId(@PathVariable int id) {
        Categoria registro = categoriaService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    // POST /api/categorias -> 201 con el registro creado (400 si los datos no son válidos)
    @PostMapping
    public ResponseEntity<Categoria> crear(@RequestBody CreateCategoriaRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.crear(datos));
    }

    // PUT /api/categorias/{id} -> 200 con el registro editado, o 404 si no existe
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizar(@PathVariable int id, @RequestBody CreateCategoriaRequest datos) {
        Categoria actualizado = categoriaService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }
}
