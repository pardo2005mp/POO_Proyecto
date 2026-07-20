# Guion para el video de 5 minutos

## 0:00 - 0:45 Contexto y problema

La carrera de Ingenieria utiliza computadores, perifericos y licencias en diferentes laboratorios. Cuando la informacion se maneja de forma separada, es dificil conocer el estado real de los equipos, su ubicacion y el costo aproximado de mantenimiento. Lab-Inventario centraliza estos datos en una aplicacion de escritorio.

## 0:45 - 1:30 Demostracion general

Mostrar la ventana principal, la tabla de activos y la busqueda. Registrar un activo, editarlo y eliminarlo. Indicar que todos los cambios se almacenan en SQLite mediante JDBC.

## 1:30 - 2:25 Programacion orientada a objetos

Explicar que `Activo` es una clase abstracta con los datos comunes. `Hardware`, `Periferico` y `LicenciaSoftware` heredan de ella. Cada subclase implementa su propio metodo `calcularCostoMantenimiento`. El controlador trabaja con referencias de tipo `Activo`, por lo cual se aplica herencia, abstraccion y polimorfismo.

## 2:25 - 3:35 Principios SOLID

SRP: los modelos, repositorios, servicios, controladores y vistas tienen responsabilidades separadas.

OCP: se pueden agregar nuevos tipos de activos sin cambiar el servicio de mantenimiento.

LSP: cualquier subclase de Activo puede enviarse al servicio y al controlador.

ISP: la lectura, escritura y generacion de reportes se separan en interfaces pequenas.

DIP: ActivoService depende de interfaces de repositorio y no de SQLiteActivoRepository.

## 3:35 - 4:15 Base de datos y reportes

Mostrar la tabla `activos`, explicar el uso de sentencias preparadas y abrir la pestana de reportes. Mostrar el resumen por tipo y el costo de mantenimiento por laboratorio. Exportar el inventario a CSV.

## 4:15 - 4:40 Pruebas y GitHub

Mostrar los tests en verde. Explicar que se probaron los calculos polimorficos, las validaciones y el CRUD de SQLite. Mostrar las ramas y los commits del repositorio.

## 4:40 - 5:00 Conclusiones

Lab-Inventario permite controlar los recursos tecnologicos y estimar costos de mantenimiento. La separacion por capas y los principios SOLID facilitan ampliar el sistema con nuevos tipos de activos o nuevas formas de almacenamiento sin rehacer toda la aplicacion.
