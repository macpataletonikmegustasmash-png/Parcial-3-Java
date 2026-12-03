package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateComponenteRequest;
import com.example.parcial3.models.Componente;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

// Todo el SQL de la tabla Componentes. El service no sabe de SQL: solo llama a estos métodos.
@Repository
public class ComponenteRepository {

    // Convierte una fila de la tabla en un objeto Componente (mismo orden que el record)
    public static final RowMapper<Componente> MAPPER = (rs, fila) -> new Componente(
            rs.getInt("ID_componente"),
            rs.getString("nombreComponente"),
            rs.getString("marcaComponente"),
            rs.getString("modeloComponente"),
            rs.getString("descripcionComponente"),
            rs.getInt("precioComponente"),
            rs.getString("existenciaComponente"));

    private final JdbcTemplate jdbc;

    // Spring crea el JdbcTemplate con los datos de conexión del .env y nos lo inyecta
    public ComponenteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Componente> listar() {
        return jdbc.query("SELECT * FROM Componentes ORDER BY ID_componente", MAPPER);
    }

    // Regresa null si no existe
    public Componente buscarPorId(int id) {
        List<Componente> resultado = jdbc.query("SELECT * FROM Componentes WHERE ID_componente = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // El id no se manda: lo genera la base de datos (IDENTITY) y RETURNING nos lo regresa
    public Componente crear(CreateComponenteRequest datos) {
        String sql = """
                INSERT INTO Componentes (nombreComponente, marcaComponente, modeloComponente, descripcionComponente, precioComponente, existenciaComponente)
                VALUES (?, ?, ?, ?, ?, ?)
                RETURNING ID_componente
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.nombreComponente(), datos.marcaComponente(), datos.modeloComponente(), datos.descripcionComponente(), datos.precioComponente(), datos.existenciaComponente());
        return buscarPorId(id);
    }

    // update() regresa cuántas filas cambió: 0 significa que el id no existe
    public Componente actualizar(int id, CreateComponenteRequest datos) {
        String sql = """
                UPDATE Componentes
                SET nombreComponente = ?,
                    marcaComponente = ?,
                    modeloComponente = ?,
                    descripcionComponente = ?,
                    precioComponente = ?,
                    existenciaComponente = ?
                WHERE ID_componente = ?
                """;
        int filas = jdbc.update(sql,
                datos.nombreComponente(), datos.marcaComponente(), datos.modeloComponente(), datos.descripcionComponente(), datos.precioComponente(), datos.existenciaComponente(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
