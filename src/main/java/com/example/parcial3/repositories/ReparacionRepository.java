package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateReparacionRequest;
import com.example.parcial3.models.Reparacion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

// Todo el SQL de la tabla Reparaciones. El service no sabe de SQL: solo llama a estos métodos.
@Repository
public class ReparacionRepository {

    // Convierte una fila de la tabla en un objeto Reparacion (mismo orden que el record)
    public static final RowMapper<Reparacion> MAPPER = (rs, fila) -> new Reparacion(
            rs.getInt("ID_reparacion"),
            rs.getInt("ID_diagnostico"),
            rs.getObject("fechaInicioReparacion", LocalDate.class),
            rs.getObject("fechaTerminoReparacion", LocalDate.class),
            rs.getString("descripcionReparacion"),
            rs.getInt("costoEstimadoReparacion"),
            rs.getObject("costoFinalReparacion", Integer.class),
            rs.getString("estadoReparacion"));

    private final JdbcTemplate jdbc;

    // Spring crea el JdbcTemplate con los datos de conexión del .env y nos lo inyecta
    public ReparacionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Reparacion> listar() {
        return jdbc.query("SELECT * FROM Reparaciones ORDER BY ID_reparacion", MAPPER);
    }

    // Regresa null si no existe
    public Reparacion buscarPorId(int id) {
        List<Reparacion> resultado = jdbc.query("SELECT * FROM Reparaciones WHERE ID_reparacion = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // Los registros que pertenecen a un registro de Diagnosticos (WHERE con la llave foránea)
    public List<Reparacion> listarPorDiagnostico(int idDiagnostico) {
        return jdbc.query("SELECT * FROM Reparaciones WHERE ID_diagnostico = ? ORDER BY ID_reparacion", MAPPER, idDiagnostico);
    }

    // El id no se manda: lo genera la base de datos (IDENTITY) y RETURNING nos lo regresa
    public Reparacion crear(CreateReparacionRequest datos) {
        String sql = """
                INSERT INTO Reparaciones (ID_diagnostico, fechaInicioReparacion, fechaTerminoReparacion, descripcionReparacion, costoEstimadoReparacion, costoFinalReparacion, estadoReparacion)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                RETURNING ID_reparacion
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.idDiagnostico(), datos.fechaInicioReparacion(), datos.fechaTerminoReparacion(), datos.descripcionReparacion(), datos.costoEstimadoReparacion(), datos.costoFinalReparacion(), datos.estadoReparacion());
        return buscarPorId(id);
    }

    // update() regresa cuántas filas cambió: 0 significa que el id no existe
    public Reparacion actualizar(int id, CreateReparacionRequest datos) {
        String sql = """
                UPDATE Reparaciones
                SET ID_diagnostico = ?,
                    fechaInicioReparacion = ?,
                    fechaTerminoReparacion = ?,
                    descripcionReparacion = ?,
                    costoEstimadoReparacion = ?,
                    costoFinalReparacion = ?,
                    estadoReparacion = ?
                WHERE ID_reparacion = ?
                """;
        int filas = jdbc.update(sql,
                datos.idDiagnostico(), datos.fechaInicioReparacion(), datos.fechaTerminoReparacion(), datos.descripcionReparacion(), datos.costoEstimadoReparacion(), datos.costoFinalReparacion(), datos.estadoReparacion(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
