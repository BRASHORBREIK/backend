package com.miproyectofinal.citaspeluqueria.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Deprofesional")
public class Deprofesional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "especialidad")
    private String especialidad;

    @Column(name = "correo", nullable = false)
    private String correo;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "activo", nullable = false)
    private boolean activo;

    @OneToMany(mappedBy = "deprofesional")
    private List<Dehorario> dehorario;

    @OneToMany(mappedBy = "deprofesional")
    private List<Decita> decita;

    public Deprofesional() {
    }

    public Deprofesional(Long id, String nombre, String especialidad, String correo, String telefono, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.correo = correo;
        this.telefono = telefono;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public List<Dehorario> getDehorarios() {
        return dehorario;
    }

    public void setDehorarios(List<Dehorario> dehorario) {
        this.dehorario = dehorario;
    }

    public List<Decita> getDecitas() {
        return decita;
    }

    public void setDecitas(List<Decita> decita) {
        this.decita = decita;
    }

}
