package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateUsuarioRequest;
import com.example.parcial3.models.Usuario;
import com.example.parcial3.security.RequiereRol;
import com.example.parcial3.security.Roles;
import com.example.parcial3.services.UsuarioService;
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
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    @RequiereRol(Roles.ADMIN)
    public List<Usuario> listar() {
        return usuarioService.listar();
    }

    @GetMapping("/{id}")
    @RequiereRol(Roles.ADMIN)
    public Usuario buscarPorId(@PathVariable int id) {
        return usuarioService.buscarPorId(id);
    }

    @PostMapping
    @RequiereRol(Roles.ADMIN)
    public ResponseEntity<Usuario> crear(@Valid @RequestBody CreateUsuarioRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.crear(datos));
    }

    @PutMapping("/{id}")
    @RequiereRol(Roles.ADMIN)
    public Usuario actualizar(@PathVariable int id, @Valid @RequestBody CreateUsuarioRequest datos) {
        return usuarioService.actualizar(id, datos);
    }
}