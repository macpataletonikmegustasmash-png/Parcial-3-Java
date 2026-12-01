package com.example.parcial3.services;

import com.example.parcial3.dto.CreateDonadorRequest;
import com.example.parcial3.models.Donador;
import org.springframework.stereotype.Service;

// Guarda los registros de Donadores en memoria, dentro de la lista doblemente ligada de ServicioEnMemoria.
@Service
public class DonadorService extends ServicioEnMemoria<Donador> {

    // Inyección por constructor; empieza con los registros del script.
    public DonadorService() {
        agregar(new Donador(nuevoId(), "Empresa", "Blvd. Hermanos Serdán", 2653, 72140));
        agregar(new Donador(nuevoId(), "Persona", "Calle 5 de Mayo", 120, 72000));
        agregar(new Donador(nuevoId(), "Institución", "Av. 40 Pte.", 3144, 72000));
        agregar(new Donador(nuevoId(), "Empresa", "Av. Juárez", 2915, 72160));
        agregar(new Donador(nuevoId(), "Persona", "Av. Reforma", 512, 72000));
    }

    public Donador crear(CreateDonadorRequest datos) {
        validar(datos);
        return agregar(new Donador(nuevoId(), datos.tipoDonador(), datos.calleDonador(), datos.numeroDonador(), datos.cpDonador()));
    }

    // Regresa null si el id no existe (el controller responde 404)
    public Donador actualizar(int id, CreateDonadorRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Donador(id, datos.tipoDonador(), datos.calleDonador(), datos.numeroDonador(), datos.cpDonador()));
    }

    // Revisa obligatorios; si algo falla responde 400 con el mensaje
    private void validar(CreateDonadorRequest datos) {
        exigirTexto(datos.tipoDonador(), "tipoDonador");
        exigirTexto(datos.calleDonador(), "calleDonador");
        exigir(datos.cpDonador() >= 10000 && datos.cpDonador() <= 99999, "El código postal debe tener 5 dígitos");
    }
}
