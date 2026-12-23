# 🛒 Cadena de Supermercados - API REST

Sistema de gestión para una cadena de supermercados desarrollado con **Spring Boot**. Permite administrar sucursales, productos y ventas mediante una API RESTful.

\---

## 🚀 Tecnologías Utilizadas

* **Java 17+**
* **Spring Boot 3.x**
* **Spring Data JPA** (Hibernate)
* **MySQL** (Base de datos)
* **Lombok** (Reducción de boilerplate)
* **Jakarta Validation** (Validación de datos)
* **Maven** (Gestión de dependencias)

\---

## 📦 Requisitos Previos

* JDK 17 o superior
* Maven 3.8+
* MySQL 8.0+
* IntelliJ IDEA (recomendado) o cualquier IDE compatible con Java
* Postman (para probar la API)

\---

## ⚙️ Configuración

### 1\. Clonar el repositorio

```bash
git clone https://github.com/SebaAri/cadena-supermercados.git
cd cadena-supermercados
```

### 2\. Configurar la base de datos

Crear la base de datos en MySQL:

```sql
CREATE DATABASE cadena\_supermercados;
```

### 3\. Configurar `application.properties`

Editar el archivo `src/main/resources/application.properties`:

```properties
# Configuración de la base de datos
spring.datasource.url=jdbc:mysql://localhost:3306/cadena_supermercados?useSSL=false\&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=

# Configuración de JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# Puerto del servidor
server.port=8080
```

### 4\. Compilar y ejecutar

```bash
mvn clean install
mvn spring-boot:run
```

La API estará disponible en: `http://localhost:8080/api`

\---

## 🗃️ Modelo de Datos

### Entidades

#### 🏪 Sucursal

|Campo|Tipo|Descripción|
|-|-|-|
|`id`|`Long`|Identificador único (autogenerado)|
|`nombre`|`String`|Nombre de la sucursal (obligatorio)|
|`direccion`|`String`|Dirección física|
|`ciudad`|`String`|Ciudad donde se ubica|
|`telefono`|`String`|Teléfono de contacto|
|`gerente`|`String`|Nombre del gerente|

#### 🛍️ Producto

|Campo|Tipo|Descripción|
|-|-|-|
|`id`|`Long`|Identificador único (autogenerado)|
|`nombre`|`String`|Nombre del producto (obligatorio)|
|`marca`|`String`|Marca del producto|
|`categoria`|`String`|Categoría (Almacén, Bebidas, etc.)|
|`precio`|`Double`|Precio unitario (≥ 0)|
|`stock`|`Integer`|Cantidad en stock (≥ 0)|
|`descripcion`|`String`|Descripción detallada|

#### 🧾 Venta

|Campo|Tipo|Descripción|
|-|-|-|
|`id`|`Long`|Identificador único (autogenerado)|
|`fecha`|`LocalDate`|Fecha de la venta (obligatoria)|
|`cantidad`|`Integer`|Cantidad de productos (≥ 1)|
|`total`|`Double`|Total de la venta (≥ 0)|
|`sucursal`|`Sucursal`|Sucursal donde se realizó (obligatoria)|
|`productos`|`List<Producto>`|Lista de productos vendidos|

### Relaciones

```text
┌──────────────┐       1:N        ┌──────────────┐       N:M        ┌──────────────┐
│   Sucursal   │ ───────────────▶ │    Venta     │ ───────────────▶ │   Producto   │
│──────────────│                  │──────────────│                  │──────────────│
│ id           │                  │ id           │                  │ id           │
│ nombre       │  mappedBy        │ fecha        │  @JoinTable      │ nombre       │
│ direccion    │ ◀────────────── │ cantidad     │ ◀────────────── │ marca        │
│ ciudad       │                  │ total        │                  │ categoria    │
│ telefono     │                  │ sucursal     │                  │ precio       │
│ gerente      │                  │ productos    │ ───────────────▶ │ stock        │
│ ventas (LAZY)│                  └──────────────┘                  │ descripcion  │
└──────────────┘                                                    └──────────────┘
```

* **Sucursal → Venta:** `One-to-Many` (Una sucursal tiene muchas ventas)
* **Venta → Producto:** `Many-to-Many` (Una venta tiene muchos productos, un producto puede estar en muchas ventas)
* **Tabla intermedia:** `detalle\_venta` (generada automáticamente por Hibernate)

