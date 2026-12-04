package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateBeneficiarioRequest;
import com.example.parcial3.models.Beneficiario;
import com.example.parcial3.services.BeneficiarioService;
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
    public Beneficiario buscarPorId(@PathVariable int id) {
        return beneficiarioService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Beneficiario> crear(@Valid @RequestBody CreateBeneficiarioRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(beneficiarioService.crear(datos));
    }

    @PutMapping("/{id}")
    public Beneficiario actualizar(@PathVariable int id, @Valid @RequestBody CreateBeneficiarioRequest datos) {
        return beneficiarioService.actualizar(id, datos);
    }
}
