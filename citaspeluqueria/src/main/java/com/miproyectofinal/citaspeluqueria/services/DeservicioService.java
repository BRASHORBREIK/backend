package com.miproyectofinal.citaspeluqueria.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.miproyectofinal.citaspeluqueria.entities.Deservicio;
import com.miproyectofinal.citaspeluqueria.repositories.DeservicioRepository;

@Service
public class DeservicioService {

    private final DeservicioRepository deservicioRepository;

    public DeservicioService(DeservicioRepository deservicioRepository) {
        this.deservicioRepository = deservicioRepository;
    }

    public List<Deservicio> listar() {
        return deservicioRepository.findAll();
    }

    public Deservicio obtenerPorId(Long id) {
        return deservicioRepository.findById(id).orElse(null);
    }

    public Deservicio guardar(Deservicio deservicio) {

        if (deservicio.getPrecio() <= 0 || deservicio.getDuracion() <= 0) {
            return null;
        }

        return deservicioRepository.save(deservicio);
    }

    public Deservicio actualizar(Long id, Deservicio actualizado) {

        Deservicio existente = obtenerPorId(id);

        if (existente == null) {
            return null;
        }

        existente.setNombre(actualizado.getNombre());
        existente.setDescripcion(actualizado.getDescripcion());
        existente.setDuracion(actualizado.getDuracion());
        existente.setPrecio(actualizado.getPrecio());

        return deservicioRepository.save(existente);
    }

    public Deservicio eliminar(Long id) {

        Deservicio existente = obtenerPorId(id);

        if (existente == null) {
            return null;
        }

        deservicioRepository.delete(existente);
        return existente;
    }
}