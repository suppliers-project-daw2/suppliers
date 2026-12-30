# Wiki de Proveedores (Maderas del Turia)

Resumen del proyecto de gestión de ventas de materias primas a fábricas de muebles con stock real restrictivo.

## Dominio

- [Glosario](dominio/glosario.md) — Lista de palabras del dominio del proyecto
- [Comun](comun/compilar-y-arrancar.md) — Instrucciones de compilación y arranque del proyecto, y reorganización de skills

## Front

- [Componente](front/componente/TEMA.md) — Tema de componentes de front

## Back

- [Servicio](back/servicio/TEMA.md) — Tema de servicios back

## 3. Consolidación de documentación

### Lectura recomendada al iniciar cualquier tarea

Antes de escribir o modificar cualquier cosa, es obligatorio leer:

- `agents_wiki/index.md` — Índice y qué contiene cada página
- `agents_wiki/wiki-read.md` — Reglas para leer la wiki correctamente

### 3.1. Consolidación de README

Tras la tarea `issue_19_actualizar_readme_corregir_estructura_carpetas`:

- Se eliminaron 3 archivos README redundantes: `README_REFACTORIZACION.md`, `backend/README.md`, `frontend/README.md`
- Se unificó toda la documentación en un único `README.md` en la raíz del repositorio
- El nuevo `README.md` refleja el estado actual del proyecto: Angular 17, Spring Boot 4.1.2, estructura monorepo
- Skills activas: `angular-developer` y `java-spring-framework` (desde `.opencode/skills/`)
- Skills específicas del proyecto eliminadas tras refactorización: `do-code`, `do-sdd`, `k-calidad-código`, `k-convenciones-backend`, `k-convenciones-frontend`, `do-git-flow`

### 3.2. Actualización de AGENTS.md

- Se quitaron todas las referencias a directorio `.kiro/` (ya no existen en la estructura actual)
- Se añadieron skills activas del proyecto: `angular-developer` y `java-spring-framework` (desde `.opencode/skills/`)
- Se documentó la refactorización de skills: las skills específicas del proyecto fueron eliminadas y sustituidas por skills estándar del agente-kit
- Se mantiene la sección de combinación de workflows nativo (`do-git-flow`) vs logongas (`do-git-commit`, `do-git-issue-*`)

## 4. Habilidades activas

Skills tecnológicas activas (`.opencode/skills/`):

- `angular-developer` — Guía de Angular, componentes, servicios, HTTP, signals, routing, pruebas, CLI
- `java-spring-framework` — Arquitectura Java 25, Spring Boot 4.x, Spring Modulith, JPA 3.2, R2DBC, WebFlux, Security 7, GraalVM native images, patrón matching, JSpecify nulo

Skills importadas del kit agente-kit se cargan solo cuando el issue lo necesita. Skills específicas del proyecto eliminadas (do-code, do-sdd, k-calidad-código, k-convenciones-backend, k-convenciones-frontend, do-git-flow).

---
*Última actualización: 30 de diciembre de 2026, tras la consolidación de README y AGENTS.md*