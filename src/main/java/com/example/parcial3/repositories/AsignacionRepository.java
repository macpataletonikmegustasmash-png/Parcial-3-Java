package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateAsignacionRequest;
import com.example.parcial3.models.Asignacion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

// Todo el SQL de la tabla Asignaciones. El service no sabe de SQL: solo llama a estos métodos.
@Repository
public class AsignacionRepository {

    // Convierte una fila de la tabla en un objeto Asignacion (mismo orden que el record)
    public static final RowMapper<Asignacion> MAPPER = (rs, fila) -> new Asignacion(
            rs.getInt("ID_asignacion"),
            rs.getInt("ID_solicitud"),
            rs.getObject("fechaAsignacion", LocalDate.class),
            rs.getObject("fechaEntregaAsignacion", LocalDate.class),
            rs.getString("condicionesEntregaAsignacion"),
            rs.getString("estadoAsignacion"));

    private final JdbcTemplate jdbc;

    // Spring crea el JdbcTemplate con los datos de conexión del .env y nos lo inyecta
    public AsignacionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Asignacion> listar() {
        return jdbc.query("SELECT * FROM Asignaciones ORDER BY ID_asignacion", MAPPER);
    }

    // Regresa null si no existe
    public Asignacion buscarPorId(int id) {
        List<Asignacion> resultado = jdbc.query("SELECT * FROM Asignaciones WHERE ID_asignacion = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // El id no se manda: lo genera la base de datos (IDENTITY) y RETURNING nos lo regresa
    public Asignacion crear(CreateAsignacionRequest datos) {
        String sql = """
                INSERT INTO Asignaciones (ID_solicitud, fechaAsignacion, fechaEntregaAsignacion, condicionesEntregaAsignacion, estadoAsignacion)
                VALUES (?, ?, ?, ?, ?)
                RETURNING ID_asignacion
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.idSolicitud(), datos.fechaAsignacion(), datos.fechaEntregaAsignacion(), datos.condicionesEntregaAsignacion(), datos.estadoAsignacion());
        return buscarPorId(id);
    }

    // update() regresa cuántas filas cambió: 0 significa que el id no existe
    public Asignacion actualizar(int id, CreateAsignacionRequest datos) {
        String sql = """
                UPDATE Asignaciones
                SET ID_solicitud = ?,
                    fechaAsignacion = ?,
                    fechaEntregaAsignacion = ?,
                    condicionesEntregaAsignacion = ?,
                    estadoAsignacion = ?
                WHERE ID_asignacion = ?
                """;
        int filas = jdbc.update(sql,
                datos.idSolicitud(), datos.fechaAsignacion(), datos.fechaEntregaAsignacion(), datos.condicionesEntregaAsignacion(), datos.estadoAsignacion(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