\---

## 🌐 Endpoints de la API

### 🏪 Sucursales

|Método|Endpoint|Descripción|
|-|-|-|
|`POST`|`/api/sucursales`|Crear una nueva sucursal|
|`GET`|`/api/sucursales`|Listar todas las sucursales|
|`GET`|`/api/sucursales/{id}`|Obtener una sucursal por ID|
|`PUT`|`/api/sucursales/{id}`|Actualizar una sucursal|
|`DELETE`|`/api/sucursales/{id}`|Eliminar una sucursal|

### 🛍️ Productos

|Método|Endpoint|Descripción|
|-|-|-|
|`POST`|`/api/productos`|Crear un nuevo producto|
|`GET`|`/api/productos`|Listar todos los productos|
|`GET`|`/api/productos/{id}`|Obtener un producto por ID|
|`PUT`|`/api/productos/{id}`|Actualizar un producto|
|`DELETE`|`/api/productos/{id}`|Eliminar un producto|

### 🧾 Ventas

|Método|Endpoint|Descripción|
|-|-|-|
|`POST`|`/api/ventas`|Crear una nueva venta|
|`GET`|`/api/ventas`|Listar todas las ventas|
|`GET`|`/api/ventas/{id}`|Obtener una venta por ID|
|`PUT`|`/api/ventas/{id}`|Actualizar una venta|
|`DELETE`|`/api/ventas/{id}`|Eliminar una venta|

\---

## 📝 Ejemplos de Uso

### Crear una Sucursal

```bash
curl -X POST http://localhost:8080/api/sucursales \\
  -H "Content-Type: application/json" \\
  -d '{
    "nombre": "Sucursal Centro",
    "direccion": "Av. Corrientes 1234",
    "ciudad": "Buenos Aires",
    "telefono": "+54 11 4567-8900",
    "gerente": "Carlos Rodríguez"
  }'
```

### Crear un Producto

```bash
curl -X POST http://localhost:8080/api/productos \\
  -H "Content-Type: application/json" \\
  -d '{
    "nombre": "Aceite de Girasol 1.5L",
    "marca": "Cañuelas",
    "categoria": "Almacén",
    "precio": 2850.50,
    "stock": 120,
    "descripcion": "Aceite de girasol puro, apto para freír y cocinar."
  }'
```

### Crear una Venta

```bash
curl -X POST http://localhost:8080/api/ventas \\
  -H "Content-Type: application/json" \\
  -d '{
    "fecha": "2026-12-24",
    "cantidad": 2,
    "total": 4830.50,
    "sucursal": { "id": 1 },
    "productos": \[
      { "id": 1 },
      { "id": 2 }
    ]
  }'
```

#### Respuesta Esperada

```json
{
  "id": 1,
  "fecha": "2026-12-24",
  "cantidad": 2,
  "total": 4830.50,
  "sucursal": {
    "id": 1,
    "nombre": "Sucursal Centro",
    "ciudad": "Buenos Aires"
  },
  "productos": \[
    { "id": 1, "nombre": "Aceite de Girasol 1.5L", "precio": 2850.50 },
    { "id": 2, "nombre": "Gaseosa Cola 2.25L", "precio": 1980.00 }
  ]
}
```

\---

## 🧪 Pruebas con Postman



El proyecto incluye una colección de Postman con todos los endpoints configurados.



\### Importar la colección:



1\. Descargar el archivo `cadena\_supermercados.postman\_collection.json` desde el repositorio

2\. Abrir Postman

3\. Clic en \*\*Import\*\*

4\. Seleccionar el archivo descargado

5\. Ejecutar las peticiones en orden: Sucursales → Productos → Ventas

