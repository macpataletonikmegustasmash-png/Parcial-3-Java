package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateRolRequest;
import com.example.parcial3.models.Rol;
import com.example.parcial3.security.RequiereRol;
import com.example.parcial3.security.Roles;
import com.example.parcial3.services.RolService;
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

    // Inyección de dependencias por constructor: Spring nos pasa los services
    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    // GET /api/roles -> 200 con la lista (vacía si no hay registros)
    @GetMapping
    @RequiereRol(Roles.ADMIN)
    public List<Rol> listar() {
        return rolService.listar();
    }

    // GET /api/roles/{id} -> 200 con el registro, o 404 si no existe
    @GetMapping("/{id}")
    @RequiereRol(Roles.ADMIN)
    public ResponseEntity<Rol> buscarPorId(@PathVariable int id) {
        Rol registro = rolService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    // POST /api/roles -> 201 con el registro creado (400 si los datos no son válidos)
    @PostMapping
    @RequiereRol(Roles.ADMIN)
    public ResponseEntity<Rol> crear(@RequestBody CreateRolRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(rolService.crear(datos));
    }

    // PUT /api/roles/{id} -> 200 con el registro editado, o 404 si no existe
    @PutMapping("/{id}")
    @RequiereRol(Roles.ADMIN)
    public ResponseEntity<Rol> actualizar(@PathVariable int id, @RequestBody CreateRolRequest datos) {
        Rol actualizado = rolService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }
}
