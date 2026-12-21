# 🔧 FerreTech - Sistema de Gestión de Ferretería

<p align="center">
  <img src="https://img.shields.io/badge/Java-27-FF8C00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 27">
  <img src="https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Thymeleaf-3.1.7-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white" alt="Thymeleaf">
  <img src="https://img.shields.io/badge/MySQL-8.4-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/Docker-27.x-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker">
  <img src="https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge" alt="License MIT">
</p>

<p align="center">
  <strong>Sistema web integral para la administración de inventario de ferretería, desarrollado con Spring Boot, Thymeleaf y API REST.</strong>
</p>

<p align="center">
  <a href="#-características">Características</a> •
  <a href="#-stack-tecnológico">Stack</a> •
  <a href="#-instalación">Instalación</a> •
  <a href="#-ejecución-con-docker">Docker</a> •
  <a href="#-uso">Uso</a> •
  <a href="#-api-rest">API REST</a> •
  <a href="#-autor">Autor</a>
</p>

---

## 📸 Capturas de Pantalla

<p align="center">
  <img src="docs/screenshots/FerreTech-Login.png" alt="Pantalla de Login" width="800"><br>
  <em>Pantalla de inicio de sesión con autenticación por sesiones HTTP</em>
</p>

<p align="center">
  <img src="docs/screenshots/FerreTech-Bienvenida.png" alt="Dashboard de Bienvenida" width="800"><br>
  <em>Panel de bienvenida con accesos rápidos al sistema</em>
</p>

<p align="center">
  <img src="docs/screenshots/FerreTech-Listado.png" alt="Listado de Herramientas" width="800"><br>
  <em>Listado de herramientas con alertas de stock y estadísticas</em>
</p>

<p align="center">
  <img src="docs/screenshots/FerreTech-Alta.png" alt="Formulario de Alta" width="800"><br>
  <em>Formulario para registrar nuevas herramientas</em>
</p>

---

## ✨ Características

### 🔐 Autenticación y Seguridad
- ✅ Sistema de login con sesiones HTTP (`HttpSession`)
- ✅ Encriptación de contraseñas con **BCrypt**
- ✅ Control de acceso por rutas protegidas
- ✅ Cierre de sesión seguro con `session.invalidate()`
- ✅ Carga automática de usuarios iniciales con `DataLoader`

### 📦 Gestión de Inventario
- ✅ Alta, baja y modificación de herramientas
- ✅ Control de stock en tiempo real
- ✅ Alertas automáticas de reposición (stock ≤ 35 unidades)
- ✅ Categorización de productos (Manuales, Eléctricas, Construcción, etc.)
- ✅ Búsqueda y filtrado de herramientas en el frontend

### 🌐 API REST
- ✅ Endpoints CRUD completos en formato JSON
- ✅ Respuestas con códigos HTTP apropiados (`200`, `201`, `204`, `404`)
- ✅ Validación de datos con Jakarta Bean Validation
- ✅ Manejo global de excepciones

### 🎨 Interfaz de Usuario
- ✅ Diseño moderno y responsive con Bootstrap 5
- ✅ Vistas dinámicas con Thymeleaf
- ✅ Fragments reutilizables (header y footer)
- ✅ Paleta de colores coherente (azul oscuro + naranja)
- ✅ Iconografía con Bootstrap Icons

### 🏗️ Arquitectura
- ✅ Arquitectura en capas: `Controller → Service → Repository`
- ✅ Separación de responsabilidades (API REST vs Vistas Web)
- ✅ Patrón Repository con Spring Data JPA
- ✅ Inyección de dependencias con Spring
- ✅ Contenedorización con Docker y Docker Compose

---

## 🚀 Stack Tecnológico

| Tecnología | Versión | Propósito |
| :--- | :--- | :--- |
| **Java** | 27.0.1.1 | Lenguaje de programación |
| **Spring Boot** | 4.2.0 | Framework principal |
| **Spring Data JPA** | 4.2.0 | Persistencia de datos |
| **Hibernate** | 7.4.15 | ORM |
| **Thymeleaf** | 3.1.7 | Motor de plantillas |
| **Spring Security Crypto** | 7.2.0 | Encriptación BCrypt |
| **Jakarta Validation** | 3.1.1 | Validación de formularios |
| **MySQL** | 8.4.7 | Base de datos de producción |
| **H2 Database** | 2.5.252 | Base de datos de desarrollo |
| **Docker / Compose** | Latest | Contenedorización y despliegue |
| **Bootstrap** | 5.3.2 | Framework CSS |
| **Bootstrap Icons** | 1.11.1 | Iconografía |
| **Lombok** | 1.18.48 | Reducción de boilerplate |
| **Maven** | 3.10.2 | Gestión de dependencias |
| **Tomcat** | 11.0.27 | Servidor web embebido |

