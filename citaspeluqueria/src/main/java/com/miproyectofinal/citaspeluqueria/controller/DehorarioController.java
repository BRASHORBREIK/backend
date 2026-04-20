package com.miproyectofinal.citaspeluqueria.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.miproyectofinal.citaspeluqueria.entities.Dehorario;
import com.miproyectofinal.citaspeluqueria.services.DehorarioService;
import com.miproyectofinal.citaspeluqueria.services.SesionService;

import jakarta.servlet.http.HttpSession;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/apis/horarios")
public class DehorarioController {

    private final DehorarioService dehorarioService;
    private final SesionService sesionService;

    public DehorarioController(DehorarioService dehorarioService, SesionService sesionService) {
        this.dehorarioService = dehorarioService;
        this.sesionService = sesionService;
    }

    @GetMapping
    public ResponseEntity<List<Dehorario>> listar() {
        return ResponseEntity.ok(dehorarioService.listar());
    }

    @GetMapping("/profesional/{id}")
    public ResponseEntity<List<Dehorario>> listarPorProfesional(@PathVariable Long id) {
        return ResponseEntity.ok(dehorarioService.listarPorProfesional(id));
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Dehorario dehorario, HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Acceso denegado"));
        }

        Dehorario nuevo = dehorarioService.guardar(dehorario);

        if (nuevo == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Datos inválidos"));
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Dehorario dehorario, HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Acceso denegado"));
        }

        Dehorario actualizado = dehorarioService.actualizar(id, dehorario);

        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Horario no encontrado"));
        }

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id, HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        Dehorario eliminado = dehorarioService.eliminar(id);

        if (eliminado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(Map.of("mensaje", "Eliminado"));
    }
}