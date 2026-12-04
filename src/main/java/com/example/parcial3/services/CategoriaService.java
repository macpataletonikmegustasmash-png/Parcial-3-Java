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
        Categoria categoria = categoriaRepository.buscarPorId(id);
        exigirExiste(categoria, "No existe la categoría " + id);
        return categoria;
    }

    public Categoria crear(CreateCategoriaRequest datos) {
        return categoriaRepository.crear(datos);
    }

    public Categoria actualizar(int id, CreateCategoriaRequest datos) {
        buscarPorId(id);
        return categoriaRepository.actualizar(id, datos);
    }
}