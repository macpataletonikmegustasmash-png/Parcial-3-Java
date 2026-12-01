package com.example.parcial3.services;

import com.example.parcial3.dto.CreateRolRequest;
import com.example.parcial3.models.Rol;
import org.springframework.stereotype.Service;

// Guarda los registros de Roles en memoria, dentro de la lista doblemente ligada de ServicioEnMemoria.
@Service
public class RolService extends ServicioEnMemoria<Rol> {

    // Inyección por constructor; empieza con los registros del script.
    public RolService() {
        agregar(new Rol(nuevoId(), "administrador", "Administra usuarios, catálogos y la operación de la plataforma.", "activo"));
        agregar(new Rol(nuevoId(), "tecnico", "Registra diagnósticos y reparaciones de los equipos.", "activo"));
        agregar(new Rol(nuevoId(), "donador", "Registra los equipos que entrega en donación.", "activo"));
        agregar(new Rol(nuevoId(), "beneficiario", "Solicita equipos y da seguimiento a su entrega.", "activo"));
        agregar(new Rol(nuevoId(), "voluntario", "Apoya en la recolección y entrega de equipos.", "activo"));
    }

    public Rol crear(CreateRolRequest datos) {
        validar(datos);
        return agregar(new Rol(nuevoId(), datos.nombreRol(), datos.descripcionRol(), datos.estadoRol()));
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Rol actualizar(int id, CreateRolRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Rol(id, datos.nombreRol(), datos.descripcionRol(), datos.estadoRol()));
    }

    // Revisa obligatorios; si algo falla responde 400 con el mensaje
    private void validar(CreateRolRequest datos) {
        exigirTexto(datos.nombreRol(), "nombreRol");
        exigirTexto(datos.descripcionRol(), "descripcionRol");
        exigirTexto(datos.estadoRol(), "estadoRol");
    }
}
