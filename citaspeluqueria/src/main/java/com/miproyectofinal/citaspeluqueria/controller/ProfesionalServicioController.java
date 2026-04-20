package com.miproyectofinal.citaspeluqueria.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.miproyectofinal.citaspeluqueria.entities.ProfesionalServicio;
import com.miproyectofinal.citaspeluqueria.services.ProfesionalServicioService;
import com.miproyectofinal.citaspeluqueria.services.SesionService;

import jakarta.servlet.http.HttpSession;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/apis/profesional-servicio")
public class ProfesionalServicioController {

    private final ProfesionalServicioService profesionalServicioService;
    private final SesionService sesionService;

    public ProfesionalServicioController(ProfesionalServicioService profesionalServicioService, SesionService sesionService) {
        this.profesionalServicioService = profesionalServicioService;
        this.sesionService = sesionService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<ProfesionalServicio>> listar() {
        return ResponseEntity.ok(profesionalServicioService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {

        ProfesionalServicio ps = profesionalServicioService.obtenerPorId(id);

        if (ps == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Relación no encontrada"));
        }

        return ResponseEntity.ok(ps);
    }

    @GetMapping("/profesional/{id}")
    public ResponseEntity<List<ProfesionalServicio>> listarPorProfesional(@PathVariable Long id) {
        return ResponseEntity.ok(profesionalServicioService.listarPorProfesional(id));
    }

    @PostMapping("/crear")
    public ResponseEntity<?> crear(@RequestBody ProfesionalServicio ps, HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Acceso denegado"));
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(profesionalServicioService.guardar(ps.getDeprofesional().getId(), ps.getDeservicio().getId()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody ProfesionalServicio ps,
            HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        ProfesionalServicio actualizado = profesionalServicioService.actualizar(id, ps);

        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id, HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        ProfesionalServicio eliminado = profesionalServicioService.eliminar(id);

        if (eliminado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(Map.of("mensaje", "Eliminado"));
    }
}