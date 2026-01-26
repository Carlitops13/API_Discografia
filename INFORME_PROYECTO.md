# 📋 INFORME DEL PROYECTO - DISCOGRAPHY API

**Fecha:** 25 de enero de 2026  
**Proyecto:** Discography API - Gestor de Catálogo de Álbumes Musicales

---

## 1. RESUMEN EJECUTIVO

**Discography API** es una aplicación Spring Boot diseñada para gestionar un catálogo completo de álbumes musicales. Proporciona una API REST segura con autenticación integrada, validación de datos robusta y manejo global de excepciones.

La aplicación está optimizada para producción y puede ser desplegada en plataformas como Render con una base de datos PostgreSQL.

---

## 2. OBJETIVOS DEL PROYECTO

- ✅ Crear una API REST para gestionar álbumes musicales
- ✅ Implementar autenticación y seguridad con Spring Security
- ✅ Validar datos de entrada de manera robusta
- ✅ Manejar excepciones de forma centralizada
- ✅ Usar arquitectura de capas (Controller → Service → Repository)
- ✅ Preparar la aplicación para despliegue en producción (Docker)

---

## 3. TECNOLOGÍAS UTILIZADAS

### Plataforma y Framework
- **Java 17** - Lenguaje de programación
- **Spring Boot 4.0.0** - Framework principal
- **Maven 3.6+** - Gestor de dependencias y construcción

### Base de Datos
- **PostgreSQL 12+** - Base de datos relacional
- **Spring Data JPA** - ORM para acceso a datos
- **Hibernate** - Implementación de JPA

### Seguridad
- **Spring Security** - Autenticación y autorización
- **Spring Security Test** - Testing de seguridad

### Validación y Utilidades
- **Jakarta Validation** - Validación de datos
- **Lombok** - Reducción de código repetitivo (getters, setters, etc.)

### Testing
- **Spring Boot Test** - Framework de testing
- **JUnit 5** - Testing unitario

### Despliegue
- **Docker** - Containerización de la aplicación
- **Docker Compose** - Orquestación de contenedores

---

## 4. ARQUITECTURA DEL PROYECTO

### 4.1 Estructura de Capas

```
┌─────────────────────────────────────────┐
│         API REST (HTTP Requests)        │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│    AlbumController (@RestController)    │ ← CAPA DE PRESENTACIÓN
│         /api/albums endpoints           │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│    AlbumService (@Service)              │ ← CAPA DE NEGOCIO
│     Lógica de aplicación                │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│   AlbumRepository (Spring Data JPA)     │ ← CAPA DE DATOS
│     Acceso a la base de datos           │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│      PostgreSQL Database (albums)       │ ← BASE DE DATOS
└─────────────────────────────────────────┘
```

### 4.2 Componentes Principales

```
src/main/java/com/example/discography/
├── DiscographyApplication.java           → Punto de entrada de la aplicación
├── config/
│   └── SecurityConfig.java               → Configuración de Spring Security
├── controller/
│   └── AlbumController.java              → Endpoints REST
├── entity/
│   └── Album.java                        → Modelo de datos (Entidad JPA)
├── exception/
│   ├── ResourceNotFoundException.java    → Excepción personalizada
│   └── GlobalExceptionHandler.java       → Manejo centralizado de errores
├── repository/
│   └── AlbumRepository.java              → Acceso a datos (CRUD)
└── service/
    └── AlbumService.java                 → Lógica de negocio
```

---

## 5. ENTIDAD PRINCIPAL - ALBUM

### Atributos

| Atributo | Tipo | Restricciones | Descripción |
|----------|------|---------------|-------------|
| `id` | `Long` | PK, Auto-generado | Identificador único |
| `nombre` | `String` | No vacío (1-255 chars) | Nombre del álbum |
| `fechaLanzamiento` | `LocalDate` | Obligatorio, No futuro | Fecha de lanzamiento |
| `genero` | `String` | No vacío (1-100 chars) | Género musical |
| `imagenUrl` | `String` | Hasta 1000 chars | URL de portada |

### Validaciones Implementadas

- ✅ `@NotBlank` - Campos requeridos
- ✅ `@NotNull` - Valores obligatorios
- ✅ `@Size` - Límite de longitud
- ✅ `@PastOrPresent` - Fecha no futura

---

## 6. ENDPOINTS DE LA API

### Base URL
```
http://localhost:8081/api/albums
```

### Operaciones CRUD

#### 1. **GET /api/albums** - Listar todos los álbumes
```bash
curl -u user:password http://localhost:8081/api/albums
```
**Respuesta:** HTTP 200 OK
```json
[
  {
    "id": 1,
    "nombre": "Taylor Swift",
    "fechaLanzamiento": "2006-10-24",
    "genero": "Country Pop",
    "imagenUrl": "https://example.com/taylor.jpg"
  }
]
```

