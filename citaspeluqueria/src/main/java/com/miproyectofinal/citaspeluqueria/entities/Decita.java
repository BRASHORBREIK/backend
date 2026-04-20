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
@Table(name = "Decita")
public class Decita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "hora")
    private LocalTime hora;

    @Column(name = "observacion")
    private String observacion;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Deusuario deusuario;

    @ManyToOne
    @JoinColumn(name = "profesional_id")
    private Deprofesional deprofesional;

    @ManyToOne
    @JoinColumn(name = "servicio_id")
    private Deservicio deservicio;

    public Decita() {
    }

    public Decita(Long id, LocalDate fecha, LocalTime hora, String observacion, Deusuario deusuario, Deprofesional deprofesional, Deservicio deservicio) {
        this.id = id;
        this.fecha = fecha;
        this.hora = hora;
        this.observacion = observacion;
        this.deusuario = deusuario;
        this.deprofesional = deprofesional;
        this.deservicio = deservicio;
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

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Deusuario getDeusuario() {
        return deusuario;
    }

    public void setDeusuario(Deusuario deusuario) {
        this.deusuario = deusuario;
    }

    public Deprofesional getDeprofesional() {
        return deprofesional;
    }

    public void setDeprofesional(Deprofesional deprofesional) {
        this.deprofesional = deprofesional;
    }

    public Deservicio getDeservicio() {
        return deservicio;
    }

    public void setDeservicio(Deservicio deservicio) {
        this.deservicio = deservicio;
    }
}