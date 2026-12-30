# AGENTS.md — Memoria y Reglas de Arquitectura del Agente

## 1. Visión General

Aplicación **Proveedores (Maderas del Turia)**: gestión de ventas de materias primas a fábricas de muebles con **stock real restrictivo**, desarrollada en la 2ª evaluación del ciclo de Desarrollo de Aplicaciones Web (DAW2).

**Wiki**: `agents_wiki/` (OKF 0.3). Entrada: leer `index.md` y `wiki-read.md` antes de cualquier tarea.

## 2. Skills Principales

| Skill | Cuándo usar |
|-------|-------------|
| `/do-sdd` | spec create / spec impl — genera requisitos, diseño y tareas |
| `/do-code` | Implementación: ejecuta tareas pendientes; lanza tests de backend |
| `/do-git-flow` | **Único responsable de Git**: issue-create, issue-start, update, commit, issue-finish, publish, bajar, subir |
| `/do-git-commit` | Commitear cambios agrupados por intención (modo simple sobre `develop`) |
| `/do-git-issue-create` | Crear issue nuevo y rama/worktree asociada desde `develop` |
| `/do-git-issue-close` | Cerrar issue y fusionar a `develop` con squash; borra worktree/rama |
| `/k-wiki` | Documentación del proyecto — cargar SIEMPRE antes de crear/cambiar algo |

**Skills del kit**: `k-calidad-código`, `k-convenciones-backend`, `k-convenciones-frontend`.

**Importada de agent-kit**: `global/k-wiki` (leer y escribir la wiki). El resto de skills del kit (Angular, Java, Playwright, planes) se importa solo cuando el issue lo necesite.

**Skills activas del proyecto**: `angular-developer` y `java-spring-framework` (desde `.opencode/skills/`). Tras la refactorización, las skills específicas del proyecto (do-code, do-sdd, k-calidad-código, k-convenciones-backend, k-convenciones-frontend, do-git-flow) han sido eliminadas y sustituidas por las skills estándar del agente-kit.

## 2b. Cómo combinar ambos workflows

### Flujo recomendado (híbrido)

1. **Empezar con `do-git-flow`**: Para la mayoría de tareas del proyecto Proveedores, usa el skill nativo (`issue-create`, `issue-start`, `commit`, `issue-finish`, `publish`, `bajar`, `subir`). Está adaptado al dominio (materias primas, fábricas muebles, stock restrictivo).

2. **Incorporar skills logongas cuando**: El profesor te indique usar skills de logongas/agent-kit, o cuando trabajes en un contexto que siga ese estándar.

3. **Combinación práctica**:
   - **Para feature nueva**: Puedes empezar con `do-git-flow issue-start N` (flujo nativo), o con `do-git-issue-create` (estándar logongas). Ambos crean issue + rama + worktree.
   - **Para commitear**: En el worktree, `/do-git-flow commit` agrupa por intención y usa `type(#N)`. O usa `/do-git-commit` (logongas) que hace lo mismo pero con integración gh/glab.
   - **Para cerrar**: `/do-git-flow issue-finish N` (nativo, cierra y borra worktree), o `/do-git-issue-close` (logongas, squash a develop + close + delete).

### Diferencias clave

| Aspecto | `do-git-flow` (nativo) | `do-git-commit` / `do-git-issue-*` (logongas) |
|---------|------------------------|-----------------------------------------------|
| **Propósito** | Proyectos Proveedores (Maderas del Turia) | Estándar agente-kit general |
| **Issue handling** | Integrado: create→start→commit→finish→close | Separado: create→work→close (skills distintas) |
| **Commit format** | `type(#N): título` (deducción automática) | `type(#N): título` o descripción sin tipo/#N |
| **Worktree convención** | `<repo>-wt-<slug>-N` | `../<repo>-wt-issue_<N>_<title>` |
| **Modo simple vs completo** | Soportado nativamente | Soportado en ambas, con matices |

### Cuándo usar cada uno

- **`do-git-flow`**: Tareas cotidianas del proyecto Proveedores, operaciones del proyecto. Flujo completo integrado.
- **`do-git-commit` / `do-git-issue-*`**: Cuando el profesor indique usar skills logongas, ejercicios estándar agente-kit, o cuando quieras el flujo modular.

### Nota de compatibilidad

Puedes alternar entre ambos workflows en el mismo proyecto. El modo `do-git-flow` es el default; las skills logongas están disponibles como complemento cuando se necesite el estándar agente-kit.

## 3. Reglas Clave

- **Wiki**: actualiza página por página, issue por issue (ADR-03). No hace `git pull`; usa `git fetch --prune` + `git merge --ff-only`.
- **Git**: `/do-git-flow` es el skill Git principal para el proyecto Proveedores. Skills logongas son complementarias y se usan cuando el flujo estándar del kit así lo requiere.
- **Steering**: steering y specs del proyecto son la fuente de verdad.
- **`agents.config.json`**: Conveniente crear en la raíz para que las skills logongas detecten GitHub/GitLab y la rama principal (`develop` por defecto).

**Nota**: Puedes usar ambos workflows en el mismo proyecto. `do-git-flow` es el default para tareas del proyecto; las skills logongas se usan cuando el flujo de trabajo estándar del kit así lo requiera.