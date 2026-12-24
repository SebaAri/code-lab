
---

## 📄 4. README para `PostgreSQL/Biblioteca`

```markdown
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

3. Conectarse a la base de datos y ejecutar el script:

bash

   psql -U postgres -d biblioteca -f Biblioteca.sql

  O desde pgAdmin: abrir el archivo Biblioteca.sql y ejecutarlo con F5.

## 👤 Autor
- **SebaAri** - Estudiante de [Técnico Superior en Programación]
- Repositorio: [code-lab](https://github.com/SebaAri/code-lab)
