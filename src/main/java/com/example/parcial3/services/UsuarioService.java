package com.example.parcial3.services;

import com.example.parcial3.dto.CreateUsuarioRequest;
import com.example.parcial3.models.Rol;
import com.example.parcial3.models.Usuario;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

// Módulo Usuarios en memoria. Sigue la misma regla que la página web:
// desde aquí solo se crean administradores y voluntarios; donador, técnico y beneficiario
// tienen su propio módulo, y a un usuario que ya tiene uno de esos roles no se le cambia.
@Service
public class UsuarioService extends ServicioEnMemoria<Usuario> {

    private static final List<String> ROLES_CON_MODULO = List.of("donador", "tecnico", "beneficiario");
    private static final List<String> ESTADOS = List.of("activo", "baja");

    private final RolService rolService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioService(RolService rolService) {
        this.rolService = rolService;
        agregar(new Usuario(nuevoId(), 1, "Carlos", "Méndez", "Ruiz", "admin@reparatec.mx", "$2b$10$Xk9pQ2", "2221002000", LocalDate.parse("2026-09-01"), "activo"));
        agregar(new Usuario(nuevoId(), 2, "Laura", "Pérez", "Hernández", "laura.perez@reparatec.mx", "$2b$10$Lp4rT8", "2221234567", LocalDate.parse("2026-09-05"), "activo"));
        agregar(new Usuario(nuevoId(), 3, "TechSolutions", "-", "-", "contacto@techsolutions.mx", "$2b$10$Ts7mW1", "2223456789", LocalDate.parse("2026-09-10"), "activo"));
        agregar(new Usuario(nuevoId(), 4, "Ana", "López", "Martínez", "ana.lopez@correo.mx", "$2b$10$Al3nZ6", "2225678901", LocalDate.parse("2026-10-08"), "activo"));
        agregar(new Usuario(nuevoId(), 5, "Raul", "Paredez", "Perez", "rulo@umad.mx", "$2b$432u1fyY", "2228456689", LocalDate.parse("2026-10-22"), "baja"));
    }

    public Usuario crear(CreateUsuarioRequest datos) {
        validar(datos, 0);
        exigirTexto(datos.contrasenaUsuario(), "contrasenaUsuario");
        exigir(!tieneModulo(datos.idRol()), "Ese rol se registra desde su propio módulo");
        LocalDate fecha = datos.fechaRegistroUsuario() != null ? datos.fechaRegistroUsuario() : LocalDate.now();
        return agregar(new Usuario(nuevoId(), datos.idRol(), datos.nombreUsuario(), datos.apUsuario(),
                datos.amUsuario(), datos.correoUsuario().trim().toLowerCase(),
                encoder.encode(datos.contrasenaUsuario()), datos.telefonoUsuario(), fecha, datos.estadoUsuario()));
    }

    // Regresa null si el id no existe. Si la contraseña viene vacía se conserva la anterior.
    public Usuario actualizar(int id, CreateUsuarioRequest datos) {
        Usuario actual = buscarPorId(id);
        if (actual == null) {
            return null;
        }
        validar(datos, id);
        if (tieneModulo(actual.idRol())) {
            exigir(datos.idRol() == actual.idRol(), "El rol de este usuario se maneja desde su propio módulo");
        } else {
            exigir(!tieneModulo(datos.idRol()), "Ese rol se registra desde su propio módulo");
        }
        String contrasena = datos.contrasenaUsuario() == null || datos.contrasenaUsuario().isBlank()
                ? actual.contrasenaUsuario()
                : encoder.encode(datos.contrasenaUsuario());
        LocalDate fecha = datos.fechaRegistroUsuario() != null ? datos.fechaRegistroUsuario() : actual.fechaRegistroUsuario();
        return reemplazar(id, new Usuario(id, datos.idRol(), datos.nombreUsuario(), datos.apUsuario(),
                datos.amUsuario(), datos.correoUsuario().trim().toLowerCase(), contrasena,
                datos.telefonoUsuario(), fecha, datos.estadoUsuario()));
    }

    private boolean tieneModulo(int idRol) {
        Rol rol = rolService.buscarPorId(idRol);
        return rol != null && ROLES_CON_MODULO.contains(rol.nombreRol().toLowerCase());
    }

    // idActual = 0 al crear; al editar se ignora el propio usuario en la revisión del correo
    private void validar(CreateUsuarioRequest datos, int idActual) {
        exigirTexto(datos.nombreUsuario(), "nombreUsuario");
        exigirTexto(datos.apUsuario(), "apUsuario");
        exigirTexto(datos.amUsuario(), "amUsuario");
        exigirTexto(datos.correoUsuario(), "correoUsuario");
        exigirTexto(datos.telefonoUsuario(), "telefonoUsuario");
        exigir(ESTADOS.contains(datos.estadoUsuario()), "El estado debe ser activo o baja");
        exigir(rolService.buscarPorId(datos.idRol()) != null, "No existe el registro con ID_rol " + datos.idRol());
        String correo = datos.correoUsuario().trim().toLowerCase();
        // Igual que el UNIQUE de correoUsuario en el script
        exigir(listarPor(usuario -> usuario.correoUsuario().equals(correo) && usuario.id() != idActual).isEmpty(),
                "Ya existe un usuario con ese correo");
    }
}
