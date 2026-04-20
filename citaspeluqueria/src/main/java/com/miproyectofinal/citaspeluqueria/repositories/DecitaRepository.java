package com.miproyectofinal.citaspeluqueria.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.miproyectofinal.citaspeluqueria.entities.Decita;

@Repository
public interface DecitaRepository extends JpaRepository<Decita, Long> {
    List<Decita> findByDeusuarioId(Long id);
}