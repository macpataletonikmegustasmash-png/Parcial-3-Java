package com.example.parcial3.services;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public abstract class ServicioBase {

    // Si la condición no se cumple responde 400 con el mensaje (ManejadorErrores lo convierte en {"message": ...})
    protected void exigir(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensaje);
        }
    }

    protected void exigirTexto(String valor, String campo) {
        exigir(valor != null && !valor.isBlank(), "El campo " + campo + " es obligatorio");
    }
}
