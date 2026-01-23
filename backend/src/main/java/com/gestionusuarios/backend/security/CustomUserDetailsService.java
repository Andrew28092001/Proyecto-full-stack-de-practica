package com.gestionusuarios.backend.security;

import com.gestionusuarios.backend.entity.Usuario;
import com.gestionusuarios.backend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Buscar usuario por email en la base de datos
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                    "Usuario no encontrado con email: " + email
                ));
        
        // Convertir nuestro Usuario a un UserDetails de Spring Security
        // ArrayList vacío porque no manejamos roles en este proyecto básico
        return new User(
            usuario.getEmail(),
            usuario.getPassword(),
            new ArrayList<>()
        );
    }
}
