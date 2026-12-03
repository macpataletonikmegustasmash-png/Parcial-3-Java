package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateEvaluacionRequest;
import com.example.parcial3.models.Evaluacion;
import com.example.parcial3.services.EvaluacionService;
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
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @GetMapping
    public List<Evaluacion> listar() {
        return evaluacionService.listar();
    }

    @GetMapping("/{id}")
    public Evaluacion buscarPorId(@PathVariable int id) {
        return evaluacionService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Evaluacion> crear(@Valid @RequestBody CreateEvaluacionRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(evaluacionService.crear(datos));
    }

    @PutMapping("/{id}")
    public Evaluacion actualizar(@PathVariable int id, @Valid @RequestBody CreateEvaluacionRequest datos) {
        return evaluacionService.actualizar(id, datos);
    }
}
