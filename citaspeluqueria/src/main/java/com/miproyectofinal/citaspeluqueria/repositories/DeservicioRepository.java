package com.miproyectofinal.citaspeluqueria.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.miproyectofinal.citaspeluqueria.entities.Deservicio;

@Repository
public interface DeservicioRepository extends JpaRepository<Deservicio, Long> {
}