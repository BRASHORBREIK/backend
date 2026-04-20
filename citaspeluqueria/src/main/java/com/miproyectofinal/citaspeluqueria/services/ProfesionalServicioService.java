package com.miproyectofinal.citaspeluqueria.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.miproyectofinal.citaspeluqueria.entities.*;
import com.miproyectofinal.citaspeluqueria.repositories.*;

@Service
public class ProfesionalServicioService {

    private final ProfesionalServicioRepository ProfesionalServiciorepository;
    private final DeprofesionalRepository profesionalRepository;
    private final DeservicioRepository servicioRepository;

    public ProfesionalServicioService(ProfesionalServicioRepository ProfesionalServiciorepository, DeprofesionalRepository profesionalRepository, DeservicioRepository servicioRepository) {
        this.ProfesionalServiciorepository = ProfesionalServiciorepository;
        this.profesionalRepository = profesionalRepository;
        this.servicioRepository = servicioRepository;
    }

    public List<ProfesionalServicio> listar() {
        return ProfesionalServiciorepository.findAll();
    }

    public ProfesionalServicio obtenerPorId(Long id) {
        return ProfesionalServiciorepository.findById(id).orElse(null);
    }

    public List<ProfesionalServicio> listarPorProfesional(Long id) {
        return ProfesionalServiciorepository.findByDeprofesionalId(id);
    }

    public ProfesionalServicio guardar(Long profesionalId, Long servicioId) {

        if (profesionalId == null || servicioId == null) {
            return null;
        }

        Deprofesional profesional = profesionalRepository.findById(profesionalId).orElse(null);
        Deservicio servicio = servicioRepository.findById(servicioId).orElse(null);

        if (profesional == null || servicio == null) {
            return null;
        }

        if (ProfesionalServiciorepository.existsByDeprofesionalIdAndDeservicioId(profesionalId, servicioId)) {
            return null;
        }

        ProfesionalServicio nuevo = new ProfesionalServicio();
        nuevo.setDeprofesional(profesional);
        nuevo.setDeservicio(servicio);

        return ProfesionalServiciorepository.save(nuevo);
    }

    public ProfesionalServicio actualizar(Long id, ProfesionalServicio ps) {

    ProfesionalServicio existente = obtenerPorId(id);

    if (existente == null) {
        return null;
    }

    if (ps.getDeprofesional() == null || ps.getDeservicio() == null) {
        return null;
    }

    existente.setDeprofesional(ps.getDeprofesional());
    existente.setDeservicio(ps.getDeservicio());

    return ProfesionalServiciorepository.save(existente);
}

    public ProfesionalServicio eliminar(Long id) {

        ProfesionalServicio existente = obtenerPorId(id);

        if (existente == null) {
            return null;
        }

        ProfesionalServiciorepository.delete(existente);
        return existente;
    }
}