package com.example.parcial3.services;

import com.example.parcial3.dto.CreateRolRequest;
import com.example.parcial3.models.Rol;
import com.example.parcial3.repositories.RolRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolService extends ServicioBase {

    private final RolRepository rolRepository;

    public RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    public List<Rol> listar() {
        return rolRepository.listar();
    }

    public Rol buscarPorId(int id) {
        Rol rol = rolRepository.buscarPorId(id);
        exigirExiste(rol, "No existe el rol " + id);
        return rol;
    }

    public Rol crear(CreateRolRequest datos) {
        return rolRepository.crear(datos);
    }

    public Rol actualizar(int id, CreateRolRequest datos) {
        buscarPorId(id);
        return rolRepository.actualizar(id, datos);
    }
}