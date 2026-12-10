# AGENTS.md — Memoria y Reglas de Arquitectura del Agente

## 1. Visión General

Aplicación **Proveedores (Maderas del Turia)**: gestión de ventas de materias primas a fábricas de muebles con stock real restrictivo.

**Wiki**: `agents_wiki/` (OKF 0.3). Entrada: leer `index.md` y `wiki-read.md` antes de cualquier tarea.

## 2. Skills Principales

| Skill | Cuándo usar |
|-------|-------------|
| `/do-sdd` | Spec create/impl del issue |
| `/do-code` | Implementar plan + revisar calidad |
| `/do-git-flow` | **Flujo Git principal**: issue-create → issue-start → commit → issue-finish → publish/bajar/subir. Modo simple (sobre `develop`) o completo (con issue branches y worktrees). **Es el skill por defecto** para el proyecto Proveedores (Maderas del Turia). |
| `/do-git-commit` | **Skills logongas**: Commitear cambios agrupados por intención. Modo `simple` (crea issue + commit con `type(#N)` + push + close) o `completo` (commits sin tipo/#N en rama de issue). **Úsalo cuando el flujo estándar del kit así lo requiera**. |
| `/do-git-issue-create` | **Skills logongas**: Crear issue nuevo y rama/worktree asociada. Desde `develop`, pide descripción, tipo y título; crea `issue_<nnn>_<slug>` y su worktree `../<repo>-wt-issue_<nnn>_<slug>`. **Úsalo** para empezar a trabajar en un issue nuevo con el estándar agente-kit. |
| `/do-git-issue-close` | **Skills logongas**: Cerrar issue y llevar cambios a `develop` con squash. Busca el worktree por número, junta commits, push a `develop`, cierra issue y borra worktree/rama. **Úsalo** para terminar el trabajo de un issue. |
| `/k-wiki` | Documentación del proyecto - cargar SIEMPRE antes de crear/cambiar algo. |

**Skills del kit**: `k-calidad-código` (calidad), `k-convenciones-backend` (delega en `.kiro/steering/backend.md`), `k-convenciones-frontend` (delega en `.kiro/steering/frontend.md`).

**Importadas**: `global/k-wiki` (wiki); resto bajo petición per issue.

---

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

- **`do-git-flow`**: Tareas cotidianas del proyecto Proveedores, operaciones que tocan plantillas `.kiro/`, steering, specs del proyecto. Flujo completo integrado.
- **`do-git-commit` / `do-git-issue-*`**: Cuando el profesor indique usar skills logongas, ejercicios estándar agente-kit, o cuando quieras el flujo modular (crear issue, commitear, cerrar issues como pasos separados).

### Nota de compatibilidad

Puedes alternar entre ambos workflows en el mismo proyecto. El modo `do-git-flow` es el default; las skills logongas están disponibles como complemento cuando se necesite el estándar agente-kit. Ambas usan `git worktree` pero con convenciones ligeramente diferentes (consulta la sección 2b para detalles).

---

## 3. Reglas Clave

- **Wiki**: actualiza página por página, issue por issue (ADR-03). No hace `git pull`; usa `git fetch --prune` + `git merge --ff-only`.
- **Git**: `/do-git-flow` es el skill Git principal para el proyecto Proveedores. Skills logongas son complementarias y se usan cuando el flujo estándar del kit así lo requiere.
- **Steering**: `.kiro/steering/backend.md` y `.kiro/steering/frontend.md` son la fuente de verdad.
- **`agents.config.json`**: Conveniente crear en la raíz para que las skills logongas detecten GitHub/GitLab y la rama principal (`develop` por defecto).

**Nota**: Puedes usar ambos workflows en el mismo proyecto. `do-git-flow` es el default para tareas del proyecto; las skills logongas se usan cuando el flujo de trabajo estándar del kit así lo requiera.