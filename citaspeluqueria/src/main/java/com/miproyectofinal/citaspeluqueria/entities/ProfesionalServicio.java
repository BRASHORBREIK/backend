package com.miproyectofinal.citaspeluqueria.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "profesional_servicio", uniqueConstraints = @UniqueConstraint(columnNames = { "profesional_id","servicio_id" }))
public class ProfesionalServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "activo", nullable = false)
    private Boolean activo;

    @Column(name = "observacion", nullable = false)
    private String observacion;

    @ManyToOne
    @JoinColumn(name = "profesional_id", nullable = false)
    private Deprofesional deprofesional;

    @ManyToOne
    @JoinColumn(name = "servicio_id", nullable = false)
    private Deservicio deservicio;

    public ProfesionalServicio() {
    }

    public ProfesionalServicio(Boolean activo, String observacion, Deprofesional deprofesional, Deservicio deservicio) {
        this.activo = activo;
        this.observacion = observacion;
        this.deprofesional = deprofesional;
        this.deservicio = deservicio;
    }

    public Long getId() {
        return id;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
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