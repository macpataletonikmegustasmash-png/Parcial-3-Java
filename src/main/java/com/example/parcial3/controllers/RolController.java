package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateRolRequest;
import com.example.parcial3.models.Rol;
import com.example.parcial3.security.RequiereRol;
import com.example.parcial3.security.Roles;
import com.example.parcial3.services.RolService;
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
@RequestMapping("/api/roles")
public class RolController {

    private final RolService rolService;

    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    @GetMapping
    @RequiereRol(Roles.ADMIN)
    public List<Rol> listar() {
        return rolService.listar();
    }

    @GetMapping("/{id}")
    @RequiereRol(Roles.ADMIN)
    public Rol buscarPorId(@PathVariable int id) {
        return rolService.buscarPorId(id);
    }

    @PostMapping
    @RequiereRol(Roles.ADMIN)
    public ResponseEntity<Rol> crear(@Valid @RequestBody CreateRolRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(rolService.crear(datos));
    }

    @PutMapping("/{id}")
    @RequiereRol(Roles.ADMIN)
    public Rol actualizar(@PathVariable int id, @Valid @RequestBody CreateRolRequest datos) {
        return rolService.actualizar(id, datos);
    }
}