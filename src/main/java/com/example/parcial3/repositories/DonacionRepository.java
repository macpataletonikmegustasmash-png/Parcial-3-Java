package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateDonacionRequest;
import com.example.parcial3.models.Donacion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class DonacionRepository {

    public static final RowMapper<Donacion> MAPPER = (rs, fila) -> new Donacion(
            rs.getInt("ID_donacion"),
            rs.getInt("ID_donador"),
            rs.getObject("fechaDonacion", LocalDate.class),
            rs.getString("tipoEntregaDonacion"),
            rs.getString("observacionesDonacion"),
            rs.getString("estadoDonacion"));

    private final JdbcTemplate jdbc;

    public DonacionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Donacion> listar() {
        return jdbc.query("SELECT * FROM Donaciones ORDER BY ID_donacion", MAPPER);
    }

    public Donacion buscarPorId(int id) {
        List<Donacion> resultado = jdbc.query("SELECT * FROM Donaciones WHERE ID_donacion = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public Donacion crear(CreateDonacionRequest datos) {
        String sql = """
                INSERT INTO Donaciones (ID_donador, fechaDonacion, tipoEntregaDonacion, observacionesDonacion, estadoDonacion)
                VALUES (?, ?, ?, ?, ?)
                RETURNING ID_donacion
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.idDonador(), datos.fechaDonacion(), datos.tipoEntregaDonacion(), datos.observacionesDonacion(), datos.estadoDonacion());
        return buscarPorId(id);
    }

    public Donacion actualizar(int id, CreateDonacionRequest datos) {
        String sql = """
                UPDATE Donaciones
                SET ID_donador = ?,
                    fechaDonacion = ?,
                    tipoEntregaDonacion = ?,
                    observacionesDonacion = ?,
                    estadoDonacion = ?
                WHERE ID_donacion = ?
                """;
        int filas = jdbc.update(sql,
                datos.idDonador(), datos.fechaDonacion(), datos.tipoEntregaDonacion(), datos.observacionesDonacion(), datos.estadoDonacion(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