#### 2. **POST /api/albums** - Crear nuevo álbum
```bash
curl -X POST -u user:password \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "1989",
    "fechaLanzamiento": "2014-10-27",
    "genero": "Pop",
    "imagenUrl": "https://example.com/1989.jpg"
  }' \
  http://localhost:8081/api/albums
```
**Respuesta:** HTTP 201 CREATED

#### 3. **GET /api/albums/{id}** - Obtener álbum por ID
```bash
curl -u user:password http://localhost:8081/api/albums/1
```
**Respuesta:** HTTP 200 OK

#### 4. **PUT /api/albums/{id}** - Actualizar álbum
```bash
curl -X PUT -u user:password \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Folklore",
    "fechaLanzamiento": "2020-07-24",
    "genero": "Alternative",
    "imagenUrl": "https://example.com/folklore.jpg"
  }' \
  http://localhost:8081/api/albums/1
```
**Respuesta:** HTTP 200 OK

#### 5. **DELETE /api/albums/{id}** - Eliminar álbum
```bash
curl -X DELETE -u user:password http://localhost:8081/api/albums/1
```
**Respuesta:** HTTP 204 NO CONTENT

---

## 7. AUTENTICACIÓN Y SEGURIDAD

### Credenciales Por Defecto
```
Usuario: user
Contraseña: password
```

### Configuración de Seguridad

- **Autenticación HTTP Basic:** Integrada con Spring Security
- **Todas las rutas protegidas:** Requieren autenticación
- **Contraseñas almacenadas:** Encriptadas (bcrypt)

### Cambiar Credenciales

Editar `application.properties`:
```properties
spring.security.user.name=tu_usuario
spring.security.user.password=tu_contraseña
```

---

## 8. MANEJO DE EXCEPCIONES

### Tipos de Excepciones Manejadas

| Excepción | Código HTTP | Descripción |
|-----------|------------|-------------|
| `ResourceNotFoundException` | 404 | Recurso no encontrado |
| `MethodArgumentNotValidException` | 400 | Validación de entrada fallida |
| `HttpRequestMethodNotSupportedException` | 405 | Método HTTP no soportado |
| Excepciones genéricas | 500 | Error interno del servidor |

### Respuesta de Error Estándar
```json
{
  "timestamp": "2026-01-25T10:30:00",
  "status": 404,
  "message": "Álbum con ID 999 no encontrado",
  "path": "/api/albums/999"
}
```

---

## 9. CONFIGURACIÓN DE LA APLICACIÓN

### Application.properties

```properties
spring.application.name=swiftie-api
server.port=8081

# Base de datos PostgreSQL
spring.datasource.url=${SPRING_DATASOURCE_URL}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# Spring Security
spring.security.user.name=user
spring.security.user.password=password
```

### Variables de Entorno

```bash
# Archivo .env (opcional)
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/discography
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=tu_contraseña
```

---

## 10. REQUISITOS DEL SISTEMA

### Requisitos Mínimos
- **Java 17** o superior
- **Maven 3.6+**
- **PostgreSQL 12+**
- **Git**
- **4 GB de RAM**

### Requisitos para Desarrollo
- IDE: Eclipse, IntelliJ IDEA o VS Code
- Postman o cURL (para testing de API)
- Docker Desktop (opcional, para desarrollo en contenedores)

---

## 11. INSTRUCCIONES DE INSTALACIÓN

### 1. Clonar el Repositorio
```bash
git clone <tu-repositorio>
cd discography
```

### 2. Instalar Dependencias
```bash
mvn clean install -DskipTests
```

### 3. Configurar Variables de Entorno
```bash
# Linux/macOS
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/discography
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=tu_contraseña

# Windows (PowerShell)
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/discography"
$env:SPRING_DATASOURCE_USERNAME="postgres"
$env:SPRING_DATASOURCE_PASSWORD="tu_contraseña"
```

### 4. Ejecutar la Aplicación

**Opción A: Desde Maven**
```bash
mvn spring-boot:run
```

**Opción B: Desde JAR compilado**
```bash
java -jar target/discography-0.0.1-SNAPSHOT.jar
```

**Verificar que está corriendo:**
```bash
curl -u user:password http://localhost:8081/api/albums
```

---

## 12. INSTRUCCIONES DE DESPLIEGUE

### Despliegue con Docker

#### 1. Construir imagen Docker
```bash
docker build -t discography:latest .
```

#### 2. Ejecutar con Docker Compose
```bash
docker-compose -f src/docker-compose.yml up -d
```

#### 3. Acceder a la aplicación
```
http://localhost:8081
```

### Despliegue en Render

