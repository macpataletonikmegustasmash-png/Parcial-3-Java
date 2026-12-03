package com.example.parcial3.repositories;

import com.example.parcial3.models.Cuenta;
import com.example.parcial3.models.Usuario;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepository {

    private final JdbcTemplate jdbc;

    public UsuarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Cuenta> MAPPER = (rs, fila) -> new Cuenta(
            rs.getInt("ID_usuario"),
            rs.getString("nombreUsuario"),
            rs.getString("correoUsuario"),
            rs.getString("contrasenaUsuario"),
            rs.getString("telefonoUsuario"),
            rs.getObject("fechaRegistroUsuario", LocalDate.class),
            rs.getString("estadoUsuario"),
            rs.getString("nombreRol"));

    private static final String SELECT = """
            SELECT u.ID_usuario, u.nombreUsuario, u.correoUsuario, u.contrasenaUsuario,
                   u.telefonoUsuario, u.fechaRegistroUsuario, u.estadoUsuario, r.nombreRol
            FROM usuarios u
            JOIN roles r ON r.ID_rol = u.ID_rol
            """;

    public Optional<Cuenta> buscarPorId(int id) {
        return jdbc.query(SELECT + " WHERE u.ID_usuario = ?", MAPPER, id).stream().findFirst();
    }

    public Optional<Cuenta> buscarPorCorreo(String correo) {
        return jdbc.query(SELECT + " WHERE LOWER(u.correoUsuario) = LOWER(?)", MAPPER, correo).stream().findFirst();
    }

    public boolean existeCorreo(String correo) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE LOWER(correoUsuario) = LOWER(?)";
        return jdbc.queryForObject(sql, Integer.class, correo) > 0;
    }

    public boolean existeRol(String rol) {
        String sql = "SELECT COUNT(*) FROM roles WHERE nombreRol = ? AND estadoRol = 'activo'";
        return jdbc.queryForObject(sql, Integer.class, rol) > 0;
    }

    public Cuenta crear(String nombre, String correo, String contrasenaHash, String rol) {
        String sql = """
                INSERT INTO usuarios (nombreUsuario, correoUsuario, contrasenaUsuario, ID_rol)
                VALUES (?, ?, ?, (SELECT ID_rol FROM roles WHERE nombreRol = ?))
                RETURNING ID_usuario
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class, nombre, correo, contrasenaHash, rol);
        return buscarPorId(id).orElseThrow();
    }

    public static final RowMapper<Usuario> MAPPER_USUARIO = (rs, fila) -> new Usuario(
            rs.getInt("ID_usuario"),
            rs.getInt("ID_rol"),
            rs.getString("nombreUsuario"),
            rs.getString("apUsuario"),
            rs.getString("amUsuario"),
            rs.getString("correoUsuario"),
            rs.getString("contrasenaUsuario"),
            rs.getString("telefonoUsuario"),
            rs.getObject("fechaRegistroUsuario", LocalDate.class),
            rs.getString("estadoUsuario"));

    public List<Usuario> listarUsuarios() {
        return jdbc.query("SELECT * FROM Usuarios ORDER BY ID_usuario", MAPPER_USUARIO);
    }

    public Usuario buscarUsuario(int id) {
        List<Usuario> resultado = jdbc.query("SELECT * FROM Usuarios WHERE ID_usuario = ?", MAPPER_USUARIO, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public boolean existeCorreoEnOtro(String correo, int id) {
        String sql = "SELECT COUNT(*) FROM Usuarios WHERE LOWER(correoUsuario) = LOWER(?) AND ID_usuario <> ?";
        return jdbc.queryForObject(sql, Integer.class, correo, id) > 0;
    }

    public Usuario crearUsuario(Usuario usuario) {
        String sql = """
                INSERT INTO Usuarios (ID_rol, nombreUsuario, apUsuario, amUsuario, correoUsuario,
                                      contrasenaUsuario, telefonoUsuario, fechaRegistroUsuario, estadoUsuario)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                RETURNING ID_usuario
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                usuario.idRol(), usuario.nombreUsuario(), usuario.apUsuario(), usuario.amUsuario(),
                usuario.correoUsuario(), usuario.contrasenaUsuario(), usuario.telefonoUsuario(),
                usuario.fechaRegistroUsuario(), usuario.estadoUsuario());
        return buscarUsuario(id);
    }

    public Usuario actualizarUsuario(Usuario usuario) {
        String sql = """
                UPDATE Usuarios
                SET ID_rol = ?, nombreUsuario = ?, apUsuario = ?, amUsuario = ?, correoUsuario = ?,
                    contrasenaUsuario = ?, telefonoUsuario = ?, fechaRegistroUsuario = ?, estadoUsuario = ?
                WHERE ID_usuario = ?
                """;
        jdbc.update(sql,
                usuario.idRol(), usuario.nombreUsuario(), usuario.apUsuario(), usuario.amUsuario(),
                usuario.correoUsuario(), usuario.contrasenaUsuario(), usuario.telefonoUsuario(),
                usuario.fechaRegistroUsuario(), usuario.estadoUsuario(), usuario.id());
        return buscarUsuario(usuario.id());
    }
}