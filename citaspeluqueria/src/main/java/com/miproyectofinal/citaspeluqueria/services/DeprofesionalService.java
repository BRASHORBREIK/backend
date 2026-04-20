package com.miproyectofinal.citaspeluqueria.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.miproyectofinal.citaspeluqueria.entities.Deprofesional;
import com.miproyectofinal.citaspeluqueria.repositories.DeprofesionalRepository;

@Service
public class DeprofesionalService {

    private final DeprofesionalRepository deprofesionalRepository;

    public DeprofesionalService(DeprofesionalRepository deprofesionalRepository) {
        this.deprofesionalRepository = deprofesionalRepository;
    }

    public List<Deprofesional> listar() {
        return deprofesionalRepository.findAll();
    }

    public Deprofesional obtenerPorId(Long id) {
        return deprofesionalRepository.findById(id).orElse(null);
    }

    public Deprofesional guardar(Deprofesional deprofesional) {
        return deprofesionalRepository.save(deprofesional);
    }

    public Deprofesional actualizar(Long id, Deprofesional actualizado) {

        Deprofesional existente = obtenerPorId(id);

        if (existente == null) {
            return null;
        }

        existente.setNombre(actualizado.getNombre());
        existente.setActivo(actualizado.getActivo());

        return deprofesionalRepository.save(existente);
    }

    public Deprofesional eliminar(Long id) {

        Deprofesional existente = obtenerPorId(id);

        if (existente == null) {
            return null;
        }

        deprofesionalRepository.delete(existente);
        return existente;
    }
}