---

## 📦 Instalación

### Requisitos Previos

- **Java JDK 27+** ([Descargar](https://www.oracle.com/java/technologies/downloads/))
- **Maven 3.10+** ([Descargar](https://maven.apache.org/download.cgi))
- **MySQL 8.4+** ([Descargar](https://dev.mysql.com/downloads/mysql/))
- **Git** ([Descargar](https://git-scm.com/downloads))
- **Docker & Docker Compose** *(opcional, para despliegue en contenedores)* ([Descargar](https://www.docker.com/products/docker-desktop/))
- **IDE recomendado:** NetBeans, IntelliJ IDEA o Eclipse

### Pasos de Instalación (Local)

#### 1. Clonar el repositorio

```bash
git clone [https://github.com/SebaAri/gestion_ferreteria.git](https://github.com/SebaAri/gestion_ferreteria.git)
cd gestion_ferreteria
```

#### 2. Configurar la base de datos MySQL

Crear la base de datos en MySQL:

```sql
CREATE DATABASE ferreteria_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

#### 3. Configurar las credenciales de la base de datos

Editar el archivo `src/main/resources/application.properties`:

```properties
# Configuración de MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/ferreteria_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=tu_password_aqui

# Configuración de JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.show-sql=true

# Puerto del servidor
server.port=8080
```

#### 4. Compilar el proyecto

```bash
# En Windows
.\mvnw.cmd clean install

# En Linux/Mac
./mvnw clean install
```

#### 5. Ejecutar la aplicación

```bash
# En Windows
.\mvnw.cmd spring-boot:run

# En Linux/Mac
./mvnw spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

---

## 🐳 Ejecución con Docker

Podés levantar tanto la aplicación **FerreTech** como la base de datos **MySQL 8.4** de forma aislada y automática utilizando Docker.

### 1. Crear el `Dockerfile`

En la raíz del proyecto:

```dockerfile
# Etapa de compilación
FROM eclipse-temurin:27-jdk AS build
WORKDIR /app
COPY . .
RUN ./mvnw clean package -DskipTests

# Etapa de ejecución
FROM eclipse-temurin:27-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### 2. Crear el `docker-compose.yml`

En la raíz del proyecto:

```yaml
services:
  mysql:
    image: mysql:8.4
    container_name: ferretech-mysql
    restart: unless-stopped
    environment:
      MYSQL_DATABASE: ferreteria_db
      MYSQL_ROOT_PASSWORD: rootpassword
    ports:
      - "3306:3306"
    volumes:
      - mysql_data:/var/lib/mysql
    healthcheck:
      test: ["CMD", "mysqladmin", "ping", "-h", "localhost", "-u", "root", "-prootpassword"]
      interval: 10s
      timeout: 5s
      retries: 5

  app:
    build: .
    container_name: ferretech-app
    restart: unless-stopped
    depends_on:
      mysql:
        condition: service_healthy
    ports:
      - "8080:8080"
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/ferreteria_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
      SPRING_DATASOURCE_USERNAME: root
      SPRING_DATASOURCE_PASSWORD: rootpassword
      SPRING_JPA_HIBERNATE_DDL_AUTO: update
      SPRING_JPA_DATABASE_PLATFORM: org.hibernate.dialect.MySQLDialect

volumes:
  mysql_data:
```

### 3. Levantar los contenedores

```bash
# Construir la imagen y levantar los servicios en segundo plano
docker compose up -d --build
```

La aplicación estará disponible en: `http://localhost:8080`

### 4. Comandos Docker Útiles

| Comando | Descripción |
| :--- | :--- |
| `docker compose up -d --build` | Construye y levanta la app y MySQL |
| `docker compose ps` | Muestra el estado de los contenedores |
| `docker compose logs -f app` | Ver logs de la aplicación en tiempo real |
| `docker compose down` | Detiene y elimina los contenedores |
| `docker compose down -v` | Detiene los contenedores y borra el volumen de la BD |

---

## 🔑 Credenciales de Prueba

Al iniciar la aplicación por primera vez, el `DataLoader` crea automáticamente dos usuarios:

| Usuario | Contraseña | Rol |
| :--- | :--- | :--- |
| `admin` | `admin123` | `ADMIN` |
| `usuario` | `user123` | `USER` |

> ⚠️ **Nota:** Las contraseñas se almacenan encriptadas con BCrypt en la base de datos.

---

## 🎯 Uso

### 1. Iniciar Sesión
- Abrí el navegador en `http://localhost:8080`
- Serás redirigido automáticamente a `/login`
- Ingresá con las credenciales de prueba

### 2. Panel de Bienvenida
Una vez logueado, verás el panel con 4 accesos rápidos:
- 📦 **Ver Inventario:** Listado completo de herramientas
- ➕ **Agregar Herramienta:** Formulario de alta
- 🌐 **API REST:** Acceso a los endpoints JSON
- 🚪 **Cerrar Sesión:** Finaliza la sesión de forma segura

### 3. Gestionar Herramientas
- **Listar:** Ver todas las herramientas con estadísticas de stock
- **Crear:** Agregar nuevas herramientas desde el formulario
- **Editar:** Modificar herramientas existentes
- **Eliminar:** Borrar herramientas del inventario

### 4. Alertas de Stock
El sistema muestra automáticamente el estado según la cantidad disponible:
- 🟢 **Stock OK:** Más de 35 unidades
- 🟡 **A reponer:** Entre 1 y 35 unidades
- 🔴 **Sin stock:** 0 unidades

---

## 🌐 API REST

### Endpoints Disponibles

| Método | URL | Descripción | Código de Éxito |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/herramientas` | Listar todas las herramientas | `200 OK` |
| `GET` | `/api/herramientas/{id}` | Obtener herramienta por ID | `200 OK` |
| `POST` | `/api/herramientas` | Crear nueva herramienta | `201 Created` |
| `PUT` | `/api/herramientas/{id}` | Actualizar herramienta | `200 OK` |
| `DELETE` | `/api/herramientas/{id}` | Eliminar herramienta | `204 No Content` |

### Ejemplos de Uso

#### Listar todas las herramientas
```bash
curl http://localhost:8080/api/herramientas
```

**Respuesta:**
```json
[
  {
    "id": 1,
    "nombre": "Martillo de uña 16oz",
    "marca": "Stanley",
    "categoria": "Manuales",
    "precio": 15000.00,
    "stock": 25
  },
  {
    "id": 2,
    "nombre": "Taladro percutor 800W",
    "marca": "Bosch",
    "categoria": "Eléctricas",
    "precio": 85000.00,
    "stock": 8
  }
]
```

#### Obtener una herramienta por ID
```bash
curl http://localhost:8080/api/herramientas/1
```

#### Crear una nueva herramienta
```bash
curl -X POST http://localhost:8080/api/herramientas \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Sierra circular 7-1/4\"",
    "marca": "Makita",
    "categoria": "Eléctricas",
    "precio": 85000.00,
    "stock": 10
  }'
```

#### Actualizar una herramienta
```bash
curl -X PUT http://localhost:8080/api/herramientas/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Martillo de uña 20oz",
    "marca": "Stanley",
    "categoria": "Manuales",
    "precio": 18000.00,
    "stock": 20
  }'
```

#### Eliminar una herramienta
```bash
curl -X DELETE http://localhost:8080/api/herramientas/1
```

#### Probar con Postman o Insomnia
1. Importar la colección desde `docs/api/ferretech-api.json` *(si existe)*
2. Configurar la URL base: `http://localhost:8080/api/herramientas`
3. Usar los métodos HTTP correspondientes

---

## 🗂️ Estructura del Proyecto

```text
gestion_ferreteria/
├── src/
│   ├── main/
│   │   ├── java/com/ariel/ferreteria/
│   │   │   ├── controller/          # Controllers REST
│   │   │   │   ├── CategoriaController.java
│   │   │   │   ├── HerramientaController.java
│   │   │   │   ├── LoginController.java
│   │   │   │   ├── ProveedorController.java
│   │   │   │   └── VentaController.java
│   │   │   ├── exception/           # Manejo de excepciones
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── ResourceNotFoundException.java
│   │   │   ├── model/               # Entidades JPA
│   │   │   │   ├── Categoria.java
│   │   │   │   ├── DataLoader.java
│   │   │   │   ├── Herramienta.java
│   │   │   │   ├── Proveedor.java
│   │   │   │   ├── Usuario.java
│   │   │   │   └── Venta.java
│   │   │   ├── repository/          # Repositorios Spring Data
│   │   │   │   ├── CategoriaRepository.java
│   │   │   │   ├── HerramientaRepository.java
│   │   │   │   ├── ProveedorRepository.java
│   │   │   │   ├── UsuarioRepository.java
│   │   │   │   └── VentaRepository.java
│   │   │   ├── service/             # Capa de servicios
│   │   │   │   ├── CategoriaService.java
│   │   │   │   ├── HerramientaService.java
│   │   │   │   ├── ICategoriaService.java
│   │   │   │   ├── IHerramientaService.java
│   │   │   │   ├── IProveedorService.java
│   │   │   │   ├── IUsuarioService.java
│   │   │   │   ├── IVentaService.java
│   │   │   │   ├── ProveedorService.java
│   │   │   │   ├── UsuarioService.java
│   │   │   │   └── VentaService.java
│   │   │   ├── web/                 # Controllers de vistas web
│   │   │   │   └── HerramientaWebController.java
│   │   │   └── FerreteriaApplication.java
│   │   └── resources/
│   │       ├── static/css/
│   │       │   └── styles.css       # Estilos unificados
│   │       ├── templates/           # Plantillas Thymeleaf
│   │       │   ├── bienvenida.html
│   │       │   ├── formulario.html
│   │       │   ├── fragments.html   # Header y Footer reutilizables
│   │       │   ├── index.html
│   │       │   ├── listar.html
│   │       │   └── login.html
│   │       └── application.properties
│   └── test/
│       └── java/com/ariel/ferreteria/
│           └── FerreteriaApplicationTests.java
├── Dockerfile                       # Imagen de la aplicación
├── docker-compose.yml               # Orquestación de app + MySQL
├── pom.xml                          # Dependencias Maven
└── README.md                        # Este archivo
```

---

## 🗄️ Base de Datos

### Esquema de Tablas
El sistema utiliza las siguientes tablas (creadas automáticamente por Hibernate):

#### Tabla: `herramienta`

| Campo | Tipo | Descripción |
| :--- | :--- | :--- |
| `id` | `BIGINT (PK)` | Identificador único |
| `nombre` | `VARCHAR` | Nombre de la herramienta |
| `marca` | `VARCHAR` | Marca del producto |
| `categoria` | `VARCHAR` | Categoría (Manuales, Eléctricas, etc.) |
| `precio` | `DECIMAL` | Precio unitario |
| `stock` | `INTEGER` | Cantidad disponible |

#### Tabla: `usuarios`

| Campo | Tipo | Descripción |
| :--- | :--- | :--- |
| `id` | `BIGINT (PK)` | Identificador único |
| `nombre_usuario` | `VARCHAR (UNIQUE)` | Username para login |
| `password` | `VARCHAR` | Contraseña encriptada con BCrypt |
| `nombre_completo` | `VARCHAR` | Nombre completo del usuario |
| `rol` | `VARCHAR` | Rol (`ADMIN`, `USER`) |
| `activo` | `BOOLEAN` | Estado de la cuenta |

### Cambio entre H2 y MySQL

#### Desarrollo (H2 en memoria)
```properties
spring.datasource.url=jdbc:h2:mem:ferreteria
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

#### Producción (MySQL)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ferreteria_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=tu_password
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

---

## 🧪 Testing

Ejecutar tests:
```bash
.\mvnw.cmd test
```

Saltar tests en el build:
```bash
.\mvnw.cmd clean install -DskipTests
```

---

## 🔧 Comandos Maven Útiles

| Comando | Descripción |
| :--- | :--- |
| `mvn clean install` | Compila y empaqueta el proyecto |
| `mvn spring-boot:run` | Ejecuta la aplicación |
| `mvn test` | Ejecuta los tests |
| `mvn clean` | Limpia el directorio `target` |
| `mvn dependency:resolve` | Descarga todas las dependencias |

---

## 🐛 Troubleshooting

### Error: `"Table 'ferreteria_db.usuarios' doesn't exist"`
**Solución:** Cambiar `ddl-auto` a `update` en `application.properties`:
```properties
spring.jpa.hibernate.ddl-auto=update
```

### Error: `"Port 8080 already in use"`
**Solución:** Cerrar el proceso que usa el puerto:
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

### Error: `"Required parameter 'username' is not present"`
**Solución:** Verificar que los nombres de los campos en el formulario HTML coincidan con los `@RequestParam` del controller.

---

## 📚 Recursos Adicionales

- [Documentación de Spring Boot](https://docs.spring.io/spring-boot/index.html)
- [Documentación de Thymeleaf](https://www.thymeleaf.org/documentation.html)
- [Documentación de Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/)
- [Documentación de Docker](https://docs.docker.com/)
- [Bootstrap 5 Documentation](https://getbootstrap.com/docs/5.3/getting-started/introduction/)

---

## 👨‍💻 Autor

**Ariel Roberto Sebastian**
- 🐙 GitHub: [@SebaAri](https://github.com/SebaAri)
- 💼 LinkedIn: [arielrsebas](https://www.linkedin.com/in/arielrsebas)
- 🌐 Portafolio: [sebaari.github.io](https://sebaari.github.io)

---

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo [LICENSE](LICENSE) para más detalles.

---

<p align="center">
  <strong>Hecho con ❤️ usando Java y Spring Boot</strong>
</p>
<p align="center">
  <img src="https://img.shields.io/badge/Built_with-Spring_Boot-6DB33F?style=flat-square" alt="Built with Spring Boot">
  <img src="https://img.shields.io/badge/Code-Java-FF8C00?style=flat-square" alt="Code in Java">
</p>