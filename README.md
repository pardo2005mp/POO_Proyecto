<div align="center">

# Sistema de Gestión de Activos de Laboratorio (Lab-Inventario)

### Sistema de Gestión de Activos de Laboratorio

Aplicación de escritorio desarrollada en **Java** para registrar, consultar y administrar los activos tecnológicos de los laboratorios de la UTPL.

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Proyecto-C71A36?logo=apachemaven&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-JDBC-003B57?logo=sqlite&logoColor=white)
![Swing](https://img.shields.io/badge/Interfaz-Java%20Swing-5382A1)
![JUnit](https://img.shields.io/badge/Pruebas-JUnit%205-25A162?logo=junit5&logoColor=white)
![Estado](https://img.shields.io/badge/Estado-Finalizado-success)

</div>

---

## 📌 Descripción

**Lab-Inventario** es un sistema de escritorio que permite gestionar hardware, periféricos y licencias de software pertenecientes a los laboratorios de la UTPL.

La aplicación fue desarrollada aplicando:

- Arquitectura **MVC**.
- Principios **SOLID**.
- Programación Orientada a Objetos.
- Herencia y polimorfismo.
- Persistencia con **JDBC y SQLite**.
- Interfaz gráfica con **Java Swing**.
- Pruebas unitarias con **JUnit 5**.
- Control de versiones mediante **Git y GitHub**.

---

## ✨ Funciones principales

- Registrar nuevos activos.
- Listar los activos almacenados.
- Buscar activos por sus datos principales.
- Editar la información de un activo.
- Eliminar registros.
- Gestionar hardware, periféricos y licencias de software.
- Calcular automáticamente el costo de mantenimiento preventivo.
- Mostrar reportes por tipo de activo y laboratorio.
- Exportar el inventario a un archivo CSV.
- Guardar toda la información en una base de datos SQLite.
- Validar el funcionamiento mediante pruebas unitarias.

---

## 🧱 Arquitectura del sistema

El proyecto utiliza MVC junto con capas de servicio y repositorio para mantener separadas las responsabilidades.

```text
Usuario
   ↓
Vista Swing
   ↓
Controlador
   ↓
Servicios
   ↓
Interfaces de repositorio
   ↓
SQLite mediante JDBC
```

| Capa | Responsabilidad |
|---|---|
| `model` | Entidades, herencia y lógica polimórfica |
| `repository` | Interfaces de acceso a datos |
| `repository.sqlite` | Implementación de persistencia con JDBC y SQLite |
| `service` | Reglas del negocio y validaciones |
| `controller` | Comunicación entre la vista y los servicios |
| `view` | Ventanas y formularios desarrollados con Swing |
| `app` | Configuración e inicio de la aplicación |

---

## 🧩 Aplicación de los principios SOLID

| Principio | Aplicación en Lab-Inventario |
|---|---|
| **S — Responsabilidad única** | Modelos, repositorios, servicios, controlador y vista están separados |
| **O — Abierto/Cerrado** | Se pueden agregar nuevos tipos de activos sin modificar la lógica existente |
| **L — Sustitución de Liskov** | Hardware, periféricos y licencias pueden utilizarse como objetos `Activo` |
| **I — Segregación de interfaces** | Se utilizan interfaces específicas para las operaciones de persistencia |
| **D — Inversión de dependencias** | Los controladores y servicios dependen de abstracciones, no directamente de SQLite |

---

## 🧮 Cálculo de mantenimiento

Cada tipo de activo implementa su propia fórmula mediante el método:

```java
calcularCostoMantenimiento()
```

| Tipo de activo | Fórmula aplicada |
|---|---|
| **Hardware** | 8 % del valor de compra + 0,50 por cada GB de memoria |
| **Periférico** | 5 % del valor de compra |
| **Licencia de software** | 12 % del valor de compra + 2,00 por cada usuario |

Los servicios trabajan con la clase abstracta `Activo`. Gracias al polimorfismo, es posible agregar nuevos tipos sin cambiar la lógica general de mantenimiento.

---

## 📂 Estructura del repositorio

```text
Lab-Inventario/
├── Informe/
│   ├── Informe_Lab_Inventario.docx
│   └── Informe_Lab_Inventario.pdf
│
├── Modelado_UML/
│   ├── LabInventarioUML.dia
│   └── LabInventarioUML.png
│
├── Solucion_Codigo/
│   └── Lab-Inventario/
│       ├── database/
│       │   └── lab_inventario.db
│       ├── src/
│       │   ├── main/
│       │   └── test/
│       └── pom.xml
│
├── Varios/
│   ├── evidencias/
│
├── .gitignore
└── README.md
```

---

## 🛠️ Tecnologías utilizadas

- Java 17
- Java Swing
- Apache Maven
- SQLite
- JDBC
- JUnit 5
- Git
- GitHub
- Dia para el modelado UML

---

## ▶️ Ejecución en NetBeans

1. Abrir NetBeans.
2. Seleccionar **File → Open Project**.
3. Abrir la carpeta:

```text
Solucion_Codigo/Lab-Inventario
```

4. Esperar a que Maven descargue las dependencias.
5. Ejecutar la clase:

```text
ec.edu.utpl.labinventario.app.App
```

La base de datos se crea o utiliza automáticamente en:

```text
database/lab_inventario.db
```

---

## 💻 Ejecución local

### Windows

```bat
scripts\ejecutar_app.bat
```

### Linux

```bash
bash scripts/ejecutar_app.sh
```

---

## ✅ Pruebas

### Con Maven

```bash
mvn test
```

### Pruebas locales en Windows

```bat
scripts\ejecutar_tests_locales.bat
```

### Pruebas locales en Linux

```bash
bash scripts/ejecutar_tests_locales.sh
```

Las pruebas verifican:

- Fórmulas de mantenimiento.
- Polimorfismo de los tipos de activo.
- Validaciones del servicio.
- Operaciones CRUD.
- Persistencia en SQLite.
- Correcto funcionamiento de reportes.

---

## 🌿 Flujo de trabajo con GitHub

| Rama | Contenido |
|---|---|
| `main` | Versión estable y final del proyecto |
| `develop` | Integración de las funcionalidades |
| `feature/modelos-activos` | Modelos, herencia y polimorfismo |
| `feature/sqlite-repository` | Persistencia, conexión y CRUD con SQLite |
| `feature/servicios-controladores` | Servicios, interfaces y controladores |
| `feature/interfaz-swing` | Ventana principal y formularios |
| `feature/reportes-tests` | Reportes, exportación CSV y pruebas |
| `docs/uml-informe` | UML, informe y documentación |
| `docs/entrega-final` | Ajustes finales de la entrega |

Las funcionalidades fueron desarrolladas en ramas independientes y posteriormente integradas mediante **merge** hacia `develop` y `main`.

---

## 📝 Historial de commits principales

```text
chore: crear estructura inicial del proyecto
feat: implementar jerarquia de activos
feat: agregar persistencia sqlite con jdbc
feat: implementar servicios y controladores
feat: crear interfaz grafica para el crud
feat: agregar reportes y exportacion csv
test: agregar pruebas unitarias
docs: agregar uml informe y guion del video
docs: actualizar entrega final y documentacion del proyecto
```

---

## 📦 Entregables

- Código fuente del sistema.
- Base de datos SQLite.
- CRUD completo de activos.
- Diagrama de clases UML.
- Informe del proyecto.
- Reportes generados.
- Evidencias de pruebas unitarias.
- Historial de ramas, commits y merges.
- Video de exposición.

---

<div align="center">

### Proyecto académico — Programación Orientada a Objetos

Desarrollado para demostrar la aplicación de **POO, SOLID, MVC, JDBC, SQLite y GitHub** en una solución funcional de escritorio.

</div>
