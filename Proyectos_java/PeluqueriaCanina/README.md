# 🐶 Peluquería Canina

Aplicación de escritorio desarrollada en **Java** (proyecto NetBeans / Apache Ant) orientada a la gestión integral de una peluquería canina, permitiendo administrar clientes (dueños), mascotas y turnos o servicios de forma ordenada.

> Parte del repositorio **code-lab** — Trayecto: `Proyectos_java / PeluqueriaCanina`

---

## 📋 Descripción

**Peluquería Canina** es un proyecto práctico de programación en Java diseñado para aplicar conceptos de Programación Orientada a Objetos (POO), arquitectura por capas y construcción de aplicaciones de escritorio con interfaz gráfica en NetBeans.

---

## ✨ Características

- ✅ Gestión de registros de mascotas y datos de sus dueños
- ✅ Interfaz gráfica de escritorio desarrollada en Java (Swing / NetBeans IDE)
- ✅ Organización modular del código fuente (`src/`)
- ✅ Recursos visuales e íconos centralizados (`assets/`)
- ✅ Dependencias y librerías externas gestionadas en `lib/`
- ✅ Configuración lista para compilar y ejecutar con Apache Ant (`build.xml`)

---

## 📁 Estructura del proyecto

```text
PeluqueriaCanina/
├── assets/         # Recursos gráficos, imágenes e íconos de la aplicación
├── lib/            # Librerías y dependencias externas (.jar)
├── nbproject/      # Archivos de configuración interna de NetBeans
├── src/            # Código fuente en Java (clases, lógica e interfaz gráfica)
├── .gitignore      # Exclusiones de archivos para Git
├── build.xml       # Script de compilación y construcción (Apache Ant)
└── manifest.mf     # Archivo de manifiesto para la generación del .jar
```

---

## ⚙️ Requisitos previos

- **Java JDK** (versión 8 o superior)
- **Apache NetBeans IDE** (recomendado) o cualquier IDE compatible con proyectos Ant
- **Git** (opcional, para clonar el repositorio)

---

## 🚀 Cómo ejecutar el proyecto

### Opción 1: Desde Apache NetBeans (Recomendado)

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/SebaAri/code-lab.git
   ```

2. Abrir **Apache NetBeans**.
3. Ir a **File > Open Project...** y seleccionar la carpeta:

   ```text
   code-lab/Proyectos_java/PeluqueriaCanina
   ```

4. Esperar a que el IDE cargue las librerías de la carpeta `lib/`.
5. Presionar **F6** o hacer clic en el botón **Run Project** (▶️) para compilar y ejecutar la aplicación.

### Opción 2: Desde la terminal con Apache Ant

1. Acceder a la carpeta del proyecto:

   ```bash
   cd code-lab/Proyectos_java/PeluqueriaCanina
   ```

2. Compilar y ejecutar:

   ```bash
   ant run
   ```

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso |
| :--- | :--- |
| **Java** | Lenguaje principal y lógica de negocio |
| **Apache NetBeans** | Entorno de desarrollo (IDE) y diseño de interfaz |
| **Apache Ant** | Automatización de compilación y empaquetado (`build.xml`) |
| **Git / GitHub** | Control de versiones |

---

## 📌 Próximas mejoras

- [ ] Validar campos obligatorios en los formularios de carga y edición
- [ ] Agregar filtros de búsqueda por nombre de mascota o dueño
- [ ] Incorporar exportación de comprobantes o listados
- [ ] Mejorar el diseño visual de las pantallas

---

## 👤 Autor

- **SebaAri** — Estudiante de Técnico Superior en Programación
- Repositorio completo: [code-lab](https://github.com/SebaAri/code-lab)
