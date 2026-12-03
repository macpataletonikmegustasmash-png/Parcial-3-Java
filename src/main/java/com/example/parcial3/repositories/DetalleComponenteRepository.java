package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateDetalleComponenteRequest;
import com.example.parcial3.models.DetalleComponente;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

// Todo el SQL de la tabla DetalleComponentes. El service no sabe de SQL: solo llama a estos métodos.
@Repository
public class DetalleComponenteRepository {

    // Convierte una fila de la tabla en un objeto DetalleComponente (mismo orden que el record)
    public static final RowMapper<DetalleComponente> MAPPER = (rs, fila) -> new DetalleComponente(
            rs.getInt("ID_detalleComponente"),
            rs.getInt("ID_componente"),
            rs.getInt("ID_reparacion"),
            rs.getInt("cantidadUtilizadaDetalle"),
            rs.getInt("costoUnitarioDetalle"));

    private final JdbcTemplate jdbc;

    // Spring crea el JdbcTemplate con los datos de conexión del .env y nos lo inyecta
    public DetalleComponenteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<DetalleComponente> listar() {
        return jdbc.query("SELECT * FROM DetalleComponentes ORDER BY ID_detalleComponente", MAPPER);
    }

    // Regresa null si no existe
    public DetalleComponente buscarPorId(int id) {
        List<DetalleComponente> resultado = jdbc.query("SELECT * FROM DetalleComponentes WHERE ID_detalleComponente = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // Los registros que pertenecen a un registro de Reparaciones (WHERE con la llave foránea)
    public List<DetalleComponente> listarPorReparacion(int idReparacion) {
        return jdbc.query("SELECT * FROM DetalleComponentes WHERE ID_reparacion = ? ORDER BY ID_detalleComponente", MAPPER, idReparacion);
    }

    // El id no se manda: lo genera la base de datos (IDENTITY) y RETURNING nos lo regresa
    public DetalleComponente crear(CreateDetalleComponenteRequest datos) {
        String sql = """
                INSERT INTO DetalleComponentes (ID_componente, ID_reparacion, cantidadUtilizadaDetalle, costoUnitarioDetalle)
                VALUES (?, ?, ?, ?)
                RETURNING ID_detalleComponente
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.idComponente(), datos.idReparacion(), datos.cantidadUtilizadaDetalle(), datos.costoUnitarioDetalle());
        return buscarPorId(id);
    }

    // update() regresa cuántas filas cambió: 0 significa que el id no existe
    public DetalleComponente actualizar(int id, CreateDetalleComponenteRequest datos) {
        String sql = """
                UPDATE DetalleComponentes
                SET ID_componente = ?,
                    ID_reparacion = ?,
                    cantidadUtilizadaDetalle = ?,
                    costoUnitarioDetalle = ?
                WHERE ID_detalleComponente = ?
                """;
        int filas = jdbc.update(sql,
                datos.idComponente(), datos.idReparacion(), datos.cantidadUtilizadaDetalle(), datos.costoUnitarioDetalle(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
