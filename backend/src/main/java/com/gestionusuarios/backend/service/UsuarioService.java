package com.gestionusuarios.backend.service;

import com.gestionusuarios.backend.dto.RegistroRequest;
import com.gestionusuarios.backend.dto.LoginRequest;
import com.gestionusuarios.backend.dto.AuthResponse;
import com.gestionusuarios.backend.dto.UsuarioResponse;
import com.gestionusuarios.backend.entity.Usuario;
import com.gestionusuarios.backend.repository.UsuarioRepository;
import com.gestionusuarios.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private UserDetailsService userDetailsService;
    
    /**
     * Registra un nuevo usuario
     * @param request Datos del registro
     * @return Respuesta con token JWT
     */
    public AuthResponse registrarUsuario(RegistroRequest request) {
        
        // 1. Validar que las contraseñas coincidan
        if (!request.getPassword().equals(request.getConfirmarPassword())) {
            throw new RuntimeException("Las contraseñas no coinciden");
        }
        
        // 2. Verificar que el email no esté registrado
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        
        // 3. Crear nuevo usuario
        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        
        // 4. Encriptar contraseña con BCrypt
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        
        // 5. Guardar en base de datos
        usuarioRepository.save(usuario);
        
        // 6. Generar token JWT
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtUtil.generateToken(userDetails);
        
        // 7. Devolver respuesta con token
        return new AuthResponse(token, usuario.getEmail(), usuario.getNombre());
    }
    
    /**
     * Inicia sesión de un usuario
     * @param request Credenciales de login
     * @return Respuesta con token JWT
     */
    public AuthResponse loginUsuario(LoginRequest request) {
        
        // 1. Autenticar con Spring Security
        // Esto valida automáticamente email y password
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
            )
        );
        
        // 2. Si la autenticación fue exitosa, buscar usuario
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        // 3. Generar token JWT
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtUtil.generateToken(userDetails);
        
        // 4. Devolver respuesta con token
        return new AuthResponse(token, usuario.getEmail(), usuario.getNombre());
    }
    
    /**
     * Obtiene el perfil del usuario autenticado
     * @param email Email del usuario
     * @return Datos del usuario
     */
    public UsuarioResponse obtenerPerfil(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        return new UsuarioResponse(
            usuario.getId(),
            usuario.getNombre(),
            usuario.getEmail(),
            usuario.getCreatedAt()
        );
    }
}
