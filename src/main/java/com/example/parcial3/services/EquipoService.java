package com.example.parcial3.services;

import com.example.parcial3.dto.CreateEquipoRequest;
import com.example.parcial3.models.Equipo;
import com.example.parcial3.repositories.CategoriaRepository;
import com.example.parcial3.repositories.DonacionRepository;
import com.example.parcial3.repositories.EquipoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipoService extends ServicioBase {

    private final EquipoRepository equipoRepository;
    private final DonacionRepository donacionRepository;
    private final CategoriaRepository categoriaRepository;

    public EquipoService(EquipoRepository equipoRepository, DonacionRepository donacionRepository, CategoriaRepository categoriaRepository) {
        this.equipoRepository = equipoRepository;
        this.donacionRepository = donacionRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Equipo> listar() {
        return equipoRepository.listar();
    }

    public Equipo buscarPorId(int id) {
        Equipo equipo = equipoRepository.buscarPorId(id);
        exigirExiste(equipo, "No existe el equipo " + id);
        return equipo;
    }

    public List<Equipo> listarPorDonacion(int idDonacion) {
        exigirExiste(donacionRepository.buscarPorId(idDonacion), "No existe la donación " + idDonacion);
        return equipoRepository.listarPorDonacion(idDonacion);
    }

    public Equipo crear(CreateEquipoRequest datos) {
        validar(datos);
        return equipoRepository.crear(datos);
    }

    public Equipo actualizar(int id, CreateEquipoRequest datos) {
        buscarPorId(id);
        validar(datos);
        return equipoRepository.actualizar(id, datos);
    }

    private void validar(CreateEquipoRequest datos) {
        exigir(donacionRepository.buscarPorId(datos.idDonacion()) != null, "No existe la donación " + datos.idDonacion());
        exigir(categoriaRepository.buscarPorId(datos.idCategoria()) != null, "No existe la categoría " + datos.idCategoria());
    }
}