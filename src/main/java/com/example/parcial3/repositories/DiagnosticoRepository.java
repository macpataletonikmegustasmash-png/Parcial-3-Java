package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateDiagnosticoRequest;
import com.example.parcial3.models.Diagnostico;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

// Todo el SQL de la tabla Diagnosticos. El service no sabe de SQL: solo llama a estos métodos.
@Repository
public class DiagnosticoRepository {

    // Convierte una fila de la tabla en un objeto Diagnostico (mismo orden que el record)
    public static final RowMapper<Diagnostico> MAPPER = (rs, fila) -> new Diagnostico(
            rs.getInt("ID_diagnostico"),
            rs.getInt("ID_tecnico"),
            rs.getInt("ID_equipo"),
            rs.getObject("fechaDiagnostico", LocalDate.class),
            rs.getString("problemaDiagnostico"),
            rs.getString("estadoDiagnostico"),
            rs.getString("reparacionDiagnostico"),
            rs.getString("observacionesDiagnostico"));

    private final JdbcTemplate jdbc;

    // Spring crea el JdbcTemplate con los datos de conexión del .env y nos lo inyecta
    public DiagnosticoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Diagnostico> listar() {
        return jdbc.query("SELECT * FROM Diagnosticos ORDER BY ID_diagnostico", MAPPER);
    }

    // Regresa null si no existe
    public Diagnostico buscarPorId(int id) {
        List<Diagnostico> resultado = jdbc.query("SELECT * FROM Diagnosticos WHERE ID_diagnostico = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // El id no se manda: lo genera la base de datos (IDENTITY) y RETURNING nos lo regresa
    public Diagnostico crear(CreateDiagnosticoRequest datos) {
        String sql = """
                INSERT INTO Diagnosticos (ID_tecnico, ID_equipo, fechaDiagnostico, problemaDiagnostico, estadoDiagnostico, reparacionDiagnostico, observacionesDiagnostico)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                RETURNING ID_diagnostico
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.idTecnico(), datos.idEquipo(), datos.fechaDiagnostico(), datos.problemaDiagnostico(), datos.estadoDiagnostico(), datos.reparacionDiagnostico(), datos.observacionesDiagnostico());
        return buscarPorId(id);
    }

    // update() regresa cuántas filas cambió: 0 significa que el id no existe
    public Diagnostico actualizar(int id, CreateDiagnosticoRequest datos) {
        String sql = """
                UPDATE Diagnosticos
                SET ID_tecnico = ?,
                    ID_equipo = ?,
                    fechaDiagnostico = ?,
                    problemaDiagnostico = ?,
                    estadoDiagnostico = ?,
                    reparacionDiagnostico = ?,
                    observacionesDiagnostico = ?
                WHERE ID_diagnostico = ?
                """;
        int filas = jdbc.update(sql,
                datos.idTecnico(), datos.idEquipo(), datos.fechaDiagnostico(), datos.problemaDiagnostico(), datos.estadoDiagnostico(), datos.reparacionDiagnostico(), datos.observacionesDiagnostico(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
