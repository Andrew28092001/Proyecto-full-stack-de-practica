# 🚀 Sistema de Gestión de Usuarios

Aplicación Full Stack desarrollada con Angular 17 y Spring Boot 3.2 para gestión básica de usuarios con autenticación JWT.

## 📋 Descripción

Sistema web que permite:
- ✅ Registro de nuevos usuarios
- ✅ Inicio de sesión seguro con JWT
- ✅ Visualización de perfil de usuario
- ✅ Encriptación de contraseñas con BCrypt
- ✅ Protección de rutas y endpoints

## 🛠️ Tecnologías Utilizadas

### Backend y Herramientas
* **Java JDK 21.0.10:** El lenguaje base y entorno de ejecución del servidor.
* **Spring Boot 3.2.2:** Framework para la creación de la aplicación web empresarial.
* **Apache Maven 3.9.12:** Gestor de dependencias y construcción del proyecto.
* **Git 2.52.0:** Sistema de control de versiones.
* **MySQL 8.0:** Base de datos relacional.
* **Spring Security + JWT:** Seguridad y autenticación basada en tokens.

### Frontend
**Angular 17:** Framework para la interfaz de usuario.
* **TypeScript:** Lenguaje principal del cliente.
* **Reactive Forms:** Manejo robusto de formularios.

## 📁 Estructura del Proyecto
proyecto-fullstack/
├── backend/                      # Spring Boot
│   ├── src/main/java/com/gestionusuarios/backend/
│   │   ├── config/              # Configuración de seguridad
│   │   ├── controller/          # Endpoints REST
│   │   ├── dto/                 # Data Transfer Objects
│   │   ├── entity/              # Entidades JPA
│   │   ├── repository/          # Repositorios
│   │   ├── security/            # JWT y filtros
│   │   └── service/             # Lógica de negocio
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
└── frontend/                     # Angular
├── src/app/
│   ├── components/          # Componentes UI
│   │   ├── login/
│   │   ├── registro/
│   │   └── perfil/
│   ├── services/            # Servicios HTTP
│   │   ├── auth.service.ts
│   │   ├── usuario.service.ts
│   │   └── auth.interceptor.ts
│   ├── guards/              # Protección de rutas
│   │   └── auth.guard.ts
│   ├── models/              # Interfaces TypeScript
│   │   └── usuario.model.ts
│   ├── app.routes.ts        # Configuración de rutas
│   └── app.config.ts        # Configuración de providers
└── package.json

## 🚀 Instalación y Ejecución

### Prerrequisitos

