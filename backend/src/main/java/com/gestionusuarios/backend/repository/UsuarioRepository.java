package com.gestionusuarios.backend.repository;

import com.gestionusuarios.backend.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Spring Data JPA genera automáticamente la implementación
    Optional<Usuario> findByEmail(String email);
    
    // Verifica si existe un usuario con ese email
    boolean existsByEmail(String email);
}