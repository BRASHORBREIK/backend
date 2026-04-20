package com.miproyectofinal.citaspeluqueria.controller;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.miproyectofinal.citaspeluqueria.entities.Deservicio;
import com.miproyectofinal.citaspeluqueria.services.DeservicioService;
import com.miproyectofinal.citaspeluqueria.services.SesionService;

import jakarta.servlet.http.HttpSession;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/apis/servicios")
public class DeservicioController {

    private final DeservicioService deservicioservice;
    private final SesionService sesionService;

    public DeservicioController(DeservicioService deservicioservice, SesionService sesionService) {
        this.deservicioservice = deservicioservice;
        this.sesionService = sesionService;
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(deservicioservice.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        Deservicio s = deservicioservice.obtenerPorId(id);

        if (s == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Servicio no encontrado"));
        }

        return ResponseEntity.ok(s);
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Deservicio servicio, HttpSession session) {

        if (!sesionService.haysesion(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "No has iniciado sesión"));
        }

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Acceso denegado"));
        }

        Deservicio nuevo = deservicioservice.guardar(servicio);

        if (nuevo == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Datos inválidos"));
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Deservicio servicio, HttpSession session) {

        if (!sesionService.haysesion(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "No has iniciado sesión"));
        }

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Acceso denegado"));
        }

        Deservicio actualizado = deservicioservice.actualizar(id, servicio);

        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Servicio no encontrado"));
        }

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id, HttpSession session) {

        if (!sesionService.haysesion(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "No has iniciado sesión"));
        }

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Acceso denegado"));
        }

        Deservicio eliminado = deservicioservice.eliminar(id);

        if (eliminado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Servicio no encontrado"));
        }

        return ResponseEntity.ok(Map.of("mensaje", "Servicio eliminado"));
    }
}