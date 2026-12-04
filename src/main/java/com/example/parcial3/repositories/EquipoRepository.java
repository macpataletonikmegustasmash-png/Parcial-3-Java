package com.example.parcial3.repositories;

import com.example.parcial3.dto.CreateEquipoRequest;
import com.example.parcial3.models.Equipo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class EquipoRepository {

    public static final RowMapper<Equipo> MAPPER = (rs, fila) -> new Equipo(
            rs.getInt("ID_equipo"),
            rs.getInt("ID_donacion"),
            rs.getInt("ID_categoria"),
            rs.getInt("codigoInventarioEquipo"),
            rs.getString("marcaEquipo"),
            rs.getString("modeloEquipo"),
            rs.getString("numeroSerieEquipo"),
            rs.getString("procesadorEquipo"),
            rs.getString("memoriaRamEquipo"),
            rs.getString("almacenamientoEquipo"),
            rs.getString("osEquipo"),
            rs.getObject("fechaRegistroEquipo", LocalDate.class),
            rs.getString("estadoEquipo"));

    private final JdbcTemplate jdbc;

    public EquipoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Equipo> listar() {
        return jdbc.query("SELECT * FROM Equipos ORDER BY ID_equipo", MAPPER);
    }

    public Equipo buscarPorId(int id) {
        List<Equipo> resultado = jdbc.query("SELECT * FROM Equipos WHERE ID_equipo = ?", MAPPER, id);
        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public List<Equipo> listarPorDonacion(int idDonacion) {
        return jdbc.query("SELECT * FROM Equipos WHERE ID_donacion = ? ORDER BY ID_equipo", MAPPER, idDonacion);
    }

    public Equipo crear(CreateEquipoRequest datos) {
        String sql = """
                INSERT INTO Equipos (ID_donacion, ID_categoria, codigoInventarioEquipo, marcaEquipo, modeloEquipo, numeroSerieEquipo, procesadorEquipo, memoriaRamEquipo, almacenamientoEquipo, osEquipo, fechaRegistroEquipo, estadoEquipo)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                RETURNING ID_equipo
                """;
        Integer id = jdbc.queryForObject(sql, Integer.class,
                datos.idDonacion(), datos.idCategoria(), datos.codigoInventarioEquipo(), datos.marcaEquipo(), datos.modeloEquipo(), datos.numeroSerieEquipo(), datos.procesadorEquipo(), datos.memoriaRamEquipo(), datos.almacenamientoEquipo(), datos.osEquipo(), datos.fechaRegistroEquipo(), datos.estadoEquipo());
        return buscarPorId(id);
    }

    public Equipo actualizar(int id, CreateEquipoRequest datos) {
        String sql = """
                UPDATE Equipos
                SET ID_donacion = ?,
                    ID_categoria = ?,
                    codigoInventarioEquipo = ?,
                    marcaEquipo = ?,
                    modeloEquipo = ?,
                    numeroSerieEquipo = ?,
                    procesadorEquipo = ?,
                    memoriaRamEquipo = ?,
                    almacenamientoEquipo = ?,
                    osEquipo = ?,
                    fechaRegistroEquipo = ?,
                    estadoEquipo = ?
                WHERE ID_equipo = ?
                """;
        int filas = jdbc.update(sql,
                datos.idDonacion(), datos.idCategoria(), datos.codigoInventarioEquipo(), datos.marcaEquipo(), datos.modeloEquipo(), datos.numeroSerieEquipo(), datos.procesadorEquipo(), datos.memoriaRamEquipo(), datos.almacenamientoEquipo(), datos.osEquipo(), datos.fechaRegistroEquipo(), datos.estadoEquipo(), id);
        return filas == 0 ? null : buscarPorId(id);
    }
}
