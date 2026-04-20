package com.miproyectofinal.citaspeluqueria.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.miproyectofinal.citaspeluqueria.entities.Deprofesional;

@Repository
public interface DeprofesionalRepository extends JpaRepository<Deprofesional, Long> {
}