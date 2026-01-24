# 🎵 Discography API

Aplicación Spring Boot para gestionar un catálogo de álbumes musicales con validaciones, manejo global de excepciones y autenticación.

## 📋 Requisitos Previos

- **Java 17** o superior
- **Maven 3.6+**
- **PostgreSQL 12+** (para producción en Render)
- **Git**

## 🚀 Instrucciones de Ejecución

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

Crea un archivo `.env` en la raíz del proyecto (opcional para desarrollo local):

```properties
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/discography
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=tu_contraseña
```

### 4. Ejecutar la Aplicación

**Opción A: Desde Maven**
```bash
mvn spring-boot:run
```

**Opción B: Desde el JAR compilado**
```bash
java -jar target/discography-0.0.1-SNAPSHOT.jar
```

La aplicación estará disponible en: **http://localhost:8081**

## 📁 Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/example/discography/
│   │   ├── DiscographyApplication.java      # Clase principal
│   │   ├── config/
│   │   │   └── SecurityConfig.java          # Configuración de seguridad
│   │   ├── controller/
│   │   │   └── AlbumController.java         # Endpoints REST
│   │   ├── entity/
│   │   │   └── Album.java                   # Entidad JPA
│   │   ├── exception/
│   │   │   ├── ResourceNotFoundException.java
│   │   │   └── GlobalExceptionHandler.java  # Manejo global de excepciones
│   │   ├── repository/
│   │   │   └── AlbumRepository.java         # Acceso a datos
│   │   └── service/
│   │       └── AlbumService.java            # Lógica de negocio
│   └── resources/
│       └── application.properties           # Configuración de la app
└── test/
    └── java/.../DiscographyApplicationTests.java
```

## 🔐 Autenticación

La API está protegida con Spring Security. Credenciales por defecto:

```
Usuario: user
Contraseña: password
```

Para cambiar, edita `application.properties`:
```properties
spring.security.user.name=tu_usuario
spring.security.user.password=tu_contraseña
```

## 📡 Endpoints Disponibles

### GET - Listar todos los álbumes
```bash
curl -u user:password http://localhost:8081/api/albums
```

### GET - Obtener un álbum por ID
```bash
curl -u user:password http://localhost:8081/api/albums/1
```

### POST - Crear un nuevo álbum
```bash
curl -X POST http://localhost:8081/api/albums \
  -u user:password \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Folklore",
    "fechaLanzamiento": "2020-07-24",
    "genero": "Indie Folk",
    "imagenUrl": "https://example.com/folklore.jpg"
  }'
```

### PUT - Actualizar un álbum
```bash
curl -X PUT http://localhost:8081/api/albums/1 \
  -u user:password \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Folklore (Updated)",
    "fechaLanzamiento": "2020-07-24",
    "genero": "Indie Folk",
    "imagenUrl": "https://example.com/folklore.jpg"
  }'
```

### DELETE - Eliminar un álbum
```bash
curl -X DELETE http://localhost:8081/api/albums/1 \
  -u user:password
```

## ✅ Validaciones Implementadas

La entidad `Album` incluye las siguientes validaciones:

| Campo | Validación | Mensaje |
|-------|-----------|---------|
| `nombre` | @NotBlank, @Size(1-255) | "El nombre del álbum es obligatorio" |
| `fechaLanzamiento` | @NotNull, @PastOrPresent | "La fecha de lanzamiento es obligatoria" |
| `genero` | @NotBlank, @Size(1-100) | "El género es obligatorio" |
| `imagenUrl` | @NotBlank, @Size(max=1000) | "La URL de imagen es obligatoria" |

## 🚨 Códigos HTTP Retornados

| Código | Descripción |
|--------|------------|
| `200 OK` | Operación exitosa |
| `201 Created` | Recurso creado exitosamente |
| `204 No Content` | Recurso eliminado exitosamente |
| `400 Bad Request` | Error de validación |
| `404 Not Found` | Recurso no encontrado |
| `500 Internal Server Error` | Error del servidor |

## 🛡️ Manejo Global de Excepciones

La aplicación implementa un `@ControllerAdvice` que maneja:

- **ResourceNotFoundException**: Cuando no se encuentra un recurso (404)
- **MethodArgumentNotValidException**: Errores de validación (400)
- **Exception**: Excepciones genéricas (500)

Todas las respuestas incluyen: `timestamp`, `status`, `error` y `message`

**Ejemplo de respuesta de error:**
```json
{
  "timestamp": "2026-01-24T13:45:30.123",
  "status": 404,
  "error": "Recurso no encontrado",
  "message": "Álbum con ID 999 no encontrado"
}
```

## 🐳 Deployment en Render

1. Conectar repositorio GitHub a Render
2. Configurar variables de entorno en Render:
   - `SPRING_DATASOURCE_URL`
   - `SPRING_DATASOURCE_USERNAME`
   - `SPRING_DATASOURCE_PASSWORD`
3. El proyecto se deployará automáticamente en cada push a `main`

## 🔨 Compilar sin Tests

```bash
mvn clean install -DskipTests
```

## 📝 Tecnologías Utilizadas

- **Spring Boot 4.0.0** - Framework principal
- **Spring Data JPA** - Acceso a datos
- **Spring Security** - Autenticación y autorización
- **PostgreSQL** - Base de datos
- **Lombok** - Generación de código repetitivo
- **Jakarta Validation** - Validaciones

## 📞 Soporte

Para reportar problemas, abre un issue en el repositorio.

---

**Última actualización:** 24 de enero de 2026
