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
        return equipoRepository.buscarPorId(id);
    }

    public List<Equipo> listarPorDonacion(int idDonacion) {
        return equipoRepository.listarPorDonacion(idDonacion);
    }

    public Equipo crear(CreateEquipoRequest datos) {
        validar(datos);
        return equipoRepository.crear(datos);
    }

    public Equipo actualizar(int id, CreateEquipoRequest datos) {
        if (equipoRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return equipoRepository.actualizar(id, datos);
    }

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
        exigir(donacionRepository.buscarPorId(datos.idDonacion()) != null, "No existe el registro con ID_donacion " + datos.idDonacion());
        exigir(categoriaRepository.buscarPorId(datos.idCategoria()) != null, "No existe el registro con ID_categoria " + datos.idCategoria());
    }
}