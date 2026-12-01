package com.example.parcial3.services;

import com.example.parcial3.dto.CreateEquipoRequest;
import com.example.parcial3.models.Equipo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

// Guarda los registros de Equipos en memoria, dentro de la lista doblemente ligada de ServicioEnMemoria.
@Service
public class EquipoService extends ServicioEnMemoria<Equipo> {

    private final DonacionService donacionService;
    private final CategoriaService categoriaService;

    // Inyección por constructor de los services de las llaves foráneas; empieza con los registros del script.
    public EquipoService(DonacionService donacionService, CategoriaService categoriaService) {
        this.donacionService = donacionService;
        this.categoriaService = categoriaService;
        agregar(new Equipo(nuevoId(), 2, 1, 1001, "Dell", "Latitude 5490", "5CD8241XYZ", "Intel Core i5-8350U", "8 GB DDR4", "256GB SSD", "Windows 10 Pro", LocalDate.parse("2026-09-21"), "Asignado"));
        agregar(new Equipo(nuevoId(), 1, 2, 1002, "Samsung", "Galaxy Tab A8", "R9PT40ABC1X", "Unisoc T618", "3 GB", "32GB", "Android 14", LocalDate.parse("2026-09-16"), "Asignado"));
        agregar(new Equipo(nuevoId(), 3, 1, 1003, "Acer", "Aspire 5 A515-51", "NXGP4AL0047", "Intel Core i5-7200U", "8 GB DDR4", "1TB HDD", "Windows 10 Home", LocalDate.parse("2026-10-02"), "Asignado"));
        agregar(new Equipo(nuevoId(), 4, 3, 1004, "Dell", "OptiPlex 7050", "7HGQ2K2", "Intel Core i5-7500", "8 GB DDR4", "500GB HDD", "Windows 10 Pro", LocalDate.parse("2026-10-06"), "En reparación"));
        agregar(new Equipo(nuevoId(), 5, 5, 1005, "Samsung", "Galaxy S22", "R5CT21XYZ8P", "Snapdragon 8 Gen 1", "8 GB", "128GB", "Android 14", LocalDate.parse("2026-11-16"), "Pendiente de diagnóstico"));
    }

    public Equipo crear(CreateEquipoRequest datos) {
        validar(datos);
        return agregar(new Equipo(nuevoId(), datos.idDonacion(), datos.idCategoria(), datos.codigoInventarioEquipo(), datos.marcaEquipo(), datos.modeloEquipo(), datos.numeroSerieEquipo(), datos.procesadorEquipo(), datos.memoriaRamEquipo(), datos.almacenamientoEquipo(), datos.osEquipo(), datos.fechaRegistroEquipo(), datos.estadoEquipo()));
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Equipo actualizar(int id, CreateEquipoRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Equipo(id, datos.idDonacion(), datos.idCategoria(), datos.codigoInventarioEquipo(), datos.marcaEquipo(), datos.modeloEquipo(), datos.numeroSerieEquipo(), datos.procesadorEquipo(), datos.memoriaRamEquipo(), datos.almacenamientoEquipo(), datos.osEquipo(), datos.fechaRegistroEquipo(), datos.estadoEquipo()));
    }

    // Los registros que pertenecen a un registro de Donaciones
    public List<Equipo> listarPorDonacion(int idDonacion) {
        return listarPor(registro -> registro.idDonacion() == idDonacion);
    }

    // Revisa obligatorios y que las llaves foráneas existan; si algo falla responde 400 con el mensaje
    private void validar(CreateEquipoRequest datos) {
        exigirTexto(datos.marcaEquipo(), "marcaEquipo");
        exigirTexto(datos.modeloEquipo(), "modeloEquipo");
        exigirTexto(datos.numeroSerieEquipo(), "numeroSerieEquipo");
        exigirTexto(datos.procesadorEquipo(), "procesadorEquipo");
        exigirTexto(datos.memoriaRamEquipo(), "memoriaRamEquipo");
        exigirTexto(datos.almacenamientoEquipo(), "almacenamientoEquipo");
        exigirTexto(datos.osEquipo(), "osEquipo");
        exigir(datos.fechaRegistroEquipo() != null, "El campo fechaRegistroEquipo es obligatorio");
        exigirTexto(datos.estadoEquipo(), "estadoEquipo");
        exigir(donacionService.buscarPorId(datos.idDonacion()) != null, "No existe el registro con ID_donacion " + datos.idDonacion());
        exigir(categoriaService.buscarPorId(datos.idCategoria()) != null, "No existe el registro con ID_categoria " + datos.idCategoria());
    }
}
