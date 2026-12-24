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

## 📊 Tablas principales

| Tabla | Descripción |
|-------|-------------|
| `empleados` | Datos personales y laborales de cada empleado (nombre, legajo, fecha de ingreso, sueldo). |
| `departamentos` | Áreas de la empresa (nombre, presupuesto, ubicación). |
| `cargos` | Puestos disponibles con su nivel jerárquico y salario base. |
| `historial_laboral` | Registro de cambios de puesto o departamento de cada empleado. |

## 👤 Autor

- **SebaAri** - Estudiante de Técnico Superior en Programación
- Repositorio completo: [code-lab](https://github.com/SebaAri/code-lab)
