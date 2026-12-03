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
        return donadorRepository.buscarPorId(id);
    }

    public Donador crear(CreateDonadorRequest datos) {
        validar(datos);
        return donadorRepository.crear(datos);
    }

    public Donador actualizar(int id, CreateDonadorRequest datos) {
        if (donadorRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return donadorRepository.actualizar(id, datos);
    }

    private void validar(CreateDonadorRequest datos) {
        exigirTexto(datos.tipoDonador(), "tipoDonador");
        exigirTexto(datos.calleDonador(), "calleDonador");
        exigir(datos.cpDonador() >= 10000 && datos.cpDonador() <= 99999, "El código postal debe tener 5 dígitos");
    }
}
