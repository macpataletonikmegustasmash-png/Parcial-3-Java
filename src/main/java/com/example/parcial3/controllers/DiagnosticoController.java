package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateDiagnosticoRequest;
import com.example.parcial3.models.Diagnostico;
import com.example.parcial3.models.Reparacion;
import com.example.parcial3.services.DiagnosticoService;
import com.example.parcial3.services.ReparacionService;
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
@RequestMapping("/api/diagnosticos")
public class DiagnosticoController {

    private final DiagnosticoService diagnosticoService;
    private final ReparacionService reparacionService;

    public DiagnosticoController(DiagnosticoService diagnosticoService, ReparacionService reparacionService) {
        this.diagnosticoService = diagnosticoService;
        this.reparacionService = reparacionService;
    }

    @GetMapping
    public List<Diagnostico> listar() {
        return diagnosticoService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Diagnostico> buscarPorId(@PathVariable int id) {
        Diagnostico registro = diagnosticoService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    @PostMapping
    public ResponseEntity<Diagnostico> crear(@RequestBody CreateDiagnosticoRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(diagnosticoService.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Diagnostico> actualizar(@PathVariable int id, @RequestBody CreateDiagnosticoRequest datos) {
        Diagnostico actualizado = diagnosticoService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @GetMapping("/{id}/reparaciones")
    public ResponseEntity<List<Reparacion>> listarReparaciones(@PathVariable int id) {
        if (diagnosticoService.buscarPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(reparacionService.listarPorDiagnostico(id));
    }
}
