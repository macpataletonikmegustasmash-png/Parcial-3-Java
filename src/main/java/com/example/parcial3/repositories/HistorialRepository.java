package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateHistorialRequest;
import com.example.parcial3.models.Historial;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class HistorialRepository {

    public static final RowMapper<Historial> MAPPER = (rs, fila) -> new Historial(
            rs.getInt("ID_historial"),
            rs.getInt("ID_equipo"),
            rs.getObject("fechaMovimiento", LocalDate.class),
            rs.getString("tipoMovimiento"),
            rs.getString("descripcionMovimiento"),
            rs.getString("ubicacionAnterior"),
            rs.getString("ubicacionNueva"));

    private final JdbcTemplate jdbc;

    public HistorialRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Historial> listar() {
        return jdbc.query("SELECT * FROM Historiales ORDER BY ID_historial", MAPPER);
    }

    public Historial buscarPorId(int id) {
        List<Historial> resultado = jdbc.query("SELECT * FROM Historiales WHERE ID_historial = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public List<Historial> listarPorEquipo(int idEquipo) {
        return jdbc.query("SELECT * FROM Historiales WHERE ID_equipo = ? ORDER BY fechaMovimiento, ID_historial", MAPPER, idEquipo);
    }

    public Historial crear(CreateHistorialRequest datos) {
        String sql = """
                INSERT INTO Historiales (ID_equipo, fechaMovimiento, tipoMovimiento, descripcionMovimiento, ubicacionAnterior, ubicacionNueva)
                VALUES (?, ?, ?, ?, ?, ?)
                RETURNING ID_historial
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.idEquipo(), datos.fechaMovimiento(), datos.tipoMovimiento(), datos.descripcionMovimiento(), datos.ubicacionAnterior(), datos.ubicacionNueva());
        return buscarPorId(id);
    }

    public Historial actualizar(int id, CreateHistorialRequest datos) {
        String sql = """
                UPDATE Historiales
                SET ID_equipo = ?,
                    fechaMovimiento = ?,
                    tipoMovimiento = ?,
                    descripcionMovimiento = ?,
                    ubicacionAnterior = ?,
                    ubicacionNueva = ?
                WHERE ID_historial = ?
                """;
        int filas = jdbc.update(sql,
                datos.idEquipo(), datos.fechaMovimiento(), datos.tipoMovimiento(), datos.descripcionMovimiento(), datos.ubicacionAnterior(), datos.ubicacionNueva(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
