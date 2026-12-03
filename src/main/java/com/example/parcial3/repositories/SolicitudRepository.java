package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateSolicitudRequest;
import com.example.parcial3.models.Solicitud;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

// Todo el SQL de la tabla Solicitudes. El service no sabe de SQL: solo llama a estos métodos.
@Repository
public class SolicitudRepository {

    // Convierte una fila de la tabla en un objeto Solicitud (mismo orden que el record)
    public static final RowMapper<Solicitud> MAPPER = (rs, fila) -> new Solicitud(
            rs.getInt("ID_solicitud"),
            rs.getInt("ID_beneficiario"),
            rs.getObject("fechaSolicitud", LocalDate.class),
            rs.getString("motivoSolicitud"),
            rs.getString("usoDestinadoSolicitud"),
            rs.getString("prioridadSolicitud"),
            rs.getString("estadoSolicitud"),
            rs.getString("observacionesSolicitud"));

    private final JdbcTemplate jdbc;

    // Spring crea el JdbcTemplate con los datos de conexión del .env y nos lo inyecta
    public SolicitudRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Solicitud> listar() {
        return jdbc.query("SELECT * FROM Solicitudes ORDER BY ID_solicitud", MAPPER);
    }

    // Regresa null si no existe
    public Solicitud buscarPorId(int id) {
        List<Solicitud> resultado = jdbc.query("SELECT * FROM Solicitudes WHERE ID_solicitud = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // El id no se manda: lo genera la base de datos (IDENTITY) y RETURNING nos lo regresa
    public Solicitud crear(CreateSolicitudRequest datos) {
        String sql = """
                INSERT INTO Solicitudes (ID_beneficiario, fechaSolicitud, motivoSolicitud, usoDestinadoSolicitud, prioridadSolicitud, estadoSolicitud, observacionesSolicitud)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                RETURNING ID_solicitud
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.idBeneficiario(), datos.fechaSolicitud(), datos.motivoSolicitud(), datos.usoDestinadoSolicitud(), datos.prioridadSolicitud(), datos.estadoSolicitud(), datos.observacionesSolicitud());
        return buscarPorId(id);
    }

    // update() regresa cuántas filas cambió: 0 significa que el id no existe
    public Solicitud actualizar(int id, CreateSolicitudRequest datos) {
        String sql = """
                UPDATE Solicitudes
                SET ID_beneficiario = ?,
                    fechaSolicitud = ?,
                    motivoSolicitud = ?,
                    usoDestinadoSolicitud = ?,
                    prioridadSolicitud = ?,
                    estadoSolicitud = ?,
                    observacionesSolicitud = ?
                WHERE ID_solicitud = ?
                """;
        int filas = jdbc.update(sql,
                datos.idBeneficiario(), datos.fechaSolicitud(), datos.motivoSolicitud(), datos.usoDestinadoSolicitud(), datos.prioridadSolicitud(), datos.estadoSolicitud(), datos.observacionesSolicitud(), id);
        return filas == 0 ? null : buscarPorId(id);
    }

    // Las pendientes de la más antigua a la más nueva: en ese orden se forman en la cola
    public List<Solicitud> listarPendientes() {
        String sql = "SELECT * FROM Solicitudes WHERE estadoSolicitud = 'Pendiente' ORDER BY fechaSolicitud, ID_solicitud";
        return jdbc.query(sql, MAPPER);
    }

    public Solicitud cambiarEstado(int id, String estado) {
        jdbc.update("UPDATE Solicitudes SET estadoSolicitud = ? WHERE ID_solicitud = ?", estado, id);
        return buscarPorId(id);
    }
}
