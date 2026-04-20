package com.miproyectofinal.citaspeluqueria.repositories;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.miproyectofinal.citaspeluqueria.entities.Dehorario;

@Repository
public interface DehorarioRepository extends JpaRepository<Dehorario, Long> {

    List<Dehorario> findByDeprofesionalId(Long id);

    Dehorario findByDeprofesionalIdAndFechaAndHora(Long id, LocalDate fecha, LocalTime localTime);

}