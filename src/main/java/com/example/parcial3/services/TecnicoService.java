package com.example.parcial3.services;

import com.example.parcial3.dto.CreateTecnicoRequest;
import com.example.parcial3.models.Tecnico;
import org.springframework.stereotype.Service;

@Service
public class TecnicoService extends ServicioEnMemoria<Tecnico> {

    public TecnicoService() {
        agregar(new Tecnico(nuevoId(), "Hardware de laptops", "Disponible"));
        agregar(new Tecnico(nuevoId(), "Computadoras de escritorio", "Ocupado"));
        agregar(new Tecnico(nuevoId(), "Tabletas y celulares", "Disponible"));
        agregar(new Tecnico(nuevoId(), "Pantallas", "Disponible"));
        agregar(new Tecnico(nuevoId(), "Software y sistemas", "Disponible"));
    }

    public Tecnico crear(CreateTecnicoRequest datos) {
        validar(datos);
        return agregar(new Tecnico(nuevoId(), datos.especialidadTecnico(), datos.disponibilidadTecnico()));
    }

    public Tecnico actualizar(int id, CreateTecnicoRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Tecnico(id, datos.especialidadTecnico(), datos.disponibilidadTecnico()));
    }

    private void validar(CreateTecnicoRequest datos) {
        exigirTexto(datos.especialidadTecnico(), "especialidadTecnico");
        exigirTexto(datos.disponibilidadTecnico(), "disponibilidadTecnico");
    }
}