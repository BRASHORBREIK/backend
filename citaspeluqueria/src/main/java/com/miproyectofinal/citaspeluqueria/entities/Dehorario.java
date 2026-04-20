package com.miproyectofinal.citaspeluqueria.entities;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Dehorario")
public class Dehorario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "hora", nullable = false)
    private LocalTime hora;

    @Column(name = "disponible", nullable = false)
    private boolean disponible;

    @ManyToOne
    @JoinColumn(name = "profesional_id")
    private Deprofesional deprofesional;

    public Dehorario() {
    }

    public Dehorario(Long id, LocalDate fecha, LocalTime hora, boolean disponible) {
        this.id = id;
        this.fecha = fecha;
        this.hora = hora;
        this.disponible = disponible;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public Deprofesional getDeprofesional() {
        return deprofesional;
    }

    public void setDeprofesional(Deprofesional deprofesional) {
        this.deprofesional = deprofesional;
    }
}
