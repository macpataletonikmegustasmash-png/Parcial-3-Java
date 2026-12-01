package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateBeneficiarioRequest;
import com.example.parcial3.models.Beneficiario;
import com.example.parcial3.services.BeneficiarioService;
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
@RequestMapping("/api/beneficiarios")
public class BeneficiarioController {

    private final BeneficiarioService beneficiarioService;

    public BeneficiarioController(BeneficiarioService beneficiarioService) {
        this.beneficiarioService = beneficiarioService;
    }

    @GetMapping
    public List<Beneficiario> listar() {
        return beneficiarioService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Beneficiario> buscarPorId(@PathVariable int id) {
        Beneficiario registro = beneficiarioService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    @PostMapping
    public ResponseEntity<Beneficiario> crear(@RequestBody CreateBeneficiarioRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(beneficiarioService.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Beneficiario> actualizar(@PathVariable int id, @RequestBody CreateBeneficiarioRequest datos) {
        Beneficiario actualizado = beneficiarioService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }
}
