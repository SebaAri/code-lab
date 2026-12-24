## 📄 2. README para `MySQL/Empleados`

```markdown
# 👔 Base de Datos: Empleados

## 📌 Descripción
Base de datos relacional para la gestión de empleados de una empresa. Modela la estructura organizacional, departamentos y datos laborales.

## ⚙️ Tecnologías
- **Motor:** MySQL
- **Herramienta:** MySQL Workbench / Consola MySQL

## 📂 Archivos incluidos
| Archivo | Descripción |
|---------|-------------|
| `create_tables_empl.sql` | Script DDL para crear las tablas de empleados y departamentos. |
| `insert_data_empl.sql` | Script DML con datos de prueba de empleados. |

## 🚀 Cómo importar la base de datos
1. Abrir MySQL Workbench o la consola de MySQL.
2. Crear la base de datos:
   ```sql
   CREATE DATABASE empleados;
   USE empleados;


3. Ejecutar los scripts en orden:

sql

   SOURCE create_tables_empl.sql;
   SOURCE insert_data_empl.sql;

## 👤 Autor
- **SebaAri** - Estudiante de [Técnico Superior en Programación]
- Repositorio completo: [code-lab](https://github.com/SebaAri/code-lab)
   
