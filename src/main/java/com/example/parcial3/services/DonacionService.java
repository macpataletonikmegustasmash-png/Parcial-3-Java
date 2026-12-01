package com.example.parcial3.services;

import com.example.parcial3.dto.CreateDonacionRequest;
import com.example.parcial3.models.Donacion;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

// Guarda los registros de Donaciones en memoria, dentro de la lista doblemente ligada de ServicioEnMemoria.
@Service
public class DonacionService extends ServicioEnMemoria<Donacion> {

    private final DonadorService donadorService;

    // Inyección por constructor de los services de las llaves foráneas; empieza con los registros del script.
    public DonacionService(DonadorService donadorService) {
        this.donadorService = donadorService;
        agregar(new Donacion(nuevoId(), 1, LocalDate.parse("2026-09-15"), "Recolección en domicilio", "Lote de 30 tabletas Samsung Galaxy Tab A8 con cargador", "Recibida"));
        agregar(new Donacion(nuevoId(), 4, LocalDate.parse("2026-09-20"), "Entrega en sitio", "Lote de 5 laptops Dell Latitude usadas con cargador", "Recibida"));
        agregar(new Donacion(nuevoId(), 2, LocalDate.parse("2026-10-01"), "Entrega en sitio", "Laptop personal Acer con pantalla dañada", "Recibida"));
        agregar(new Donacion(nuevoId(), 3, LocalDate.parse("2026-10-05"), "Recolección en domicilio", "Lote de 10 computadoras de escritorio dadas de baja", "Recibida"));
        agregar(new Donacion(nuevoId(), 5, LocalDate.parse("2026-11-15"), "Entrega en sitio", "Celular usado sin cargador", "En revisión"));
    }

    public Donacion crear(CreateDonacionRequest datos) {
        validar(datos);
        return agregar(new Donacion(nuevoId(), datos.idDonador(), datos.fechaDonacion(), datos.tipoEntregaDonacion(), datos.observacionesDonacion(), datos.estadoDonacion()));
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Donacion actualizar(int id, CreateDonacionRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Donacion(id, datos.idDonador(), datos.fechaDonacion(), datos.tipoEntregaDonacion(), datos.observacionesDonacion(), datos.estadoDonacion()));
    }

    // Revisa obligatorios y que las llaves foráneas existan; si algo falla responde 400 con el mensaje
    private void validar(CreateDonacionRequest datos) {
        exigir(datos.fechaDonacion() != null, "El campo fechaDonacion es obligatorio");
        exigirTexto(datos.tipoEntregaDonacion(), "tipoEntregaDonacion");
        exigirTexto(datos.estadoDonacion(), "estadoDonacion");
        exigir(donadorService.buscarPorId(datos.idDonador()) != null, "No existe el registro con ID_donador " + datos.idDonador());
    }
}
