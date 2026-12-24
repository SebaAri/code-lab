# 📚 Base de Datos: Biblioteca

## 📌 Descripción
Base de datos relacional diseñada para la gestión de una biblioteca. Permite administrar libros, autores, socios y préstamos.

## ⚙️ Tecnologías
- **Motor:** PostgreSQL
- **Herramienta:** pgAdmin / psql

## 📂 Archivos incluidos
| Archivo | Descripción |
|---------|-------------|
| `Biblioteca.sql` | Script completo con la creación de tablas e inserción de datos. |

## 🚀 Cómo importar la base de datos
1. Abrir pgAdmin o la consola `psql`.
2. Crear la base de datos:
   ```sql
   CREATE DATABASE biblioteca;

3. Conectarse a la base de datos y ejecutar el script desde la terminal:
   ```bash
   psql -U postgres -d biblioteca -f Biblioteca.sql

## 📊 Tablas principales
| Tabla | Descripción |
|-------|-------------|
| `libros` | Catálogo de libros (ISBN, título, año, cantidad de ejemplares). |
| `autores` | Datos de los autores (nombre, nacionalidad, biografía breve). |
| `socios` | Registro de socios de la biblioteca (nombre, dirección, fecha de alta). |
| `prestamos` | Historial de préstamos (fecha de retiro, fecha de devolución, estado). |

## 👤 Autor
- **SebaAri** - Estudiante de Técnico Superior en Programación
- Repositorio: [code-lab](https://github.com/SebaAri/code-lab)
