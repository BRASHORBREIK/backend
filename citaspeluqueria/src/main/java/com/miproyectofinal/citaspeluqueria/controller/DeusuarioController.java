package com.miproyectofinal.citaspeluqueria.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.miproyectofinal.citaspeluqueria.entities.Deusuario;
import com.miproyectofinal.citaspeluqueria.services.DeusuarioService;
import com.miproyectofinal.citaspeluqueria.services.SesionService;

import jakarta.servlet.http.HttpSession;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/apis/usuarios")
public class DeusuarioController {

    private final DeusuarioService deusuarioservice;
    private final SesionService sesionService;

    public DeusuarioController(DeusuarioService deusuarioservice, SesionService sesionService) {
        this.deusuarioservice = deusuarioservice;
        this.sesionService = sesionService;
    }

    @GetMapping
    public ResponseEntity<?> listar(HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        return ResponseEntity.ok(deusuarioservice.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id, HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        Deusuario u = deusuarioservice.obtenerPorId(id);

        if (u == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(u);
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Deusuario usuario) {

        Deusuario nuevo = deusuarioservice.guardar(usuario);

        if (nuevo == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Correo repetido"));
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Deusuario usuario, HttpSession session) {

        if (!sesionService.esAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        Deusuario actualizado = deusuarioservice.actualizar(id, usuario);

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

        Deusuario eliminado = deusuarioservice.eliminar(id);

        if (eliminado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(Map.of("mensaje", "Eliminado"));
    }
}