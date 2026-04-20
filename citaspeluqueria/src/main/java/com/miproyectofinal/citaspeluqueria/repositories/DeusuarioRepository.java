package com.miproyectofinal.citaspeluqueria.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.miproyectofinal.citaspeluqueria.entities.Deusuario;

@Repository
public interface DeusuarioRepository extends JpaRepository<Deusuario, Long> {

    Deusuario findByCorreo(String correo);

    boolean existsByCorreo(String correo);
}