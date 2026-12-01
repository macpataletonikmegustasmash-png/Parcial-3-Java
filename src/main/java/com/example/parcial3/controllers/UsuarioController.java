package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateUsuarioRequest;
import com.example.parcial3.models.Usuario;
import com.example.parcial3.security.RequiereRol;
import com.example.parcial3.security.Roles;
import com.example.parcial3.services.UsuarioService;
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

// Solo el administrador entra a Usuarios (igual que permisos.js en la página)
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // GET /api/usuarios -> 200 con la lista (sin contraseñas)
    @GetMapping
    @RequiereRol(Roles.ADMIN)
    public List<Usuario> listar() {
        return usuarioService.listar();
    }

    // GET /api/usuarios/{id} -> 200 con el usuario, o 404 si no existe
    @GetMapping("/{id}")
    @RequiereRol(Roles.ADMIN)
    public ResponseEntity<Usuario> buscarPorId(@PathVariable int id) {
        Usuario usuario = usuarioService.buscarPorId(id);
        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuario);
    }

    // POST /api/usuarios -> 201 con el usuario creado (400 si los datos no son válidos)
    @PostMapping
    @RequiereRol(Roles.ADMIN)
    public ResponseEntity<Usuario> crear(@RequestBody CreateUsuarioRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.crear(datos));
    }

    // PUT /api/usuarios/{id} -> 200 con el usuario editado, o 404 si no existe
    @PutMapping("/{id}")
    @RequiereRol(Roles.ADMIN)
    public ResponseEntity<Usuario> actualizar(@PathVariable int id, @RequestBody CreateUsuarioRequest datos) {
        Usuario actualizado = usuarioService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }
}