- **Java JDK 17+** ([Descargar](https://www.oracle.com/java/technologies/downloads/))
- **Maven 3.6+** ([Descargar](https://maven.apache.org/download.cgi))
- **Node.js 18+** ([Descargar](https://nodejs.org/))
- **Angular CLI 17** (`npm install -g @angular/cli@17`)
- **MySQL 8.0** (XAMPP o instalación standalone)
- **Git** ([Descargar](https://git-scm.com/))

### 1. Clonar Repositorio
```bash
git clone [URL_DEL_REPOSITORIO]
cd proyecto-fullstack
```

### 2. Configurar Base de Datos

1. Iniciar XAMPP y activar MySQL
2. Abrir phpMyAdmin: http://localhost/phpmyadmin
3. Ejecutar el script SQL:
```sql
CREATE DATABASE IF NOT EXISTS gestion_usuarios;
USE gestion_usuarios;

CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE INDEX idx_email ON usuarios(email);
```

### 3. Ejecutar Backend
```bash
cd backend

# Compilar e instalar dependencias
mvn clean install

# Ejecutar aplicación
mvn spring-boot:run
```

El backend estará disponible en: **http://localhost:8080**

### 4. Ejecutar Frontend
```bash
cd frontend

# Instalar dependencias (solo la primera vez)
npm install

# Ejecutar servidor de desarrollo
ng serve
```

El frontend estará disponible en: **http://localhost:4200**

## 🔌 API Endpoints

### Endpoints Públicos (sin autenticación)

#### Registrar Usuario
```http
POST http://localhost:8080/api/auth/registro
Content-Type: application/json

{
  "nombre": "Juan Pérez",
  "email": "juan@email.com",
  "password": "123456",
  "confirmarPassword": "123456"
}
```

**Respuesta (201 Created):**
```json
{
  "token": "eyJhbGci...",
  "tipo": "Bearer",
  "email": "juan@email.com",
  "nombre": "Juan Pérez"
}
```

#### Iniciar Sesión
```http
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "email": "juan@email.com",
  "password": "123456"
}
```

**Respuesta (200 OK):**
```json
{
  "token": "eyJhbGci...",
  "tipo": "Bearer",
  "email": "juan@email.com",
  "nombre": "Juan Pérez"
}
```

### Endpoints Protegidos (requieren token JWT)

#### Obtener Perfil
```http
GET http://localhost:8080/api/usuario/perfil
Authorization: Bearer eyJhbGci...
```

**Respuesta (200 OK):**
```json
{
  "id": 1,
  "nombre": "Juan Pérez",
  "email": "juan@email.com",
  "createdAt": "2026-01-21T10:30:00"
}
```

## 🎨 Características Implementadas

### Backend
- ✅ API RESTful con Spring Boot
- ✅ Autenticación JWT
- ✅ Encriptación de contraseñas con BCrypt
- ✅ Validaciones con Bean Validation
- ✅ Manejo de errores HTTP
- ✅ CORS configurado
- ✅ Arquitectura en capas (Controller, Service, Repository)
- ✅ Spring Data JPA para acceso a datos

### Frontend
- ✅ Formularios reactivos con validaciones
- ✅ Interceptor HTTP para agregar token automáticamente
- ✅ Guards para protección de rutas
- ✅ Manejo de estados (loading, error, success)
- ✅ Diseño responsive
- ✅ Animaciones CSS
- ✅ Mensajes de error claros

## 🧪 Pruebas

### Flujo de Prueba Completo

1. **Registrarse:**
   - Ir a http://localhost:4200
   - Clic en "Regístrate aquí"
   - Completar formulario
   - Verificar redirección a /perfil

2. **Ver Perfil:**
   - Verificar que se muestran los datos
   - Avatar con inicial del nombre

3. **Cerrar Sesión:**
   - Clic en "Cerrar Sesión"
   - Verificar redirección a /login

4. **Iniciar Sesión:**
   - Ingresar credenciales
   - Verificar acceso a /perfil

5. **Protección de Rutas:**
   - Cerrar sesión
   - Intentar acceder a http://localhost:4200/perfil
   - Verificar redirección automática a /login

## 🔒 Seguridad

- **Contraseñas:** Encriptadas con BCrypt (nunca almacenadas en texto plano)
- **JWT:** Tokens firmados con clave secreta
- **CORS:** Configurado para permitir solo orígenes específicos
- **CSRF:** Desactivado (se usa JWT en headers)
- **Stateless:** Sin sesiones en servidor
- **Validaciones:** Frontend y backend

## 📝 Notas Importantes

- El token JWT expira en **24 horas**
- Las credenciales de MySQL por defecto en XAMPP:
  - Usuario: `root`
  - Password: (vacío)
- En producción:
  - Cambiar `jwt.secret` a variable de entorno
  - Configurar SSL en MySQL
  - Usar passwords más fuertes
  - Implementar refresh tokens

## 👨‍💻 Autor

Andrés Molina

## 📄 Licencia

Proyecto desarrollado como prueba técnica.

---

**¿Problemas?** Verifica:
1. MySQL esté corriendo en XAMPP
2. Puertos 8080 y 4200 estén libres
3. Todas las dependencias instaladas
4. Variables de entorno (JAVA_HOME, MAVEN_HOME)