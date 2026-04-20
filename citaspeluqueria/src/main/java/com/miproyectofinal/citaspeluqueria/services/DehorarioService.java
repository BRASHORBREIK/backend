package com.miproyectofinal.citaspeluqueria.services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.stereotype.Service;
import com.miproyectofinal.citaspeluqueria.entities.Dehorario;
import com.miproyectofinal.citaspeluqueria.repositories.DehorarioRepository;

@Service
public class DehorarioService {

    private final DehorarioRepository dehorarioRepository;

    public DehorarioService(DehorarioRepository dehorarioRepository) {
        this.dehorarioRepository = dehorarioRepository;
    }

    public List<Dehorario> listar() {
        return dehorarioRepository.findAll();
    }

    public Dehorario obtenerPorId(Long id) {
        return dehorarioRepository.findById(id).orElse(null);
    }

    public List<Dehorario> listarPorProfesional(Long profesionalId) {
        return dehorarioRepository.findByDeprofesionalId(profesionalId);
    }

    public Dehorario guardar(Dehorario horario) {

        if (horario.getDeprofesional() == null) {
            return null;
        }

        if (horario.getFecha().compareTo(LocalDate.now()) < 0) {
            return null;
        }

        if (horario.getFecha().equals(LocalDate.now()) &&
            horario.getHora().compareTo(LocalTime.now()) < 0) {
            return null;
        }

        Dehorario existente = dehorarioRepository.findByDeprofesionalIdAndFechaAndHora(horario.getDeprofesional().getId(), horario.getFecha(), horario.getHora());

        if (existente != null) {
            return null;
        }

        horario.setDisponible(true);

        return dehorarioRepository.save(horario);
    }

    public Dehorario actualizar(Long id, Dehorario horarioActualizado) {
        Dehorario existente = obtenerPorId(id);
        if (existente == null) {
            return null;
        }
        existente.setFecha(horarioActualizado.getFecha());
        existente.setHora(horarioActualizado.getHora());
        existente.setDisponible(horarioActualizado.getDisponible());

        if (horarioActualizado.getDeprofesional() != null) {
            existente.setDeprofesional(horarioActualizado.getDeprofesional());
        }
        return dehorarioRepository.save(existente);
    }

    public Dehorario marcarComoDisponible(Dehorario horario) {

    if (horario == null) {
        return null;
    }

    horario.setDisponible(true);
    return dehorarioRepository.save(horario);
}

    public Dehorario marcarComoNoDisponible(Dehorario horario) {
        if (horario == null) {
            return null;
        }
        horario.setDisponible(false);
        return dehorarioRepository.save(horario);
    }

    public Dehorario eliminar(Long id) {
        Dehorario existente = obtenerPorId(id);
        if (existente == null) {
            return null;
        }
        dehorarioRepository.delete(existente);
        return existente;
    }
}