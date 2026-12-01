package com.example.parcial3.services;

import com.example.parcial3.dto.CreateEvaluacionRequest;
import com.example.parcial3.models.Evaluacion;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class EvaluacionService extends ServicioEnMemoria<Evaluacion> {

    private final DonacionService donacionService;
    private final BeneficiarioService beneficiarioService;

    public EvaluacionService(DonacionService donacionService, BeneficiarioService beneficiarioService) {
        this.donacionService = donacionService;
        this.beneficiarioService = beneficiarioService;
        agregar(new Evaluacion(nuevoId(), 1, 1, LocalDate.parse("2026-10-30"), "Funciona correctamente", "Las tabletas encienden bien y la batería dura toda la jornada", 10));
        agregar(new Evaluacion(nuevoId(), 2, 2, LocalDate.parse("2026-11-13"), "Funciona correctamente", "Rendimiento adecuado para las prácticas del taller", 9));
        agregar(new Evaluacion(nuevoId(), 2, 3, LocalDate.parse("2026-11-15"), "Funciona con fallas menores", "Una de las laptops hace ruido en el ventilador", 8));
        agregar(new Evaluacion(nuevoId(), 3, 4, LocalDate.parse("2026-11-18"), "Funciona correctamente", "La pantalla y la batería nuevas funcionan bien", 9));
        agregar(new Evaluacion(nuevoId(), 1, 1, LocalDate.parse("2026-11-25"), "Funciona con fallas menores", "Dos tabletas presentan falla en el puerto de carga", 8));
    }

    public Evaluacion crear(CreateEvaluacionRequest datos) {
        validar(datos);
        return agregar(new Evaluacion(nuevoId(), datos.idDonacion(), datos.idBeneficiario(), datos.fechaEvaluacion(), datos.estadoFuncionamientoEvaluacion(), datos.observacionesEvaluacion(), datos.calificacionEvaluacion()));
    }

    public Evaluacion actualizar(int id, CreateEvaluacionRequest datos) {
        if (buscarPorId(id) == null) {
            return null;
        }
        validar(datos);
        return reemplazar(id, new Evaluacion(id, datos.idDonacion(), datos.idBeneficiario(), datos.fechaEvaluacion(), datos.estadoFuncionamientoEvaluacion(), datos.observacionesEvaluacion(), datos.calificacionEvaluacion()));
    }

    private void validar(CreateEvaluacionRequest datos) {
        exigir(datos.fechaEvaluacion() != null, "El campo fechaEvaluacion es obligatorio");
        exigirTexto(datos.estadoFuncionamientoEvaluacion(), "estadoFuncionamientoEvaluacion");
        exigir(donacionService.buscarPorId(datos.idDonacion()) != null, "No existe el registro con ID_donacion " + datos.idDonacion());
        exigir(beneficiarioService.buscarPorId(datos.idBeneficiario()) != null, "No existe el registro con ID_beneficiario " + datos.idBeneficiario());
        exigir(datos.calificacionEvaluacion() >= 1 && datos.calificacionEvaluacion() <= 10,
                "La calificación debe ser del 1 al 10");
    }
}
