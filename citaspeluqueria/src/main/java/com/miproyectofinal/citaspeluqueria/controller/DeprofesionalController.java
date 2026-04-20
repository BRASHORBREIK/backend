package com.miproyectofinal.citaspeluqueria.controller;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.miproyectofinal.citaspeluqueria.entities.Deprofesional;
import com.miproyectofinal.citaspeluqueria.services.DeprofesionalService;
import com.miproyectofinal.citaspeluqueria.services.SesionService;

import jakarta.servlet.http.HttpSession;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/apis/profesionales")
public class DeprofesionalController {

    private final DeprofesionalService deprofesionalService;
    private final SesionService sesionService;

    public DeprofesionalController(DeprofesionalService deprofesionalService, SesionService sesionService) {
        this.deprofesionalService = deprofesionalService;
        this.sesionService = sesionService;
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(deprofesionalService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        Deprofesional p = deprofesionalService.obtenerPorId(id);
        if (p == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Profesional no encontrado"));
        }
        return ResponseEntity.ok(p);
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Deprofesional p, HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Acceso denegado"));
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(deprofesionalService.guardar(p));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Deprofesional p, HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Acceso denegado"));
        }

        Deprofesional actualizado = deprofesionalService.actualizar(id, p);

        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Profesional no encontrado"));
        }

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id, HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Acceso denegado"));
        }

        Deprofesional eliminado = deprofesionalService.eliminar(id);

        if (eliminado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Profesional no encontrado"));
        }

        return ResponseEntity.ok(Map.of("mensaje", "Profesional eliminado"));
    }
}