# API REST - Productos

## Base URL
```
http://localhost:8080/api/productos
```

## Endpoints Disponibles

### 1. 📋 Listar todos los productos
**GET** `/api/productos`

```bash
curl -X GET http://localhost:8080/api/productos
```

**Respuesta:** `200 OK`
```json
[
  {
    "id": 1,
    "nombre": "Laptop HP",
    "descripcion": "Laptop 15 pulgadas",
    "precio": 850.50,
    "stock": 10,
    "categoria": "ELECTRONICA"
  }
]
```

---

### 2. 🔍 Obtener producto por ID
**GET** `/api/productos/{id}`

```bash
curl -X GET http://localhost:8080/api/productos/1
```

**Respuesta:** `200 OK`
```json
{
  "id": 1,
  "nombre": "Laptop HP",
  "descripcion": "Laptop 15 pulgadas",
  "precio": 850.50,
  "stock": 10,
  "categoria": "ELECTRONICA"
}
```

---

### 3. 🏷️ Filtrar por categoría
**GET** `/api/productos/categoria/{categoria}`

Categorías disponibles: `ELECTRONICA`, `ROPA`, `ALIMENTOS`, `HOGAR`, `DEPORTES`

```bash
curl -X GET http://localhost:8080/api/productos/categoria/ELECTRONICA
```

**Respuesta:** `200 OK`
```json
[
  {
    "id": 1,
    "nombre": "Laptop HP",
    "descripcion": "Laptop 15 pulgadas",
    "precio": 850.50,
    "stock": 10,
    "categoria": "ELECTRONICA"
  }
]
```

---

### 4. ➕ Crear producto
**POST** `/api/productos`

```bash
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop HP",
    "descripcion": "Laptop 15 pulgadas con 8GB RAM",
    "precio": 850.50,
    "stock": 10,
    "categoria": "ELECTRONICA"
  }'
```

**Respuesta:** `201 Created`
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

**Validaciones:**
- `nombre`: 3-100 caracteres, obligatorio, no vacío
- `descripcion`: máximo 500 caracteres, opcional
- `precio`: mínimo 0.01, obligatorio
- `stock`: mínimo 0, obligatorio
- `categoria`: obligatorio

---

### 5. ✏️ Actualizar producto completo
**PUT** `/api/productos/{id}`

```bash
curl -X PUT http://localhost:8080/api/productos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop HP Actualizada",
    "descripcion": "Laptop 15 pulgadas con 16GB RAM",
    "precio": 950.00,
    "stock": 15,
    "categoria": "ELECTRONICA"
  }'
```

**Respuesta:** `200 OK`
```json
{
  "id": 1,
  "nombre": "Laptop HP Actualizada",
  "descripcion": "Laptop 15 pulgadas con 16GB RAM",
  "precio": 950.00,
  "stock": 15,
  "categoria": "ELECTRONICA"
}
```

---

### 6. 📦 Actualizar solo stock
**PATCH** `/api/productos/{id}/stock`

```bash
curl -X PATCH http://localhost:8080/api/productos/1/stock \
  -H "Content-Type: application/json" \
  -d '{
    "stock": 25
  }'
```

**Respuesta:** `200 OK`
```json
{
  "id": 1,
  "nombre": "Laptop HP Actualizada",
  "descripcion": "Laptop 15 pulgadas con 16GB RAM",
  "precio": 950.00,
  "stock": 25,
  "categoria": "ELECTRONICA"
}
```

**Validación:**
- `stock`: mínimo 0, obligatorio

---

### 7. 🗑️ Eliminar producto
**DELETE** `/api/productos/{id}`

```bash
curl -X DELETE http://localhost:8080/api/productos/1
```

**Respuesta:** `204 No Content`

---

## Códigos de Estado HTTP

| Código | Significado | Uso |
|--------|-------------|-----|
| 200 | OK | Operación exitosa (GET, PUT, PATCH) |
| 201 | Created | Recurso creado exitosamente (POST) |
| 204 | No Content | Recurso eliminado exitosamente (DELETE) |
| 400 | Bad Request | Error de validación en los datos enviados |
| 404 | Not Found | Producto no encontrado |
| 500 | Internal Server Error | Error interno del servidor |

---

## Ejemplos de Productos para Crear

### Producto Electrónica
```json
{
  "nombre": "Mouse Logitech",
  "descripcion": "Mouse inalámbrico ergonómico",
  "precio": 25.99,
  "stock": 50,
  "categoria": "ELECTRONICA"
}
```

### Producto Ropa
```json
{
  "nombre": "Remera Nike",
  "descripcion": "Remera deportiva talle M",
  "precio": 35.00,
  "stock": 20,
  "categoria": "ROPA"
}
```

### Producto Alimentos
```json
{
  "nombre": "Cafe Premium",
  "descripcion": "Café colombiano 500g",
  "precio": 12.50,
  "stock": 100,
  "categoria": "ALIMENTOS"
}
```

### Producto Hogar
```json
{
  "nombre": "Lampara LED",
  "descripcion": "Lámpara de escritorio ajustable",
  "precio": 45.00,
  "stock": 15,
  "categoria": "HOGAR"
}
```

### Producto Deportes
```json
{
  "nombre": "Pelota Futbol",
  "descripcion": "Pelota profesional N°5",
  "precio": 30.00,
  "stock": 25,
  "categoria": "DEPORTES"
}
```

---

## Herramientas para Probar la API

1. **cURL** - Línea de comandos (ejemplos incluidos arriba)
2. **Postman** - Cliente GUI para APIs REST
3. **Thunder Client** - Extensión de VS Code
4. **HTTP Client** - Archivo `.http` en VS Code

---

## Consola H2

Para ver la base de datos:
```
http://localhost:8080/h2-console
```

**Credenciales:**
- JDBC URL: `jdbc:h2:mem:productosdb`
- User: `sa`
- Password: (dejar vacío)
