package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateDonadorRequest;
import com.example.parcial3.models.Donador;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DonadorRepository {

    public static final RowMapper<Donador> MAPPER = (rs, fila) -> new Donador(
            rs.getInt("ID_donador"),
            rs.getString("tipoDonador"),
            rs.getString("calleDonador"),
            rs.getInt("numeroDonador"),
            rs.getInt("cpDonador"));

    private final JdbcTemplate jdbc;

    public DonadorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Donador> listar() {
        return jdbc.query("SELECT * FROM Donadores ORDER BY ID_donador", MAPPER);
    }

    public Donador buscarPorId(int id) {
        List<Donador> resultado = jdbc.query("SELECT * FROM Donadores WHERE ID_donador = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public Donador crear(CreateDonadorRequest datos) {
        String sql = """
                INSERT INTO Donadores (tipoDonador, calleDonador, numeroDonador, cpDonador)
                VALUES (?, ?, ?, ?)
                RETURNING ID_donador
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.tipoDonador(), datos.calleDonador(), datos.numeroDonador(), datos.cpDonador());
        return buscarPorId(id);
    }

    public Donador actualizar(int id, CreateDonadorRequest datos) {
        String sql = """
                UPDATE Donadores
                SET tipoDonador = ?,
                    calleDonador = ?,
                    numeroDonador = ?,
                    cpDonador = ?
                WHERE ID_donador = ?
                """;
        int filas = jdbc.update(sql,
                datos.tipoDonador(), datos.calleDonador(), datos.numeroDonador(), datos.cpDonador(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