Cadena Supermercados API
│
├── 🏪 Sucursales (9 peticiones)
│   ├── POST 1. Crear Sucursal Centro
│   ├── POST 2. Crear Sucursal Norte
│   ├── POST 3. Crear Sucursal Sur
│   ├── POST 4. Crear Sucursal Oeste
│   ├── POST 5. Crear Sucursal Este
│   ├── GET  6. Listar todas las Sucursales
│   ├── GET  7. Obtener Sucursal por ID
│   ├── PUT  8. Actualizar Sucursal
│   └── DELETE 9. Eliminar Sucursal
│
├── 🛍️ Productos (9 peticiones)
│   ├── POST 1. Crear Manzana Roja
│   ├── POST 2. Crear Pan Lactal
│   ├── POST 3. Crear Detergente
│   ├── POST 4. Crear Agua Mineral
│   ├── POST 5. Crear Papas Fritas
│   ├── GET  6. Listar todos los Productos
│   ├── GET  7. Obtener Producto por ID
│   ├── PUT  8. Actualizar Producto
│   └── DELETE 9. Eliminar Producto
│
└── 🧾 Ventas (9 peticiones)
    ├── POST 1. Crear Venta - Sucursal Centro
    ├── POST 2. Crear Venta - Sucursal Norte
    ├── POST 3. Crear Venta - Sucursal Sur
    ├── POST 4. Crear Venta - Sucursal Oeste
    ├── POST 5. Crear Venta - Sucursal Este
    ├── GET  6. Listar todas las Ventas
    ├── GET  7. Obtener Venta por ID
    ├── PUT  8. Actualizar Venta
    └── DELETE 9. Eliminar Venta

## 🚀 Orden de ejecución recomendado
Para evitar errores de claves foráneas, ejecutá en este orden:

1️⃣  🏪 Sucursales → Ejecutá las 5 peticiones POST (crear las 5 sucursales)
2️⃣  🛍️ Productos  → Ejecutá las 5 peticiones POST (crear los 5 productos)
3️⃣  🧾 Ventas     → Ejecutá las 5 peticiones POST (crear las 5 ventas)


\### Variable de entorno:



La colección usa la variable `{{baseUrl}}` configurada en `http://localhost:8080/api`.

Si tu servidor corre en otro puerto, modificá la variable en Postman.

\---

## 📁 Estructura del Proyecto

```text
cadena-supermercados/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/ariel/cadena\_supermercados/
│   │   │       ├── model/          # Entidades JPA
│   │   │       │   ├── Sucursal.java
│   │   │       │   ├── Producto.java
│   │   │       │   └── Venta.java
│   │   │       ├── repository/     # Interfaces de repositorio
│   │   │       ├── service/        # Lógica de negocio
│   │   │       ├── controller/     # Endpoints REST
│   │   │       └── CadenaSupermercadosApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

\---

## 🔧 Configuración de Hibernate

El proyecto utiliza `spring.jpa.hibernate.ddl-auto=update`, lo que significa que Hibernate:

* ✅ Crea tablas automáticamente si no existen
* ✅ Agrega columnas nuevas si se modifican las entidades
* ⚠️ NO elimina columnas o tablas que ya no se usan

> Para reiniciar la base de datos desde cero, cambiar a `create-drop` (solo en desarrollo).

\---

## 🐛 Problemas Comunes

### Recursión infinita en JSON

Si al consultar una sucursal el JSON se repite infinitamente, verificar que las entidades tengan `@JsonIgnore` o `@JsonManagedReference`/`@JsonBackReference` en las relaciones bidireccionales.

### Error de clave foránea

Si al crear una venta aparece un error de FK, verificar que:

* La sucursal exista en la base de datos
* Los productos existan en la base de datos
* El JSON use la estructura correcta: `"sucursal": { "id": 1 }`

### Columnas duplicadas en la base de datos

Si hay columnas "fantasma" en las tablas, usar:

```sql
SET FOREIGN\_KEY\_CHECKS = 0;
TRUNCATE TABLE detalle\_venta;
TRUNCATE TABLE venta;
TRUNCATE TABLE producto;
TRUNCATE TABLE sucursal;
SET FOREIGN\_KEY\_CHECKS = 1;
```

\---

## 👨‍💻 Autor

**Ariel** - Estudiante de la tecnicatura en programación.

## 📄 Licencia

Este proyecto es parte del trabajo académico para el curso de Java Spring Boot de TodoCode Academy.

## 🎓 Estado del Proyecto

* ✅ Modelo de datos completo
* ✅ Entidades JPA con validaciones
* ✅ API REST funcional
* ✅ Colección de Postman
* ⏳ Autenticación y autorización (pendiente)
* ⏳ Tests unitarios (pendiente)
* ⏳ Documentación Swagger (pendiente)

