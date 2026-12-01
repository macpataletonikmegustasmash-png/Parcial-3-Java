package com.example.parcial3.services;

import com.example.parcial3.dto.CreateComponenteRequest;
import com.example.parcial3.models.Componente;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComponenteService extends ServicioEnMemoria<Componente> {

    public ComponenteService() {
        agregar(new Componente(nuevoId(), "Memoria RAM", "Kingston", "KVR26S19S8/8", "Módulo SO-DIMM DDR4 de 8 GB a 2666 MHz para laptop", 450, "Disponible"));
        agregar(new Componente(nuevoId(), "Disco SSD", "Kingston", "A400 480GB", "Unidad de estado sólido SATA de 480 GB", 520, "Disponible"));
        agregar(new Componente(nuevoId(), "Batería para laptop", "Acer", "AL15A32", "Batería de ion de litio de 4 celdas para Aspire", 780, "Pocas piezas"));
        agregar(new Componente(nuevoId(), "Pantalla LCD", "LG", "LP156WH", "Display para laptop de 15.6 pulgadas", 1150, "Disponible"));
        agregar(new Componente(nuevoId(), "Teclado", "Dell", "KB216", "Teclado USB en español para equipo de escritorio", 350, "Agotado"));
    }

    public Componente crear(CreateComponenteRequest datos) {
        validar(datos);
        return agregar(new Componente(nuevoId(), datos.nombreComponente(), datos.marcaComponente(), datos.modeloComponente(), datos.descripcionComponente(), datos.precioComponente(), datos.existenciaComponente()));
    }


    public Componente actualizar(int id, CreateComponenteRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Componente(id, datos.nombreComponente(), datos.marcaComponente(), datos.modeloComponente(), datos.descripcionComponente(), datos.precioComponente(), datos.existenciaComponente()));
    }

    private void validar(CreateComponenteRequest datos) {
        exigirTexto(datos.nombreComponente(), "nombreComponente");
        exigirTexto(datos.marcaComponente(), "marcaComponente");
        exigirTexto(datos.modeloComponente(), "modeloComponente");
        exigirTexto(datos.existenciaComponente(), "existenciaComponente");
        exigir(datos.precioComponente() >= 0, "El precio no puede ser negativo");
        exigir(List.of("Disponible", "Pocas piezas", "Agotado").contains(datos.existenciaComponente()),
                "La existencia debe ser Disponible, Pocas piezas o Agotado");
    }
}
