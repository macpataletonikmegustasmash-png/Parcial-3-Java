package com.example.parcial3.services;

import com.example.parcial3.dto.CreateCategoriaRequest;
import com.example.parcial3.models.Categoria;
import com.example.parcial3.repositories.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService extends ServicioBase {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listar() {
        return categoriaRepository.listar();
    }

    public Categoria buscarPorId(int id) {
        return categoriaRepository.buscarPorId(id);
    }

    public Categoria crear(CreateCategoriaRequest datos) {
        validar(datos);
        return categoriaRepository.crear(datos);
    }

    public Categoria actualizar(int id, CreateCategoriaRequest datos) {
        if (categoriaRepository.buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return categoriaRepository.actualizar(id, datos);
    }

    private void validar(CreateCategoriaRequest datos) {
        exigirTexto(datos.nombreCategoria(), "nombreCategoria");
        exigirTexto(datos.descripcionCategoria(), "descripcionCategoria");
        exigirTexto(datos.estadoCategoria(), "estadoCategoria");
    }
}