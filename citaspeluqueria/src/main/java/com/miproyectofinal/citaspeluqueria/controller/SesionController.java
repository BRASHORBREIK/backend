package com.miproyectofinal.citaspeluqueria.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.miproyectofinal.citaspeluqueria.entities.Deusuario;
import com.miproyectofinal.citaspeluqueria.entities.UsuarioSesion;
import com.miproyectofinal.citaspeluqueria.services.SesionService;
import com.miproyectofinal.citaspeluqueria.services.DeusuarioService;

import jakarta.servlet.http.HttpSession;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/apis/sesion")
public class SesionController {

    private final SesionService sesionService;
    private final DeusuarioService usuarioService;

    public SesionController(SesionService sesionService, DeusuarioService usuarioService) {
        this.sesionService = sesionService;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioSesion datos, HttpSession session) {

        Deusuario usuario = usuarioService.autenticar(datos.getCorreo(), datos.getContrasena());

        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error:", "Credenciales inválidas"));
        }

        UsuarioSesion usuarioSesion = new UsuarioSesion();
        usuarioSesion.setId(usuario.getId());
        usuarioSesion.setNombre(usuario.getNombre());
        usuarioSesion.setCorreo(usuario.getCorreo());
        usuarioSesion.setRol(usuario.getRol());

        sesionService.guardarUsuario(session, usuarioSesion);

        return ResponseEntity.ok(usuarioSesion);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        sesionService.cerrarSesion(session);
        return ResponseEntity.ok(Map.of("error:", "Sesión cerrada"));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(HttpSession session) {

        UsuarioSesion usuario = sesionService.obtenerUsuario(session);

        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "No hay sesión iniciada"));
        }

        return ResponseEntity.ok(usuario);
    }
}