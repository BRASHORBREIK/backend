package com.miproyectofinal.citaspeluqueria.services;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.miproyectofinal.citaspeluqueria.entities.Deusuario;
import com.miproyectofinal.citaspeluqueria.repositories.DeusuarioRepository;

@Service
public class DeusuarioService {

    private final DeusuarioRepository deusuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DeusuarioService(DeusuarioRepository deusuarioRepository, PasswordEncoder passwordEncoder) {
        this.deusuarioRepository = deusuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Deusuario> listar() {
        return deusuarioRepository.findAll();
    }

    public Deusuario obtenerPorId(Long id) {
        return deusuarioRepository.findById(id).orElse(null);
    }

    public Deusuario guardar(Deusuario deusuario) {

        if (deusuarioRepository.existsByCorreo(deusuario.getCorreo())) {
            return null;
        }

        deusuario.setContrasena(passwordEncoder.encode(deusuario.getContrasena()));

        return deusuarioRepository.save(deusuario);
    }

    public Deusuario actualizar(Long id, Deusuario actualizado) {

        Deusuario existente = obtenerPorId(id);

        if (existente == null) {
            return null;
        }

        existente.setNombre(actualizado.getNombre());
        existente.setCorreo(actualizado.getCorreo());
        existente.setRol(actualizado.getRol());

        return deusuarioRepository.save(existente);
    }

    public Deusuario eliminar(Long id) {

        Deusuario existente = obtenerPorId(id);

        if (existente == null) {
            return null;
        }

        deusuarioRepository.delete(existente);
        return existente;
    }

    public Deusuario autenticar(String correo, String contrasena) {

        Deusuario usuario = deusuarioRepository.findByCorreo(correo);

        if (usuario == null) {
            return null;
        }

        if (passwordEncoder.matches(contrasena, usuario.getContrasena())) {
            return usuario;
        }

        return null;
    }
}