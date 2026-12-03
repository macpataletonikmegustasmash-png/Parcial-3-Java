package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateEvaluacionRequest;
import com.example.parcial3.models.Evaluacion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

// Todo el SQL de la tabla Evaluaciones. El service no sabe de SQL: solo llama a estos métodos.
@Repository
public class EvaluacionRepository {

    // Convierte una fila de la tabla en un objeto Evaluacion (mismo orden que el record)
    public static final RowMapper<Evaluacion> MAPPER = (rs, fila) -> new Evaluacion(
            rs.getInt("ID_evaluacion"),
            rs.getInt("ID_donacion"),
            rs.getInt("ID_beneficiario"),
            rs.getObject("fechaEvaluacion", LocalDate.class),
            rs.getString("estadoFuncionamientoEvaluacion"),
            rs.getString("observacionesEvaluacion"),
            rs.getInt("calificacionEvaluacion"));

    private final JdbcTemplate jdbc;

    // Spring crea el JdbcTemplate con los datos de conexión del .env y nos lo inyecta
    public EvaluacionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Evaluacion> listar() {
        return jdbc.query("SELECT * FROM Evaluaciones ORDER BY ID_evaluacion", MAPPER);
    }

    // Regresa null si no existe
    public Evaluacion buscarPorId(int id) {
        List<Evaluacion> resultado = jdbc.query("SELECT * FROM Evaluaciones WHERE ID_evaluacion = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // El id no se manda: lo genera la base de datos (IDENTITY) y RETURNING nos lo regresa
    public Evaluacion crear(CreateEvaluacionRequest datos) {
        String sql = """
                INSERT INTO Evaluaciones (ID_donacion, ID_beneficiario, fechaEvaluacion, estadoFuncionamientoEvaluacion, observacionesEvaluacion, calificacionEvaluacion)
                VALUES (?, ?, ?, ?, ?, ?)
                RETURNING ID_evaluacion
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.idDonacion(), datos.idBeneficiario(), datos.fechaEvaluacion(), datos.estadoFuncionamientoEvaluacion(), datos.observacionesEvaluacion(), datos.calificacionEvaluacion());
        return buscarPorId(id);
    }

    // update() regresa cuántas filas cambió: 0 significa que el id no existe
    public Evaluacion actualizar(int id, CreateEvaluacionRequest datos) {
        String sql = """
                UPDATE Evaluaciones
                SET ID_donacion = ?,
                    ID_beneficiario = ?,
                    fechaEvaluacion = ?,
                    estadoFuncionamientoEvaluacion = ?,
                    observacionesEvaluacion = ?,
                    calificacionEvaluacion = ?
                WHERE ID_evaluacion = ?
                """;
        int filas = jdbc.update(sql,
                datos.idDonacion(), datos.idBeneficiario(), datos.fechaEvaluacion(), datos.estadoFuncionamientoEvaluacion(), datos.observacionesEvaluacion(), datos.calificacionEvaluacion(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
