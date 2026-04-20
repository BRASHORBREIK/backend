package com.miproyectofinal.citaspeluqueria.controller;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.miproyectofinal.citaspeluqueria.entities.Decita;
import com.miproyectofinal.citaspeluqueria.services.DecitaService;
import com.miproyectofinal.citaspeluqueria.services.SesionService;

import jakarta.servlet.http.HttpSession;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/apis/citas")
public class DecitaController {

    private final DecitaService service;
    private final SesionService sesionService;

    public DecitaController(DecitaService service, SesionService sesionService) {
        this.service = service;
        this.sesionService = sesionService;
    }

    @GetMapping
    public ResponseEntity<?> listar(HttpSession session) {

        if (!sesionService.haysesion(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "No has iniciado sesión"));
        }

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Acceso denegado"));
        }

        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/mis-citas")
    public ResponseEntity<?> misCitas(HttpSession session) {

        if (!sesionService.haysesion(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "No has iniciado sesión"));
        }

        return ResponseEntity.ok(service.listarPorUsuario(session));
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Decita cita, HttpSession session) {

        if (!sesionService.haysesion(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "No has iniciado sesión"));
        }

        Decita nueva = service.guardar(cita, session);

        if (nueva == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "No se pudo crear la cita"));
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Decita cita, HttpSession session) {

        if (!sesionService.haysesion(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "No has iniciado sesión"));
        }

        Decita actualizada = service.actualizar(id, cita, session);

        if (actualizada == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "No se pudo actualizar la cita"));
        }

        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id, HttpSession session) {

        if (!sesionService.haysesion(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "No has iniciado sesión"));
        }

        Decita eliminada = service.eliminar(id, session);

        if (eliminada == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "No se pudo eliminar la cita"));
        }

        return ResponseEntity.ok(Map.of("mensaje", "Cita eliminada"));
    }
}