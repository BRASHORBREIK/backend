package com.miproyectofinal.citaspeluqueria.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.miproyectofinal.citaspeluqueria.entities.ProfesionalServicio;

@Repository
public interface ProfesionalServicioRepository extends JpaRepository<ProfesionalServicio, Long> {

    List<ProfesionalServicio> findByDeprofesionalId(Long profesionalId);

    boolean existsByDeprofesionalIdAndDeservicioId(Long profesionalId, Long servicioId);
}