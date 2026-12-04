package com.example.parcial3.services;

import com.example.parcial3.dto.CreateDonadorRequest;
import com.example.parcial3.models.Donador;
import com.example.parcial3.repositories.DonadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonadorService extends ServicioBase {

    private final DonadorRepository donadorRepository;

    public DonadorService(DonadorRepository donadorRepository) {
        this.donadorRepository = donadorRepository;
    }

    public List<Donador> listar() {
        return donadorRepository.listar();
    }

    public Donador buscarPorId(int id) {
        Donador donador = donadorRepository.buscarPorId(id);
        exigirExiste(donador, "No existe el donador " + id);
        return donador;
    }

    public Donador crear(CreateDonadorRequest datos) {
        return donadorRepository.crear(datos);
    }

    public Donador actualizar(int id, CreateDonadorRequest datos) {
        buscarPorId(id);
        return donadorRepository.actualizar(id, datos);
    }
}