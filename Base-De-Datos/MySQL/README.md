# 🏫 Base de Datos: Colegio

## 📌 Descripción
Base de datos relacional diseñada para la gestión de una institución educativa. Permite administrar información de alumnos, materias, profesores y sus relaciones.

## ⚙️ Tecnologías
- **Motor:** MySQL
- **Herramienta:** MySQL Workbench / Consola MySQL

## 📂 Archivos incluidos
| Archivo | Descripción |
|---------|-------------|
| `create_tables.sql` | Script DDL para crear la estructura de tablas (CREATE TABLE). |
| `insert_data.sql` | Script DML con datos de prueba para poblar las tablas (INSERT INTO). |
| `queries.sql` | Consultas SQL de ejemplo (SELECT, JOIN, filtros, agrupamientos). |

## 🚀 Cómo importar la base de datos
1. Abrir MySQL Workbench o la consola de MySQL.
2. Crear la base de datos:
   ```sql
   CREATE DATABASE colegio;
   USE colegio;

3. Ejecutar los scripts en orden:
sql

   SOURCE create_tables.sql;
   SOURCE insert_data.sql;

4. Probar las consultas del archivo queries.sql

---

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

---

## 📄 3. README para `MySQL/prueba2`

```markdown
# 🧪 Base de Datos: prueba2

## 📌 Descripción
Base de datos de prueba para experimentar con estructuras de tablas y consultas SQL básicas en MySQL.

## ⚙️ Tecnologías
- **Motor:** MySQL

## 📂 Archivos incluidos
| Archivo | Descripción |
|---------|-------------|
| `t_prueba.sql` | Script SQL con la creación de tablas y/o datos de prueba. |

## 🚀 Cómo importar
1. Abrir MySQL Workbench o la consola de MySQL.
2. Crear la base de datos:
   ```sql
   CREATE DATABASE prueba2;
   USE prueba2;

3. Ejecutar el script:

sql

   SOURCE t_prueba.sql;


   

   

   
