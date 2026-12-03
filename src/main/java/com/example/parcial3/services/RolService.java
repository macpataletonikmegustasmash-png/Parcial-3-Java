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
        return rolRepository.buscarPorId(id);
    }

    public Rol crear(CreateRolRequest datos) {
        validar(datos);
        return rolRepository.crear(datos);
    }

    public Rol actualizar(int id, CreateRolRequest datos) {
        if (rolRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return rolRepository.actualizar(id, datos);
    }

    private void validar(CreateRolRequest datos) {
        exigirTexto(datos.nombreRol(), "nombreRol");
        exigirTexto(datos.descripcionRol(), "descripcionRol");
        exigirTexto(datos.estadoRol(), "estadoRol");
    }
}