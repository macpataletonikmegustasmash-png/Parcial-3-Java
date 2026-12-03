package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateTecnicoRequest;
import com.example.parcial3.models.Tecnico;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

// Todo el SQL de la tabla Tecnicos. El service no sabe de SQL: solo llama a estos métodos.
@Repository
public class TecnicoRepository {

    // Convierte una fila de la tabla en un objeto Tecnico (mismo orden que el record)
    public static final RowMapper<Tecnico> MAPPER = (rs, fila) -> new Tecnico(
            rs.getInt("ID_tecnico"),
            rs.getString("especialidadTecnico"),
            rs.getString("disponibilidadTecnico"));

    private final JdbcTemplate jdbc;

    // Spring crea el JdbcTemplate con los datos de conexión del .env y nos lo inyecta
    public TecnicoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Tecnico> listar() {
        return jdbc.query("SELECT * FROM Tecnicos ORDER BY ID_tecnico", MAPPER);
    }

    // Regresa null si no existe
    public Tecnico buscarPorId(int id) {
        List<Tecnico> resultado = jdbc.query("SELECT * FROM Tecnicos WHERE ID_tecnico = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // El id no se manda: lo genera la base de datos (IDENTITY) y RETURNING nos lo regresa
    public Tecnico crear(CreateTecnicoRequest datos) {
        String sql = """
                INSERT INTO Tecnicos (especialidadTecnico, disponibilidadTecnico)
                VALUES (?, ?)
                RETURNING ID_tecnico
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.especialidadTecnico(), datos.disponibilidadTecnico());
        return buscarPorId(id);
    }

    // update() regresa cuántas filas cambió: 0 significa que el id no existe
    public Tecnico actualizar(int id, CreateTecnicoRequest datos) {
        String sql = """
                UPDATE Tecnicos
                SET especialidadTecnico = ?,
                    disponibilidadTecnico = ?
                WHERE ID_tecnico = ?
                """;
        int filas = jdbc.update(sql,
                datos.especialidadTecnico(), datos.disponibilidadTecnico(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
