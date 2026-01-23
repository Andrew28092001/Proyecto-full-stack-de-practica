package com.gestionusuarios.backend.controller;

import com.gestionusuarios.backend.dto.UsuarioResponse;
import com.gestionusuarios.backend.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuario")
@CrossOrigin(origins = "http://localhost:4200")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    /**
     * Endpoint protegido - requiere token JWT
     * GET http://localhost:8080/api/usuario/perfil
     * Header: Authorization: Bearer TOKEN
     */
    @GetMapping("/perfil")
    public ResponseEntity<UsuarioResponse> obtenerPerfil(Authentication authentication) {
        // El email viene del token JWT decodificado
        String email = authentication.getName();
        UsuarioResponse usuario = usuarioService.obtenerPerfil(email);
        return ResponseEntity.ok(usuario);
    }
}