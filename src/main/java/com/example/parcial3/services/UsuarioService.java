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
    private static final String ROL_CON_MODULO = "Ese rol se registra desde su propio módulo";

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
        Usuario usuario = usuarioRepository.buscarUsuario(id);
        exigirExiste(usuario, "No existe el usuario " + id);
        return usuario;
    }

    public Usuario crear(CreateUsuarioRequest datos) {
        validar(datos, 0);
        exigir(datos.contrasenaUsuario() != null && !datos.contrasenaUsuario().isBlank(),
                "El campo contrasenaUsuario es obligatorio");
        exigir(!tieneModulo(datos.idRol()), ROL_CON_MODULO);
        LocalDate fecha = datos.fechaRegistroUsuario() != null ? datos.fechaRegistroUsuario() : LocalDate.now();
        return usuarioRepository.crearUsuario(new Usuario(0, datos.idRol(), datos.nombreUsuario(), datos.apUsuario(),
                datos.amUsuario(), datos.correoUsuario().trim().toLowerCase(),
                encoder.encode(datos.contrasenaUsuario()), datos.telefonoUsuario(), fecha, datos.estadoUsuario()));
    }

    public Usuario actualizar(int id, CreateUsuarioRequest datos) {
        Usuario actual = buscarPorId(id);
        validar(datos, id);
        if (tieneModulo(actual.idRol())) {
            exigir(datos.idRol() == actual.idRol(), "El rol de este usuario se maneja desde su propio módulo");
        } else {
            exigir(!tieneModulo(datos.idRol()), ROL_CON_MODULO);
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
        exigir(rolRepository.buscarPorId(datos.idRol()) != null, "No existe el rol " + datos.idRol());
        if (datos.contrasenaUsuario() != null && !datos.contrasenaUsuario().isBlank()) {
            exigir(datos.contrasenaUsuario().length() >= 6, "La contraseña debe tener al menos 6 caracteres");
        }
        exigir(!usuarioRepository.existeCorreoEnOtro(datos.correoUsuario().trim(), idActual),
                "Ya existe un usuario con ese correo");
    }
}