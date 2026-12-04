package com.example.parcial3.services;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public abstract class ServicioBase {

    // 400: los datos no se pueden guardar (por ejemplo, una llave foránea que no existe)
    protected void exigir(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensaje);
        }
    }

    // 404: el registro que se pidió no existe
    protected void exigirExiste(Object registro, String mensaje) {
        if (registro == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, mensaje);
        }
    }
}