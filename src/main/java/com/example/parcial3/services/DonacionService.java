package com.example.parcial3.services;

import com.example.parcial3.dto.CreateDonacionRequest;
import com.example.parcial3.models.Donacion;
import com.example.parcial3.repositories.DonacionRepository;
import com.example.parcial3.repositories.DonadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonacionService extends ServicioBase {

    private final DonacionRepository donacionRepository;
    private final DonadorRepository donadorRepository;

    public DonacionService(DonacionRepository donacionRepository, DonadorRepository donadorRepository) {
        this.donacionRepository = donacionRepository;
        this.donadorRepository = donadorRepository;
    }

    public List<Donacion> listar() {
        return donacionRepository.listar();
    }

    public Donacion buscarPorId(int id) {
        return donacionRepository.buscarPorId(id);
    }

    public Donacion crear(CreateDonacionRequest datos) {
        validar(datos);
        return donacionRepository.crear(datos);
    }

    public Donacion actualizar(int id, CreateDonacionRequest datos) {
        if (donacionRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return donacionRepository.actualizar(id, datos);
    }

    private void validar(CreateDonacionRequest datos) {
        exigir(datos.fechaDonacion() != null, "El campo fechaDonacion es obligatorio");
        exigirTexto(datos.tipoEntregaDonacion(), "tipoEntregaDonacion");
        exigirTexto(datos.estadoDonacion(), "estadoDonacion");
        exigir(donadorRepository.buscarPorId(datos.idDonador()) != null, "No existe el registro con ID_donador " + datos.idDonador());
    }
}