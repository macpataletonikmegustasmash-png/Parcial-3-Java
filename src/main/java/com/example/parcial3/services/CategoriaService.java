package com.example.parcial3.services;

import com.example.parcial3.dto.CreateCategoriaRequest;
import com.example.parcial3.models.Categoria;
import org.springframework.stereotype.Service;

// Guarda los registros de Categorias en memoria, dentro de la lista doblemente ligada de ServicioEnMemoria.
@Service
public class CategoriaService extends ServicioEnMemoria<Categoria> {

    // Inyección por constructor; empieza con los registros del script.
    public CategoriaService() {
        agregar(new Categoria(nuevoId(), "Laptop", "Computadoras portátiles donadas para uso escolar o administrativo", "Activa"));
        agregar(new Categoria(nuevoId(), "Tableta", "Tabletas donadas para fines educativos", "Activa"));
        agregar(new Categoria(nuevoId(), "Computadora de escritorio", "Equipos de escritorio (CPU) para salas de cómputo y consulta", "Activa"));
        agregar(new Categoria(nuevoId(), "Monitor", "Pantallas para equipos de escritorio", "Activa"));
        agregar(new Categoria(nuevoId(), "Smartphone", "Teléfonos inteligentes para comunicación y uso escolar", "Activa"));
    }

    public Categoria crear(CreateCategoriaRequest datos) {
        validar(datos);
        return agregar(new Categoria(nuevoId(), datos.nombreCategoria(), datos.descripcionCategoria(), datos.estadoCategoria()));
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Categoria actualizar(int id, CreateCategoriaRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Categoria(id, datos.nombreCategoria(), datos.descripcionCategoria(), datos.estadoCategoria()));
    }

    // Revisa obligatorios; si algo falla responde 400 con el mensaje
    private void validar(CreateCategoriaRequest datos) {
        exigirTexto(datos.nombreCategoria(), "nombreCategoria");
        exigirTexto(datos.descripcionCategoria(), "descripcionCategoria");
        exigirTexto(datos.estadoCategoria(), "estadoCategoria");
    }
}
