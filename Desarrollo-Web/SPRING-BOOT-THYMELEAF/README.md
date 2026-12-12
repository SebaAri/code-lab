# 🔧 Ferretería API — Gestión de Herramientas y Productos

API REST desarrollada con **Spring Boot** para administrar el catálogo de herramientas y productos de una ferretería. Permite realizar el **CRUD completo** (crear, listar, consultar, modificar y eliminar) sobre una base de datos relacional mediante **Spring Data JPA**.

El proyecto fue diseñado con una arquitectura en capas y respuestas en formato JSON, de modo que pueda ser consumido por cualquier cliente HTTP o por un **frontend independiente** en una etapa posterior del desarrollo. Además, incluye una **interfaz web con Thymeleaf** para operar desde el navegador.

> 📌 Ejercicio práctico — Prueba Técnica JR · [TodoCode Academy](https://www.todocodeacademy.com)

---

## 📑 Tabla de contenidos

- [Características](#-características)
- [Tecnologías](#-tecnologías)
- [Arquitectura del proyecto](#-arquitectura-del-proyecto)
- [Convivencia API REST y Thymeleaf](#-convivencia-api-rest-y-thymeleaf)
- [Modelo de datos](#-modelo-de-datos)
- [Endpoints de la API](#-endpoints-de-la-api)
- [Instalación y ejecución](#-instalación-y-ejecución)
- [Configuración de la base de datos](#-configuración-de-la-base-de-datos)
- [Extra: Interfaz gráfica con Thymeleaf](#-extra-interfaz-gráfica-con-thymeleaf)
- [Manejo de errores](#-manejo-de-errores)
- [Utilidades SQL (Auto-increment)](#-utilidades-sql-auto-increment)
- [Mejoras futuras](#-mejoras-futuras)
- [Autor](#-autor)
- [Licencia](#-licencia)

---

## ✨ Características

- ✅ Registro de nuevas herramientas con todos sus datos.
- ✅ Listado completo de herramientas registradas.
- ✅ Consulta de una herramienta puntual por su ID.
- ✅ Modificación de los datos de una herramienta existente.
- ✅ Eliminación de herramientas del sistema.
- ✅ Persistencia en base de datos relacional con Spring Data JPA / Hibernate.
- ✅ Arquitectura en capas: `Controller` → `Service` → `Repository` → `Entity`.
- ✅ Respuestas JSON con códigos de estado HTTP correctos.
- ✅ **Extra:** interfaz web con Thymeleaf para operar el CRUD desde el navegador.

---

## 🛠️ Tecnologías

| Tecnología | Uso |
|---|---|
| Java 27 | Lenguaje base |
| Spring Boot 4.2.0x | Framework principal |
| Spring Web (MVC) | Exposición de endpoints REST |
| Spring Data JPA | Persistencia y acceso a datos |
| Hibernate | ORM |
| MySQL / H2 | Base de datos relacional |
| Maven | Gestión de dependencias y build |
| Thymeleaf | Motor de plantillas (extra) |
| Lombok | Reducción de código repetitivo (getters/setters) |
| Postman | Pruebas de los endpoints |

---

## 🏗️ Arquitectura del proyecto

El proyecto sigue el patrón de **arquitectura en capas**, separando responsabilidades:

| Capa | Responsabilidad |
|---|---|
| **Controller** | Recibe las peticiones HTTP, valida la entrada y devuelve las respuestas. No contiene lógica de negocio. |
| **Service** | Contiene la lógica de negocio y las validaciones. Orquesta las operaciones. |
| **Repository** | Interfaz que extiende `JpaRepository`. Abstrae el acceso a la base de datos. |
| **Model / Entity** | Clase mapeada a la tabla de la base de datos mediante anotaciones JPA. |

### Estructura de carpetas

```text
gestion_ferreteria/
├── src/
│   ├── main/
│   │   ├── java/com/ariel/ferreteria/
│   │   │   ├── FerreteriaApplication.java
│   │   │   ├── controller/
│   │   │   │   └── HerramientaController.java      # API REST
│   │   │   ├── service/
│   │   │   │   ├── IHerramientaService.java
│   │   │   │   └── HerramientaService.java
│   │   │   ├── repository/
│   │   │   │   └── IHerramientaRepository.java
│   │   │   ├── model/
│   │   │   │   └── Herramienta.java
│   │   │   ├── exception/
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── web/
│   │   │       └── HerramientaWebController.java   # Extra Thymeleaf
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/css/styles.css
│   │       └── templates/
│   │           ├── listar.html
│   │           └── formulario.html
│   └── test/
├── pom.xml
└── README.md
```

---

## 🔀 Convivencia API REST y Thymeleaf

Este proyecto convive con **dos formas de exponer los datos**:

| Capa | Tecnología | Estado |
|---|---|---|
| API REST | Spring Boot + `@RestController` | ⚠️ Comentada temporalmente |
| Interfaz Web | Spring Boot + Thymeleaf | ✅ Activa |

### ⚠️ Nota sobre `@RestController`

Los controladores REST (anotados con `@RestController` en el paquete `com.ariel.ferreteria.controller`) se encuentran comentados en esta versión del proyecto.

- **Motivo:** Al tener ambos tipos de controladores activos simultáneamente, se generaban conflictos de mapeo de rutas (por ejemplo, dos controladores respondiendo a `/procesar` o `/`), lo que provocaba errores `405 Method Not Allowed` y `500 Internal Server Error`.
- **Solución aplicada:** Se creó un controlador web independiente (`HerramientaWebController` en el paquete `com.ariel.ferreteria.web`) que maneja exclusivamente las vistas Thymeleaf, y se desactivaron temporalmente los controladores REST para evitar colisiones.

### 🔄 Cómo reactivar la API REST

Si querés volver a usar la API REST:

1. Descomentá las anotaciones `@RestController` en los controladores del paquete `com.ariel.ferreteria.controller`.
2. Asegurate de que no haya rutas duplicadas entre los controladores REST y los del paquete `.web`.
3. Opcionalmente, prefijá las rutas REST con `/api`:

```java
@RestController
@RequestMapping("/api/herramientas") // ← prefijo para evitar conflictos
public class HerramientaController {
    // ...
}
```

### 📦 Base de datos compartida

Ambas capas (REST y Web) comparten la misma base de datos (`ferreteria_db`) y las mismas entidades JPA. Los datos persisten independientemente de cuál capa se use para acceder a ellos.

### 💡 Buena práctica para mantener ambas capas activas

Si en el futuro querés que convivan sin comentar código, separá claramente los prefijos de ruta:

```java
// Controlador REST → http://localhost:8080/api/herramientas
@RestController
@RequestMapping("/api")
public class HerramientaRestController {
    @GetMapping("/herramientas")
    public List<Herramienta> listar() { ... }
}

// Controlador Web → http://localhost:8080/
@Controller
public class HerramientaWebController {
    @GetMapping("/")
    public String formulario() { ... }
}
```

---

## 🗃️ Modelo de datos

**Entidad:** `Herramienta` · **Tabla:** `herramientas`

| Campo | Tipo | Descripción | Restricciones |
|---|---|---|---|
| `id` | `Long` | Identificador único | PK, autogenerado |
| `nombre` | `String` | Nombre de la herramienta | Obligatorio |
| `marca` | `String` | Marca del fabricante | Obligatorio |
| `categoria` | `String` | Categoría (manual, eléctrica, medición, etc.) | Obligatorio |
| `precio` | `Double` | Precio unitario | Mayor a 0 |
| `cantidadStock` | `Integer` | Unidades disponibles | Mayor o igual a 0 |
| `descripcion` | `String` | Detalle del producto | Opcional |

> Por el momento la entidad **no posee relaciones** con otras tablas: el ejercicio se centra en un CRUD completo sobre una única entidad.

### Ejemplo de registro

```json
{
  "id": 1,
  "nombre": "Taladro Percutor",
  "marca": "Bosch",
  "categoria": "Eléctrica",
  "precio": 89999.99,
  "cantidadStock": 15,
  "descripcion": "Taladro percutor 750W con mandril de 13mm y velocidad variable."
}
```

---

## 🚀 Endpoints de la API

**URL base:** `http://localhost:8080/api/herramientas`

| Método | Endpoint | Descripción | Código de respuesta |
|---|---|---|---|
| `POST` | `/api/herramientas` | Registrar una nueva herramienta | `201 Created` |
| `GET` | `/api/herramientas` | Listar todas las herramientas | `200 OK` |
| `GET` | `/api/herramientas/{id}` | Consultar una herramienta por ID | `200 OK` |
| `PUT` | `/api/herramientas/{id}` | Modificar una herramienta existente | `200 OK` |
| `DELETE` | `/api/herramientas/{id}` | Eliminar una herramienta | `204 No Content` |

### 1. Crear herramienta — `POST /api/herramientas`

**Request body:**

```json
{
  "nombre": "Destornillador Phillips",
  "marca": "Stanley",
  "categoria": "Manual",
  "precio": 4500.00,
  "cantidadStock": 40,
  "descripcion": "Destornillador Phillips PH2 con mango antideslizante."
}
```

**Response `201 Created`:**

```json
{
  "id": 2,
  "nombre": "Destornillador Phillips",
  "marca": "Stanley",
  "categoria": "Manual",
  "precio": 4500.00,
  "cantidadStock": 40,
  "descripcion": "Destornillador Phillips PH2 con mango antideslizante."
}
```

### 2. Listar herramientas — `GET /api/herramientas`

Devuelve un arreglo JSON con todas las herramientas registradas (o `[]` si no hay registros).

### 3. Buscar por ID — `GET /api/herramientas/1`

Devuelve la herramienta solicitada o `404 Not Found` si el ID no existe.

### 4. Actualizar — `PUT /api/herramientas/1`

Se envía el objeto completo con los datos actualizados. Devuelve la herramienta modificada.

### 5. Eliminar — `DELETE /api/herramientas/1`

Elimina el registro y devuelve `204 No Content`.

### Pruebas con cURL

```bash
# Crear
curl -X POST http://localhost:8080/api/herramientas \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Martillo","marca":"Truper","categoria":"Manual","precio":7800,"cantidadStock":25,"descripcion":"Martillo de acero 16oz"}'

# Listar
curl http://localhost:8080/api/herramientas

# Buscar por ID
curl http://localhost:8080/api/herramientas/1

# Actualizar
curl -X PUT http://localhost:8080/api/herramientas/1 \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Martillo","marca":"Truper","categoria":"Manual","precio":8200,"cantidadStock":20,"descripcion":"Martillo de acero 16oz"}'

# Eliminar
curl -X DELETE http://localhost:8080/api/herramientas/1
```

> También se incluye una colección de Postman en `/docs` para probar todos los endpoints.

---

## ⚙️ Instalación y ejecución

### Requisitos previos

- JDK 17 o superior (proyecto configurado con Java 27)
- Maven 3.8+
- MySQL 8 (opcional; se puede usar H2 en memoria)
- Git

### Pasos

```bash
# 1. Clonar el repositorio
git clone [https://github.com/SebaAri/code-lab.git](https://github.com/SebaAri/code-lab.git)
cd code-lab/Desarrollo-Web/SPRING-BOOT-THYMELEAF

# 2. Ingresar al proyecto
cd ferreteria-api

# 3. Compilar
mvn clean install

# 4. Ejecutar
mvn spring-boot:run
```

La aplicación quedará disponible en `http://localhost:8080`.

También podés ejecutarlo desde tu IDE (IntelliJ IDEA / Eclipse / VS Code) corriendo la clase `FerreteriaApplication.java`.

---

## 🔌 Configuración de la base de datos

### Opción A — MySQL

Crear la base de datos:

```sql
CREATE DATABASE ferreteria_db;
```

`src/main/resources/application.properties`:

```properties
spring.application.name=ferreteria-api
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/ferreteria_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

### Opción B — H2 (en memoria, ideal para probar rápido)

```properties
spring.datasource.url=jdbc:h2:mem:ferreteria_db
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=create-drop
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

Consola H2 disponible en: `http://localhost:8080/h2-console`

> ⚠️ Las credenciales no deben subirse al repositorio. Usá variables de entorno o un `application-local.properties` ignorado por Git.

---

## 🖥️ Extra: Interfaz Gráfica con Thymeleaf

Se implementó un frontend sencillo con **Thymeleaf + Bootstrap** que permite operar el sistema desde el navegador, sin necesidad de Postman.

| Ruta | Vista | Función |
|---|---|---|
| `GET /herramientas` | `listar.html` | Tabla con todas las herramientas y botones de acción |
| `GET /herramientas/nueva` | `formulario.html` | Formulario de alta |
| `POST /herramientas/guardar` | — | Guarda la herramienta (nueva o editada) |
| `GET /herramientas/editar/{id}` | `formulario.html` | Formulario precargado para editar |
| `GET /herramientas/eliminar/{id}` | — | Elimina y redirige al listado |

**Funcionalidades de la interfaz:**

- 📋 Listado de herramientas en tabla con nombre, marca, categoría, precio y stock.
- ➕ Formulario para registrar nuevas herramientas.
- ✏️ Edición de registros existentes con los datos precargados.
- 🗑️ Eliminación con mensaje de confirmación.
- 🎨 Diseño responsive con Bootstrap.

Acceso: `http://localhost:8080/herramientas`

---

## ⚠️ Manejo de errores

Las excepciones se centralizan con `@RestControllerAdvice`, devolviendo siempre una respuesta JSON consistente:

```json
{
  "timestamp": "2026-12-08T15:30:00",
  "status": 404,
  "error": "Not Found",
  "mensaje": "No se encontró la herramienta con id 99",
  "path": "/api/herramientas/99"
}
```

| Código | Situación |
|---|---|
| `400 Bad Request` | Datos inválidos o faltantes en el body |
| `404 Not Found` | El ID solicitado no existe |
| `500 Internal Server Error` | Error inesperado del servidor |

---

## 🗄️ Utilidades SQL (Auto-increment)

Si trabajás con MySQL y querés que el próximo ID arranque desde `1`:

```sql
-- Si la tabla está vacía o solo querés ajustar el próximo valor auto-incremental
-- (no modifica IDs existentes; si hay un id = 1000, el siguiente será 1001)
ALTER TABLE herramientas AUTO_INCREMENT = 1;

-- Opción A: borrar todos los registros y reiniciar el auto-increment a 1
TRUNCATE TABLE herramientas;

-- Opción B: borrar y resetear manualmente
DELETE FROM herramientas;
ALTER TABLE herramientas AUTO_INCREMENT = 1;
```

---

## 🔮 Mejoras futuras

- [ ] Frontend independiente (React / Angular) consumiendo la API.
- [ ] Paginación y ordenamiento en el listado (`Pageable`).
- [ ] Filtros por categoría, marca y rango de precios.
- [ ] DTOs + MapStruct para desacoplar la entidad de la respuesta.
- [ ] Documentación interactiva con Swagger / OpenAPI.
- [ ] Tests unitarios y de integración (JUnit 5 + Mockito).
- [ ] Relaciones con otras entidades: `Proveedor`, `Categoria`, `Venta`.
- [ ] Seguridad con Spring Security + JWT.
- [ ] Dockerización del proyecto.

---

## 👤 Autor

**Ariel R. Sebastian**  
🔗 [GitHub](https://github.com/SebaAri) · [LinkedIn](https://linkedin.com/in/arielrsebas)

Proyecto desarrollado como ejercicio práctico de la prueba técnica JR de **TodoCode Academy**.

---

## 📄 Licencia

Este proyecto se distribuye bajo la licencia MIT. Ver el archivo `LICENSE` para más detalles.