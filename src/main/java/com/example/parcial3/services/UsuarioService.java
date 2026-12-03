package com.example.parcial3.services;

import com.example.parcial3.dto.CreateUsuarioRequest;
import com.example.parcial3.models.Rol;
import com.example.parcial3.models.Usuario;
import com.example.parcial3.repositories.RolRepository;
import com.example.parcial3.repositories.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class UsuarioService extends ServicioBase {

    private static final List<String> ROLES_CON_MODULO = List.of("donador", "tecnico", "beneficiario");
    private static final List<String> ESTADOS = List.of("activo", "baja");

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository usuarioRepository, RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
    }

    public List<Usuario> listar() {
        return usuarioRepository.listarUsuarios();
    }

    public Usuario buscarPorId(int id) {
        return usuarioRepository.buscarUsuario(id);
    }

    public Usuario crear(CreateUsuarioRequest datos) {
        validar(datos, 0);
        exigirTexto(datos.contrasenaUsuario(), "contrasenaUsuario");
        exigir(!tieneModulo(datos.idRol()), "Ese rol se registra desde su propio módulo");
        LocalDate fecha = datos.fechaRegistroUsuario() != null ? datos.fechaRegistroUsuario() : LocalDate.now();
        return usuarioRepository.crearUsuario(new Usuario(0, datos.idRol(), datos.nombreUsuario(), datos.apUsuario(),
                datos.amUsuario(), datos.correoUsuario().trim().toLowerCase(),
                encoder.encode(datos.contrasenaUsuario()), datos.telefonoUsuario(), fecha, datos.estadoUsuario()));
    }

    public Usuario actualizar(int id, CreateUsuarioRequest datos) {
        Usuario actual = usuarioRepository.buscarUsuario(id);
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
        return usuarioRepository.actualizarUsuario(new Usuario(id, datos.idRol(), datos.nombreUsuario(),
                datos.apUsuario(), datos.amUsuario(), datos.correoUsuario().trim().toLowerCase(), contrasena,
                datos.telefonoUsuario(), fecha, datos.estadoUsuario()));
    }

    private boolean tieneModulo(int idRol) {
        Rol rol = rolRepository.buscarPorId(idRol);
        return rol != null && ROLES_CON_MODULO.contains(rol.nombreRol().toLowerCase());
    }

    private void validar(CreateUsuarioRequest datos, int idActual) {
        exigirTexto(datos.nombreUsuario(), "nombreUsuario");
        exigirTexto(datos.apUsuario(), "apUsuario");
        exigirTexto(datos.amUsuario(), "amUsuario");
        exigirTexto(datos.correoUsuario(), "correoUsuario");
        exigirTexto(datos.telefonoUsuario(), "telefonoUsuario");
        exigir(ESTADOS.contains(datos.estadoUsuario()), "El estado debe ser activo o baja");
        exigir(rolRepository.buscarPorId(datos.idRol()) != null, "No existe el registro con ID_rol " + datos.idRol());
        exigir(!usuarioRepository.existeCorreoEnOtro(datos.correoUsuario().trim(), idActual),
                "Ya existe un usuario con ese correo");
    }
}