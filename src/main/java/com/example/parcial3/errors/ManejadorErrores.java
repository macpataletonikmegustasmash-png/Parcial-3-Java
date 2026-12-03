package com.example.parcial3.errors;

import com.example.parcial3.dto.Mensaje;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

// Todos los errores salen como {"message": "..."} con su código
@RestControllerAdvice
public class ManejadorErrores {

    private static final Logger log = LoggerFactory.getLogger(ManejadorErrores.class);

    // 400, 401, 403 y 404 que lanzan los services y el AuthInterceptor
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Mensaje> manejar(ResponseStatusException e) {
        return ResponseEntity.status(e.getStatusCode()).body(new Mensaje(e.getReason()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Mensaje> jsonInvalido() {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new Mensaje("El cuerpo de la petición no es un JSON válido"));
    }

    // Las validaciones de los DTO (@Valid)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Mensaje> datosInvalidos(MethodArgumentNotValidException e) {
        String mensaje = e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return ResponseEntity.badRequest().body(new Mensaje(mensaje));
    }

    // Por ejemplo /api/equipos/abc: el id tiene que ser un número
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Mensaje> tipoInvalido(MethodArgumentTypeMismatchException e) {
        return ResponseEntity.badRequest().body(new Mensaje("El valor de " + e.getName() + " no es válido"));
    }

    // Cualquier otro error. Los de Spring (ruta que no existe, método no permitido) ya traen su código;
    // lo demás es un error del servidor: se escribe en el log y se responde 500.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Mensaje> otroError(Exception e) {
        if (e instanceof ErrorResponse respuesta) {
            String mensaje = respuesta.getStatusCode().value() == 404 ? "La ruta no existe" : "La petición no es válida";
            return ResponseEntity.status(respuesta.getStatusCode()).body(new Mensaje(mensaje));
        }
        log.error("Error no controlado", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new Mensaje("Ocurrió un error en el servidor"));
    }
}
