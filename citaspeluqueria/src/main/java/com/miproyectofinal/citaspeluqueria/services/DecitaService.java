package com.miproyectofinal.citaspeluqueria.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.miproyectofinal.citaspeluqueria.entities.*;
import com.miproyectofinal.citaspeluqueria.repositories.*;

import jakarta.servlet.http.HttpSession;

@Service
public class DecitaService {

    private final DecitaRepository decitaRepository;
    private final SesionService sesionService;
    private final DeusuarioRepository usuarioRepository;
    private final DehorarioRepository dehorarioRepository;
    private final DehorarioService dehorarioService;
    private final ProfesionalServicioRepository profesionalServicioRepository;

    public DecitaService(DecitaRepository decitaRepository, SesionService sesionService, DeusuarioRepository usuarioRepository, DehorarioRepository dehorarioRepository, DehorarioService dehorarioService, ProfesionalServicioRepository profesionalServicioRepository) {
        this.decitaRepository = decitaRepository;
        this.sesionService = sesionService;
        this.usuarioRepository = usuarioRepository;
        this.dehorarioRepository = dehorarioRepository;
        this.dehorarioService = dehorarioService;
        this.profesionalServicioRepository = profesionalServicioRepository;
    }

    public List<Decita> listar() {
        return decitaRepository.findAll();
    }

    public Decita obtenerPorId(Long id) {
        return decitaRepository.findById(id).orElse(null);
    }

    public List<Decita> listarPorUsuario(HttpSession session) {
        UsuarioSesion usuario = sesionService.obtenerUsuario(session);

        if (usuario == null) {
            return null;
        }

        return decitaRepository.findByDeusuarioId(usuario.getId());
    }

    public boolean esPropietario(Decita cita, HttpSession session) {
        UsuarioSesion usuario = sesionService.obtenerUsuario(session);

        if (usuario == null) {
            return false;
        }

        return cita.getDeusuario().getId().equals(usuario.getId());
    }

    public Decita guardar(Decita cita, HttpSession session) {

        UsuarioSesion usuarioSesion = sesionService.obtenerUsuario(session);

        if (usuarioSesion == null) {
            return null;
        }

        if (cita.getFecha() == null || cita.getHora() == null ||
            cita.getDeprofesional() == null || cita.getDeservicio() == null) {
            return null;
        }

        if (cita.getFecha().compareTo(LocalDate.now()) < 0) {
            return null;
        }

        Deusuario usuario = usuarioRepository.findById(usuarioSesion.getId()).orElse(null);

        if (usuario == null) {
            return null;
        }

        if (!cita.getDeprofesional().getActivo()) {
            return null;
        }

        if (!profesionalServicioRepository.existsByDeprofesionalIdAndDeservicioId(cita.getDeprofesional().getId(), cita.getDeservicio().getId())) {
            return null;
        }

        Dehorario horario = dehorarioRepository.findByDeprofesionalIdAndFechaAndHora(cita.getDeprofesional().getId(), cita.getFecha(), cita.getHora()
        );

        if (horario == null || !horario.getDisponible()) {
            return null;
        }

        dehorarioService.marcarComoNoDisponible(horario);

        cita.setDeusuario(usuario);

        return decitaRepository.save(cita);
    }

    public Decita actualizar(Long id, Decita citaActualizada, HttpSession session) {

        Decita existente = obtenerPorId(id);

        if (existente == null) {
            return null;
        }

        if (!esPropietario(existente, session)) {
            return null;
        }

        if (citaActualizada.getFecha() == null || citaActualizada.getHora() == null ||
            citaActualizada.getDeprofesional() == null || citaActualizada.getDeservicio() == null) {
            return null;
        }

        if (citaActualizada.getFecha().compareTo(LocalDate.now()) < 0) {
            return null;
        }

        if (!citaActualizada.getDeprofesional().getActivo()) {
            return null;
        }

        if (!profesionalServicioRepository.existsByDeprofesionalIdAndDeservicioId(citaActualizada.getDeprofesional().getId(), citaActualizada.getDeservicio().getId())) {
            return null;
        }

        Dehorario horarioNuevo = dehorarioRepository.findByDeprofesionalIdAndFechaAndHora(citaActualizada.getDeprofesional().getId(), citaActualizada.getFecha(), citaActualizada.getHora()
        );

        if (horarioNuevo == null || !horarioNuevo.getDisponible()) {
            return null;
        }

        Dehorario horarioAnterior = dehorarioRepository.findByDeprofesionalIdAndFechaAndHora(existente.getDeprofesional().getId(), existente.getFecha(), existente.getHora()
        );

        if (horarioAnterior != null) {
            dehorarioService.marcarComoDisponible(horarioAnterior);
        }

        dehorarioService.marcarComoNoDisponible(horarioNuevo);

        existente.setFecha(citaActualizada.getFecha());
        existente.setHora(citaActualizada.getHora());
        existente.setDeservicio(citaActualizada.getDeservicio());
        existente.setDeprofesional(citaActualizada.getDeprofesional());

        return decitaRepository.save(existente);
    }

    public Decita eliminar(Long id, HttpSession session) {

        Decita existente = obtenerPorId(id);

        if (existente == null) {
            return null;
        }

        if (!esPropietario(existente, session)) {
            return null;
        }

        Dehorario horario = dehorarioRepository.findByDeprofesionalIdAndFechaAndHora(existente.getDeprofesional().getId(), existente.getFecha(), existente.getHora()
        );

        if (horario != null) {
            dehorarioService.marcarComoDisponible(horario);
        }

        decitaRepository.delete(existente);
        return existente;
    }
}