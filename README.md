# 🛒 API REST de Productos - Spring Boot

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-brightgreen)
![Java](https://img.shields.io/badge/Java-17-orange)
![Status](https://img.shields.io/badge/Status-Active-success)

## 📝 Descripción del Proyecto

API REST completa para la gestión de productos desarrollada con **Spring Boot 3.5.7**. El proyecto implementa operaciones CRUD (Create, Read, Update, Delete) con arquitectura en capas, validaciones de datos, manejo global de excepciones y documentación interactiva con Swagger/OpenAPI.

### Características principales:
- ✅ CRUD completo de productos
- ✅ Filtrado por categorías (5 disponibles)
- ✅ Validación de datos con Bean Validation
- ✅ Manejo centralizado de excepciones
- ✅ Documentación interactiva con Swagger UI
- ✅ Base de datos H2 en memoria
- ✅ DTOs para entrada y salida de datos
- ✅ Arquitectura en capas (Controller → Service → Repository)
- ✅ Patrón de diseño Repository

---

## ⚙️ Tecnologías Utilizadas

| Tecnología | Versión | Descripción |
|------------|---------|-------------|
| **Java** | 17 | Lenguaje de programación |
| **Spring Boot** | 3.5.7 | Framework principal |
| **Spring Data JPA** | 3.5.7 | Persistencia de datos |
| **Spring Validation** | 3.5.7 | Validación de datos |
| **Hibernate** | 6.6.33.Final | ORM (Object-Relational Mapping) |
| **H2 Database** | 2.3.232 | Base de datos en memoria |
| **Lombok** | 1.18.x | Reducción de código boilerplate |
| **Springdoc OpenAPI** | 2.7.0 | Documentación Swagger/OpenAPI 3 |
| **Maven** | 3.9+ | Gestión de dependencias |

### Dependencias principales:
```xml
<!-- Spring Boot Starters -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- Database -->
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
</dependency>

<!-- Documentation -->
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.7.0</version>
</dependency>
```

---

## 🚀 Instrucciones para Clonar y Ejecutar

### Prerrequisitos
- **JDK 17** o superior instalado
- **Maven 3.9+** (o usar el wrapper incluido)
- **Git** para clonar el repositorio
- Puerto **8080** disponible

### 1️⃣ Clonar el repositorio

```bash
git clone https://github.com/NachoBerridy/restapi-springboot-productos-api.git
cd restapi-springboot-productos-api
```

### 2️⃣ Compilar el proyecto

**Windows (PowerShell/CMD):**
```bash
.\mvnw.cmd clean compile
```

**Linux/Mac:**
```bash
./mvnw clean compile
```

### 3️⃣ Ejecutar la aplicación

**Windows:**
```bash
.\mvnw.cmd spring-boot:run
```

**Linux/Mac:**
```bash
./mvnw spring-boot:run
```

### 4️⃣ Verificar que esté funcionando

La aplicación se iniciará en `http://localhost:8080`

Verás un mensaje similar a:
```
Started ProductosApiApplication in 3.669 seconds
```

---

## 🌐 Endpoints de la API

### Tabla de Endpoints

| Método | Ruta | Descripción | Código de Estado |
|--------|------|-------------|------------------|
| **GET** | `/api/productos` | Listar todos los productos | 200 OK |
| **GET** | `/api/productos/{id}` | Obtener producto por ID | 200 OK / 404 Not Found |
| **GET** | `/api/productos/categoria/{categoria}` | Filtrar por categoría | 200 OK |
| **POST** | `/api/productos` | Crear nuevo producto | 201 Created / 400 Bad Request |
| **PUT** | `/api/productos/{id}` | Actualizar producto completo | 200 OK / 404 Not Found |
| **PATCH** | `/api/productos/{id}/stock` | Actualizar solo el stock | 200 OK / 404 Not Found |
| **DELETE** | `/api/productos/{id}` | Eliminar producto | 204 No Content / 404 Not Found |

### Categorías disponibles
- `ELECTRONICA`
- `ROPA`
- `ALIMENTOS`
- `HOGAR`
- `DEPORTES`

---

## 📋 Ejemplos de Uso

### 1. Crear un producto (POST)

**Request:**
```http
POST http://localhost:8080/api/productos
Content-Type: application/json

{
  "nombre": "Laptop HP",
  "descripcion": "Laptop 15 pulgadas con 8GB RAM",
  "precio": 850.50,
  "stock": 10,
  "categoria": "ELECTRONICA"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "nombre": "Laptop HP",
  "descripcion": "Laptop 15 pulgadas con 8GB RAM",
  "precio": 850.50,
  "stock": 10,
  "categoria": "ELECTRONICA"
}
```

### 2. Listar todos los productos (GET)

**Request:**
```http
GET http://localhost:8080/api/productos
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "nombre": "Laptop HP",
    "descripcion": "Laptop 15 pulgadas con 8GB RAM",
    "precio": 850.50,
    "stock": 10,
    "categoria": "ELECTRONICA"
  }
]
```

### 3. Obtener producto por ID (GET)

**Request:**
```http
GET http://localhost:8080/api/productos/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "nombre": "Laptop HP",
  "descripcion": "Laptop 15 pulgadas con 8GB RAM",
  "precio": 850.50,
  "stock": 10,
  "categoria": "ELECTRONICA"
}
```

### 4. Filtrar por categoría (GET)

**Request:**
```http
GET http://localhost:8080/api/productos/categoria/ELECTRONICA
```

### 5. Actualizar stock (PATCH)

**Request:**
```http
PATCH http://localhost:8080/api/productos/1/stock
Content-Type: application/json

{
  "stock": 25
}
```

### 6. Actualizar producto completo (PUT)

**Request:**
```http
PUT http://localhost:8080/api/productos/1
Content-Type: application/json

{
  "nombre": "Laptop HP Actualizada",
  "descripcion": "Laptop 15 pulgadas con 16GB RAM",
  "precio": 950.00,
  "stock": 15,
  "categoria": "ELECTRONICA"
}
```

### 7. Eliminar producto (DELETE)

**Request:**
```http
DELETE http://localhost:8080/api/productos/1
```

**Response:** `204 No Content`

---

## 🔴 Manejo de Errores

### Error 404 - Producto No Encontrado

**Request:**
```http
GET http://localhost:8080/api/productos/999
```

**Response (404 Not Found):**
```json
{
  "timestamp": "2025-11-09 18:30:00",
  "status": 404,
  "error": "Not Found",
  "mensaje": "Producto no encontrado con ID: 999",
  "path": "/api/productos/999"
}
```

### Error 400 - Validación de Datos

**Request con nombre muy corto:**
```http
POST http://localhost:8080/api/productos
Content-Type: application/json

{
  "nombre": "AB",
  "precio": 100.0,
  "stock": 10,
  "categoria": "ELECTRONICA"
}
```

**Response (400 Bad Request):**
```json
{
  "timestamp": "2025-11-09 18:30:00",
  "status": 400,
  "error": "Bad Request",
  "mensaje": "Errores de validación",
  "path": "/api/productos",
  "detalles": [
    "nombre: El nombre debe tener entre 3 y 100 caracteres"
  ]
}
```

### Validaciones implementadas:

| Campo | Validación |
|-------|------------|
| `nombre` | ✅ Obligatorio, no vacío, 3-100 caracteres |
| `descripcion` | ✅ Opcional, máximo 500 caracteres |
| `precio` | ✅ Obligatorio, mínimo 0.01 |
| `stock` | ✅ Obligatorio, mínimo 0 |
| `categoria` | ✅ Obligatorio, debe ser una categoría válida |

---

## 📸 Capturas de Pantalla

### 1. Swagger UI - POST Crear Producto (Request)
![POST Request](docs/screenshots/post-producto.png)
*Formulario de Swagger UI para crear un nuevo producto con todos los campos validados*

### 2. Swagger UI - POST Exitoso (Response 201 Created)
![POST Success Response](docs/screenshots/post-producto-response.png)
*Respuesta exitosa de creación de producto con código 201 Created, mostrando el producto creado con su ID generado*

### 3. Swagger UI - GET Todos los Productos (Response 200 OK)
![GET All Products](docs/screenshots/get-todos-productos.png)
*Listado completo de productos obtenido mediante GET /api/productos con código 200 OK*

### 4. Swagger UI - Error 404 (Producto No Encontrado)
![404 Error](docs/screenshots/get-error-404.png)
*Error 404 Not Found cuando se busca un producto que no existe, mostrando el formato de respuesta de error estructurado*

### 5. Swagger UI - Error 400 (Validación de Datos)
![400 Validation Error](docs/screenshots/post-error-400.png)
*Error 400 Bad Request mostrando los errores de validación cuando los datos no cumplen con las restricciones definidas*

### 6. Consola H2 - Datos Persistidos en la Base de Datos
![H2 Console](docs/screenshots/consola-h2.png)
*Base de datos H2 mostrando la tabla PRODUCTOS con los registros persistidos y su estructura*

---

## 🔗 Acceso a Herramientas

### Swagger UI (Documentación Interactiva)
```
🌐 URL: http://localhost:8080/swagger-ui.html
```

**Características:**
- 📖 Documentación completa de todos los endpoints
- 🧪 Función "Try it out" para probar la API directamente
- 📝 Visualización de esquemas de DTOs
- ✅ Validaciones y restricciones documentadas
- 🎨 Interfaz intuitiva y responsive

### OpenAPI Specification (JSON)
```
🌐 URL: http://localhost:8080/api-docs
```
Especificación OpenAPI 3.0 en formato JSON para importar en herramientas como Postman.

### Consola H2 Database
```
🌐 URL: http://localhost:8080/h2-console
```

**Credenciales de acceso:**
- **JDBC URL:** `jdbc:h2:mem:productosdb`
- **Usuario:** `sa`
- **Contraseña:** *(vacío)*

**Características:**
- 🗄️ Visualización de tablas y datos en tiempo real
- 📊 Ejecución de queries SQL personalizadas
- 🔍 Exploración del esquema de la base de datos

---

## 📁 Estructura del Proyecto

```
productos-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/utn/productos_api/
│   │   │       ├── ProductosApiApplication.java      # Clase principal
│   │   │       ├── config/
│   │   │       │   └── OpenApiConfig.java            # Configuración Swagger
│   │   │       ├── controller/
│   │   │       │   └── ProductoController.java       # Controlador REST
│   │   │       ├── dto/
│   │   │       │   ├── ProductoDTO.java              # DTO de entrada
│   │   │       │   ├── ProductoResponseDTO.java      # DTO de salida
│   │   │       │   └── ActualizarStockDTO.java       # DTO para stock
│   │   │       ├── exception/
│   │   │       │   ├── GlobalExceptionHandler.java   # Manejo global
│   │   │       │   ├── ErrorResponse.java            # Respuesta de error
│   │   │       │   ├── ProductoNotFoundException.java
│   │   │       │   └── StockInsuficienteException.java
│   │   │       ├── model/
│   │   │       │   ├── Producto.java                 # Entidad JPA
│   │   │       │   └── Categoria.java                # Enum de categorías
│   │   │       ├── repository/
│   │   │       │   └── ProductoRepository.java       # Repositorio JPA
│   │   │       └── service/
│   │   │           └── ProductoService.java          # Lógica de negocio
│   │   └── resources/
│   │       └── application.properties                # Configuración
│   └── test/
│       └── java/
│           └── com/utn/productos_api/
│               └── ProductosApiApplicationTests.java
├── api-tests.http                                     # Tests HTTP
├── pom.xml                                           # Dependencias Maven
├── mvnw.cmd                                          # Maven Wrapper (Windows)
├── mvnw                                              # Maven Wrapper (Linux/Mac)
└── README.md                                         # Este archivo
```

---

## 🏗️ Arquitectura del Proyecto

El proyecto sigue una **arquitectura en capas** (Layered Architecture):

```
┌─────────────────────────────────────────┐
│         Controller Layer                │  ← Maneja peticiones HTTP
│     (ProductoController.java)           │
└──────────────┬──────────────────────────┘
               │
               ↓
┌─────────────────────────────────────────┐
│          Service Layer                  │  ← Lógica de negocio
│      (ProductoService.java)             │
└──────────────┬──────────────────────────┘
               │
               ↓
┌─────────────────────────────────────────┐
│        Repository Layer                 │  ← Acceso a datos
│    (ProductoRepository.java)            │
└──────────────┬──────────────────────────┘
               │
               ↓
┌─────────────────────────────────────────┐
│          Database (H2)                  │  ← Persistencia
│         (productosdb)                   │
└─────────────────────────────────────────┘
```

### Patrones de Diseño Implementados:
- **Repository Pattern**: Abstracción del acceso a datos
- **DTO Pattern**: Separación entre entidades y objetos de transferencia
- **Service Layer Pattern**: Encapsulación de la lógica de negocio
- **Exception Handler Pattern**: Manejo centralizado de errores
- **Builder Pattern**: Construcción de objetos complejos (con Lombok)

---

## 🧪 Pruebas con archivo HTTP

El proyecto incluye un archivo `api-tests.http` con **20+ ejemplos** de peticiones HTTP para probar todos los endpoints.

**Para usar el archivo:**
1. Abre `api-tests.http` en VS Code con la extensión **REST Client**
2. Haz clic en "Send Request" sobre cada petición
3. Verás las respuestas directamente en VS Code

**Categorías de pruebas incluidas:**
- ✅ CRUD completo (Create, Read, Update, Delete)
- ✅ Filtrado por categorías
- ✅ Actualización parcial (PATCH)
- ✅ Validaciones de datos
- ✅ Manejo de errores

---

## 📚 Conceptos Aplicados

### 1. **Spring Boot & Spring Framework**
- Inversión de Control (IoC)
- Inyección de Dependencias
- Anotaciones (@RestController, @Service, @Repository)
- Auto-configuración

### 2. **JPA & Hibernate**
- Mapeo objeto-relacional (ORM)
- Anotaciones JPA (@Entity, @Id, @GeneratedValue)
- Relaciones y tipos de datos
- Gestión automática de transacciones

### 3. **API REST**
- Métodos HTTP (GET, POST, PUT, PATCH, DELETE)
- Códigos de estado HTTP apropiados
- Buenas prácticas RESTful
- Versionado de APIs

### 4. **Validación de Datos**
- Bean Validation (Jakarta Validation)
- Validaciones declarativas (@NotNull, @Size, @Min, etc.)
- Mensajes de error personalizados

### 5. **Manejo de Excepciones**
- @RestControllerAdvice para manejo global
- Excepciones personalizadas
- Respuestas de error estructuradas

### 6. **Documentación de APIs**
- OpenAPI 3.0 Specification
- Swagger UI
- Anotaciones de Springdoc (@Operation, @Schema, etc.)

---

## 💭 Conclusiones Personales

### Lo Aprendido

Durante el desarrollo de este proyecto, he profundizado mis conocimientos en:

1. **Arquitectura de Microservicios**: Comprendí la importancia de separar la aplicación en capas bien definidas (Controller, Service, Repository), lo que facilita el mantenimiento y la escalabilidad del código.

2. **Spring Boot**: Descubrí el poder de la auto-configuración de Spring Boot y cómo reduce significativamente el código boilerplate. La magia de las anotaciones como `@RestController`, `@Service` y `@Repository` simplifica enormemente el desarrollo.

3. **JPA & Hibernate**: Aprendí cómo el ORM abstrae las operaciones de base de datos, permitiendo trabajar con objetos Java en lugar de SQL directo. El uso de `@Entity` y las relaciones entre entidades es fundamental.

4. **Validaciones**: Implementar Bean Validation me enseñó la importancia de validar datos en el servidor, no solo en el frontend. Las anotaciones como `@NotNull`, `@Size` y `@Min` hacen que el código sea más limpio y declarativo.

5. **Manejo de Errores**: El uso de `@RestControllerAdvice` para centralizar el manejo de excepciones es una práctica profesional que mejora la consistencia de las respuestas de error en toda la API.

6. **DTOs (Data Transfer Objects)**: Entendí por qué es importante separar las entidades de base de datos de los objetos que se exponen en la API. Los DTOs protegen la estructura interna y permiten tener diferentes representaciones de los datos.

7. **Documentación con Swagger**: La documentación interactiva con Swagger UI no solo facilita el desarrollo y testing, sino que también mejora la comunicación con otros desarrolladores y clientes.

8. **Buenas Prácticas REST**: Aprendí a usar correctamente los métodos HTTP (GET, POST, PUT, PATCH, DELETE) y los códigos de estado apropiados (200, 201, 204, 400, 404, 500).

### Desafíos Encontrados

- **Compatibilidad de versiones**: Inicialmente tuve problemas con la versión de Springdoc OpenAPI. Aprendí la importancia de verificar la compatibilidad entre dependencias.
- **Lombok**: Aunque reduce el código, requiere configuración en el IDE y puede causar confusión al principio.
- **H2 en memoria**: Es excelente para desarrollo, pero los datos se pierden al reiniciar. Para producción se necesitaría una base de datos persistente.

### Aplicaciones Futuras

Este proyecto me ha dado las bases para:
- Desarrollar APIs REST más complejas con relaciones entre entidades
- Implementar seguridad con Spring Security (JWT, OAuth2)
- Agregar pruebas unitarias y de integración con JUnit y Mockito
- Migrar a bases de datos relacionales como MySQL o PostgreSQL
- Implementar paginación y ordenamiento en las consultas
- Agregar caché con Spring Cache
- Crear una arquitectura de microservicios más compleja

### Reflexión Final

Este proyecto representa un punto de partida sólido en el desarrollo de APIs REST profesionales. La combinación de Spring Boot, JPA, validaciones y documentación automática crea un ecosistema robusto y mantenible. Lo más valioso ha sido entender no solo "cómo" hacer las cosas, sino "por qué" se hacen de cierta manera, aplicando patrones y mejores prácticas de la industria.

---

## 👤 Autor

**Ignacio Berridy**  
📋 **Legajo:** 50714  
🔗 **GitHub:** [@NachoBerridy](https://github.com/NachoBerridy)




