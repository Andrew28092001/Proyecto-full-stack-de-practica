-- ============================================
-- BASE DE DATOS: GESTIÓN DE USUARIOS
-- ============================================
-- Sistema: Gestión de usuarios con autenticación JWT
-- Autor: Andres Molina
-- Fecha: 2026-01-26
-- ============================================

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS gestion_usuarios
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

-- Usar la base de datos
USE gestion_usuarios;

-- ============================================
-- TABLA: USUARIOS
-- ============================================

CREATE TABLE IF NOT EXISTS usuarios (
    -- Clave primaria
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    
    -- Información del usuario
    nombre VARCHAR(100) NOT NULL COMMENT 'Nombre completo del usuario',
    email VARCHAR(100) NOT NULL UNIQUE COMMENT 'Email para autenticación (único)',
    password VARCHAR(255) NOT NULL COMMENT 'Contraseña encriptada con BCrypt',
    
    -- Auditoría
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha de registro',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Última actualización'
    
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Usuarios del sistema';

-- Índice para búsquedas rápidas por email
CREATE INDEX idx_email ON usuarios(email);

-- ============================================
-- DATOS DE PRUEBA (OPCIONAL)
-- ============================================

-- Usuario de prueba
-- Email: admin@test.com
-- Password: admin123
-- (password ya encriptado con BCrypt)
INSERT INTO usuarios (nombre, email, password) VALUES
('Administrador', 'admin@test.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');

-- ============================================
-- VERIFICACIÓN
-- ============================================

-- Ver estructura de la tabla
DESCRIBE usuarios;

-- Contar usuarios
SELECT COUNT(*) as total_usuarios FROM usuarios;

-- Ver todos los usuarios (sin password)
SELECT id, nombre, email, created_at, updated_at FROM usuarios;