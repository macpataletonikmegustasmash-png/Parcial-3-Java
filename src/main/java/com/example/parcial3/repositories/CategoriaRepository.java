package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateCategoriaRequest;
import com.example.parcial3.models.Categoria;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoriaRepository {

    public static final RowMapper<Categoria> MAPPER = (rs, fila) -> new Categoria(
            rs.getInt("ID_categoria"),
            rs.getString("nombreCategoria"),
            rs.getString("descripcionCategoria"),
            rs.getString("estadoCategoria"));

    private final JdbcTemplate jdbc;

    public CategoriaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Categoria> listar() {
        return jdbc.query("SELECT * FROM Categorias ORDER BY ID_categoria", MAPPER);
    }

    public Categoria buscarPorId(int id) {
        List<Categoria> resultado = jdbc.query("SELECT * FROM Categorias WHERE ID_categoria = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public Categoria crear(CreateCategoriaRequest datos) {
        String sql = """
                INSERT INTO Categorias (nombreCategoria, descripcionCategoria, estadoCategoria)
                VALUES (?, ?, ?)
                RETURNING ID_categoria
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.nombreCategoria(), datos.descripcionCategoria(), datos.estadoCategoria());
        return buscarPorId(id);
    }

    public Categoria actualizar(int id, CreateCategoriaRequest datos) {
        String sql = """
                UPDATE Categorias
                SET nombreCategoria = ?,
                    descripcionCategoria = ?,
                    estadoCategoria = ?
                WHERE ID_categoria = ?
                """;
        int filas = jdbc.update(sql,
                datos.nombreCategoria(), datos.descripcionCategoria(), datos.estadoCategoria(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
