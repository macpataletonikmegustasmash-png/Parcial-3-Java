package com.example.parcial3.services;

import com.example.parcial3.models.ConId;
import com.example.parcial3.structures.DoublyLinkedList;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
public abstract class ServicioEnMemoria<T extends ConId> {

    private final DoublyLinkedList<T> registros = new DoublyLinkedList<>();
    private int siguienteId = 1;

    protected int nuevoId() {
        return siguienteId++;
    }

    public List<T> listar() {
        return registros.toList();
    }

    public T buscarPorId(int id) {
        for (T registro : registros.toList()) {
            if (registro.id() == id) {
                return registro;
            }
        }
        return null;
    }

    protected List<T> listarPor(Predicate<T> condicion) {
        List<T> resultado = new ArrayList<>();
        for (T registro : registros.toList()) {
            if (condicion.test(registro)) {
                resultado.add(registro);
            }
        }
        return resultado;
    }

    protected T agregar(T registro) {
        registros.insertLast(registro);
        return registro;
    }

    protected T reemplazar(int id, T nuevo) {
        registros.replace(buscarPorId(id), nuevo);
        return nuevo;
    }

    protected void exigir(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensaje);
        }
    }

    protected void exigirTexto(String valor, String campo) {
        exigir(valor != null && !valor.isBlank(), "El campo " + campo + " es obligatorio");
    }
}
