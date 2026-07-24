# Plan de trabajo con GitHub

## Ramas

- `main`: version final estable.
- `develop`: integracion de funcionalidades terminadas.
- `feature/modelos-activos`: jerarquia Activo, Hardware, Periferico y LicenciaSoftware.
- `feature/sqlite-repository`: conexion, creacion de tabla y CRUD.
- `feature/interfaz-swing`: ventana, formulario y tabla.
- `feature/reportes-tests`: reportes, CSV y pruebas.
- `docs/uml-informe`: UML, informe y video.

## Flujo recomendado

```bash
git init
git add .
git commit -m "chore: crear estructura inicial del proyecto"
git branch -M main
git checkout -b develop
git checkout -b feature/modelos-activos
```

Al terminar cada funcionalidad:

```bash
git add .
git commit -m "feat: implementar jerarquia de activos"
git checkout develop
git merge feature/modelos-activos
git push origin develop
```

Antes de entregar:

```bash
git checkout main
git merge develop
git tag -a v1.0.0 -m "Entrega final Lab-Inventario"
git push origin main --tags
```

## Evidencias para el informe

- Captura del grafico de ramas.
- Captura del historial de commits.
- Captura de un pull request o merge.
- Enlace al repositorio.
- Captura de la estructura de carpetas.
