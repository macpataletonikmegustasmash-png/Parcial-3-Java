package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateBeneficiarioRequest;
import com.example.parcial3.models.Beneficiario;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

// Todo el SQL de la tabla Beneficiarios. El service no sabe de SQL: solo llama a estos métodos.
@Repository
public class BeneficiarioRepository {

    // Convierte una fila de la tabla en un objeto Beneficiario (mismo orden que el record)
    public static final RowMapper<Beneficiario> MAPPER = (rs, fila) -> new Beneficiario(
            rs.getInt("ID_beneficiario"),
            rs.getString("tipoBeneficiario"),
            rs.getString("institucionBeneficiario"),
            rs.getString("necesidadBeneficiario"));

    private final JdbcTemplate jdbc;

    // Spring crea el JdbcTemplate con los datos de conexión del .env y nos lo inyecta
    public BeneficiarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Beneficiario> listar() {
        return jdbc.query("SELECT * FROM Beneficiarios ORDER BY ID_beneficiario", MAPPER);
    }

    // Regresa null si no existe
    public Beneficiario buscarPorId(int id) {
        List<Beneficiario> resultado = jdbc.query("SELECT * FROM Beneficiarios WHERE ID_beneficiario = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // El id no se manda: lo genera la base de datos (IDENTITY) y RETURNING nos lo regresa
    public Beneficiario crear(CreateBeneficiarioRequest datos) {
        String sql = """
                INSERT INTO Beneficiarios (tipoBeneficiario, institucionBeneficiario, necesidadBeneficiario)
                VALUES (?, ?, ?)
                RETURNING ID_beneficiario
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.tipoBeneficiario(), datos.institucionBeneficiario(), datos.necesidadBeneficiario());
        return buscarPorId(id);
    }

    // update() regresa cuántas filas cambió: 0 significa que el id no existe
    public Beneficiario actualizar(int id, CreateBeneficiarioRequest datos) {
        String sql = """
                UPDATE Beneficiarios
                SET tipoBeneficiario = ?,
                    institucionBeneficiario = ?,
                    necesidadBeneficiario = ?
                WHERE ID_beneficiario = ?
                """;
        int filas = jdbc.update(sql,
                datos.tipoBeneficiario(), datos.institucionBeneficiario(), datos.necesidadBeneficiario(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
