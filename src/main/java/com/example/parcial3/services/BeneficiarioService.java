package com.example.parcial3.services;

import com.example.parcial3.dto.CreateBeneficiarioRequest;
import com.example.parcial3.models.Beneficiario;
import org.springframework.stereotype.Service;

@Service
public class BeneficiarioService extends ServicioEnMemoria<Beneficiario> {

    public BeneficiarioService() {
        agregar(new Beneficiario(nuevoId(), "Escuela", "Primaria Benito Juárez", "Tabletas para clases digitales en el salón"));
        agregar(new Beneficiario(nuevoId(), "Escuela", "Secundaria Técnica 67", "Laptops para el taller de informática"));
        agregar(new Beneficiario(nuevoId(), "Organización", "Fundación Pablo Armando", "Laptops para capacitación comunitaria"));
        agregar(new Beneficiario(nuevoId(), "Persona", "Estudiante de preparatoria", "Laptop para hacer tareas escolares"));
        agregar(new Beneficiario(nuevoId(), "Institución", "Biblioteca Municipal", "Computadoras de escritorio para consulta pública"));
    }

    public Beneficiario crear(CreateBeneficiarioRequest datos) {
        validar(datos);
        return agregar(new Beneficiario(nuevoId(), datos.tipoBeneficiario(), datos.institucionBeneficiario(), datos.necesidadBeneficiario()));
    }

    public Beneficiario actualizar(int id, CreateBeneficiarioRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Beneficiario(id, datos.tipoBeneficiario(), datos.institucionBeneficiario(), datos.necesidadBeneficiario()));
    }

    private void validar(CreateBeneficiarioRequest datos) {
        exigirTexto(datos.tipoBeneficiario(), "tipoBeneficiario");
        exigirTexto(datos.institucionBeneficiario(), "institucionBeneficiario");
        exigirTexto(datos.necesidadBeneficiario(), "necesidadBeneficiario");
    }
}