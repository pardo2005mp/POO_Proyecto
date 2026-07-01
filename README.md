# Lab-Inventario

Sistema de escritorio en Java para gestionar activos de laboratorio de la UTPL. La solucion aplica MVC, principios SOLID, JDBC, SQLite, polimorfismo, reportes y pruebas unitarias.

## Funciones principales

- Registrar, listar, buscar, editar y eliminar activos.
- Gestionar Hardware, Perifericos y Licencias de software.
- Calcular automaticamente el costo de mantenimiento preventivo.
- Mostrar reportes por tipo y laboratorio.
- Exportar el inventario a CSV.
- Guardar toda la informacion en SQLite.

## Estructura

- `Modelado_UML`: archivo fuente DIA, imagen PNG y archivo DOT.
- `Solucion_Codigo/Lab-Inventario`: proyecto Java Maven.
- `Informe`: informe base del proyecto.
- `Varios`: guion del video, plan de GitHub y evidencias.

## Arquitectura

- `model`: entidades y logica polimorfica.
- `repository`: abstracciones de persistencia.
- `repository.sqlite`: implementacion JDBC y SQLite.
- `service`: reglas del negocio.
- `controller`: comunicacion entre vista y servicios.
- `view`: interfaz grafica Swing.
- `app`: configuracion e inicio del sistema.

## Calculo de mantenimiento

- Hardware: 8 por ciento del valor de compra mas 0.50 por cada GB de memoria.
- Periferico: 5 por ciento del valor de compra.
- LicenciaSoftware: 12 por ciento del valor de compra mas 2.00 por usuario.

Los servicios trabajan con la clase abstracta `Activo`. Por eso un nuevo tipo puede agregarse sin cambiar la logica de mantenimiento existente.

## Ejecucion en NetBeans

1. Abrir la carpeta `Solucion_Codigo/Lab-Inventario` como proyecto Maven.
2. Esperar la descarga de dependencias.
3. Ejecutar la clase `ec.edu.utpl.labinventario.app.App`.
4. La base se crea automaticamente en `database/lab_inventario.db`.

## Ejecucion local sin Maven

En Linux:

```bash
bash scripts/ejecutar_app.sh
```

En Windows:

```bat
scripts\ejecutar_app.bat
```

## Pruebas

Con Maven:

```bash
mvn test
```

Pruebas locales incluidas:

```bash
bash scripts/ejecutar_tests_locales.sh
```

## Ramas recomendadas

- `main`: entregas estables.
- `develop`: integracion del proyecto.
- `feature/modelos-activos`: modelos y polimorfismo.
- `feature/sqlite-repository`: persistencia y CRUD.
- `feature/interfaz-swing`: vista y controladores.
- `feature/reportes-tests`: reportes y pruebas.
- `docs/uml-informe`: UML, informe y video.

## Commits recomendados

1. `chore: crear estructura inicial del proyecto`
2. `feat: implementar jerarquia de activos`
3. `feat: agregar persistencia sqlite con jdbc`
4. `feat: implementar servicios y controladores`
5. `feat: crear interfaz grafica para el crud`
6. `feat: agregar reportes y exportacion csv`
7. `test: agregar pruebas unitarias`
8. `docs: agregar uml informe y guion del video`