1. Conectar repositorio GitHub a Render
2. Crear nueva Web Service
3. Configurar variables de entorno:
   - `SPRING_DATASOURCE_URL` = PostgreSQL URL de Render
   - `SPRING_DATASOURCE_USERNAME` = Usuario
   - `SPRING_DATASOURCE_PASSWORD` = Contraseña
4. Deploy automático

---

## 13. FLUJO DE EJECUCIÓN

### Ejemplo: Crear un Nuevo Álbum

```
┌─────────────────────────────────────────────────────────────┐
│ 1. Cliente envía solicitud POST /api/albums                 │
│    Headers: Authorization: Basic user:password              │
│    Body: { nombre, fechaLanzamiento, genero, imagenUrl }    │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│ 2. Spring Security valida credenciales                      │
│    ✓ OK → Continúa                                          │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│ 3. AlbumController.crearAlbum() recibe la solicitud        │
│    @Valid activa validaciones de Jakarta                    │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│ 4. Validación de datos                                      │
│    ✓ nombre no vacío                                        │
│    ✓ fechaLanzamiento no futura                             │
│    ✓ genero válido                                          │
│    ✓ imagenUrl con longitud válida                          │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│ 5. AlbumService.guardarAlbum() procesa la lógica           │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│ 6. AlbumRepository.save() guarda en BD                      │
│    INSERT INTO albums (nombre, ...) VALUES (...)           │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│ 7. Retorna respuesta HTTP 201 CREATED                       │
│    Body: Objeto álbum guardado con ID generado              │
└─────────────────────────────────────────────────────────────┘
```

---

## 14. TESTING

### Ejecutar Pruebas Unitarias
```bash
mvn test
```

### Clase de Test
- **DiscographyApplicationTests.java** - Tests de integración básicos

### Herramientas de Testing Recomendadas
- **Postman** - API testing interactivo
- **REST Client (VS Code)** - Testing desde el editor
- **cURL** - Línea de comandos

---

## 15. MONITOREO Y LOGS

### Logs de Aplicación
```bash
# Ver logs en tiempo real
tail -f logs/application.log

# Con Docker
docker logs -f <nombre-contenedor>
```

### Niveles de Log
```properties
# En application.properties
logging.level.root=INFO
logging.level.com.example.discography=DEBUG
logging.level.org.springframework.security=DEBUG
```

---

## 16. DEPENDENCIAS PRINCIPALES

| Dependencia | Versión | Propósito |
|-------------|---------|----------|
| spring-boot-starter-web | 4.0.0 | API REST |
| spring-boot-starter-data-jpa | 4.0.0 | Acceso a datos |
| spring-boot-starter-security | 4.0.0 | Autenticación |
| spring-boot-starter-validation | 4.0.0 | Validación |
| postgresql | (runtime) | Driver BD |
| lombok | - | Reduce boilerplate |

---

## 17. GUÍA DE TROUBLESHOOTING

### Problema: "Connection refused" con PostgreSQL
**Solución:**
```bash
# Verificar si PostgreSQL está corriendo
sudo systemctl status postgresql

# Iniciar PostgreSQL
sudo systemctl start postgresql

# O con Docker
docker run -d -p 5432:5432 -e POSTGRES_PASSWORD=postgres postgres
```

### Problema: "401 Unauthorized"
**Solución:**
- Verificar credenciales (user/password)
- Incluir header Authorization en solicitudes

### Problema: "Validation failed" en POST
**Solución:**
- Verificar que todos los campos requeridos estén presentes
- Validar formatos: fechas (yyyy-MM-dd), URLs válidas

### Problema: Puerto 8081 ya está en uso
**Solución:**
```bash
# Cambiar puerto en application.properties
server.port=8082
```

---

## 18. MEJORAS FUTURAS

- 📌 Autenticación JWT
- 📌 Paginación de resultados
- 📌 Búsqueda avanzada y filtros
- 📌 Integración con servicios de música (Spotify API)
- 📌 Documentación Swagger/OpenAPI
- 📌 Cache con Redis
- 📌 Métricas con Spring Boot Actuator
- 📌 Testing de integración completo

---

## 19. REFERENCIAS Y RECURSOS

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Guide](https://spring.io/guides/gs/securing-web/)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [Jakarta Validation](https://jakarta.ee/specifications/bean-validation/)

---

## 20. INFORMACIÓN DE CONTACTO Y SOPORTE

| Aspecto | Información |
|--------|-------------|
| Versión Actual | 0.0.1-SNAPSHOT |
| Puerto por Defecto | 8081 |
| Base de Datos | PostgreSQL |
| Autor/Equipo | [Tu nombre o equipo] |
| Última Actualización | 25 de enero de 2026 |

---

**Documento generado:** 25 de enero de 2026  
**Estado:** Completo ✓

