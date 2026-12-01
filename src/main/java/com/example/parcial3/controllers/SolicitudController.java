package com.example.parcial3.controllers;

import com.example.parcial3.dto.CreateSolicitudRequest;
import com.example.parcial3.models.Solicitud;
import com.example.parcial3.security.RequiereRol;
import com.example.parcial3.security.Roles;
import com.example.parcial3.services.SolicitudService;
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
@RequestMapping("/api/solicitudes")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @GetMapping
    public List<Solicitud> listar() {
        return solicitudService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Solicitud> buscarPorId(@PathVariable int id) {
        Solicitud registro = solicitudService.buscarPorId(id);
        if (registro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(registro);
    }

    @PostMapping
    public ResponseEntity<Solicitud> crear(@RequestBody CreateSolicitudRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitudService.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Solicitud> actualizar(@PathVariable int id, @RequestBody CreateSolicitudRequest datos) {
        Solicitud actualizado = solicitudService.actualizar(id, datos);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @GetMapping("/pendientes")
    @RequiereRol({Roles.ADMIN, Roles.TECNICO})
    public List<Solicitud> listarPendientes() {
        return solicitudService.listarPendientes();
    }

    @PostMapping("/atender")
    @RequiereRol({Roles.ADMIN, Roles.TECNICO})
    public ResponseEntity<Solicitud> atenderSiguiente() {
        Solicitud atendida = solicitudService.atenderSiguiente();
        if (atendida == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atendida);
    }
}