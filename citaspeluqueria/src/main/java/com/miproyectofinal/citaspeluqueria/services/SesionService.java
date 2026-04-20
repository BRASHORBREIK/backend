package com.miproyectofinal.citaspeluqueria.services;

import org.springframework.stereotype.Service;

import com.miproyectofinal.citaspeluqueria.entities.UsuarioSesion;

import jakarta.servlet.http.HttpSession;

@Service
public class SesionService {

    public void guardarUsuario(HttpSession session, UsuarioSesion usuario) {
        session.setAttribute("usuario", usuario);
    }

    public UsuarioSesion obtenerUsuario(HttpSession session) {
        return (UsuarioSesion) session.getAttribute("usuario");
    }

    public boolean haysesion(HttpSession session) {
        return session.getAttribute("usuario") != null;
    }

    public boolean esAdmin(HttpSession session) {
        UsuarioSesion usuario = obtenerUsuario(session);

        if(usuario == null) {
            return false;
        }

        return usuario.getRol().equalsIgnoreCase("ADMIN");
    }

    public void cerrarSesion(HttpSession session) {
        session.invalidate();
    }
}
