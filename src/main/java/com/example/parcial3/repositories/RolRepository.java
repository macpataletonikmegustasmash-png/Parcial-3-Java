package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateRolRequest;
import com.example.parcial3.models.Rol;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RolRepository {

    public static final RowMapper<Rol> MAPPER = (rs, fila) -> new Rol(
            rs.getInt("ID_rol"),
            rs.getString("nombreRol"),
            rs.getString("descripcionRol"),
            rs.getString("estadoRol"));

    private final JdbcTemplate jdbc;

    public RolRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Rol> listar() {
        return jdbc.query("SELECT * FROM Roles ORDER BY ID_rol", MAPPER);
    }

    public Rol buscarPorId(int id) {
        List<Rol> resultado = jdbc.query("SELECT * FROM Roles WHERE ID_rol = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public Rol crear(CreateRolRequest datos) {
        String sql = """
                INSERT INTO Roles (nombreRol, descripcionRol, estadoRol)
                VALUES (?, ?, ?)
                RETURNING ID_rol
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.nombreRol(), datos.descripcionRol(), datos.estadoRol());
        return buscarPorId(id);
    }

    public Rol actualizar(int id, CreateRolRequest datos) {
        String sql = """
                UPDATE Roles
                SET nombreRol = ?,
                    descripcionRol = ?,
                    estadoRol = ?
                WHERE ID_rol = ?
                """;
        int filas = jdbc.update(sql,
                datos.nombreRol(), datos.descripcionRol(), datos.estadoRol(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}