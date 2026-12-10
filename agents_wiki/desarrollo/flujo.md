---
type: tecnico
description: "Flujo de trabajo del proyecto: issues, especificación, implementación, revisión y Git."
---

# Flujo de trabajo

El proyecto sigue un desarrollo dirigido por especificaciones (SDD) con aprobación humana en cada fase. El trabajo se organiza por issues y cada issue se desarrolla en su propio worktree.

## 1. Issue y worktree

Se crea el issue con `/do-git-flow issue-create` y se inicia con `/do-git-flow issue-start N`, que crea la rama `<slug>-N` y el worktree hermano `../proveedores-wt-<slug>-<N>` y mueve la tarjeta a In Progress. La carpeta principal permanece en `develop` y limpia.

## 2. Especificación

 `/do-sdd spec create` genera `requirements.md`, `design.md` y `tasks.md` en `.kiro/specs/<slug>-N/` usando las plantillas de `.kiro/settings/templates/specs/` y el steering de `.kiro/steering/`, y se detiene para revisión humana.

## 3. Implementación

 `/do-sdd spec impl` ejecuta las tareas pendientes de `tasks.md`. Tras cada tarea se validan los tests de backend; al finalizar, se ejecutan los tests API/E2E en `tests/`.

## 4. Revisión y cierre

 `/do-code review` audita el diff contra `develop` con `k-calidad-codigo` y las convenciones de `.kiro/steering/`. Después, `/do-git-flow commit` agrupa y sube los cambios. El skill ahora soporta dos modos:

- **Modo `simple`**: Para cambios pequeños, trabajando directamente en `develop`. Los commits incluyen `type(#N)` y se sube a `origin/develop`.
- **Modo `complete`**: Para trabajos largos con issue branches y worktrees. Se crea la rama y worktree con `/do-git-flow issue-start N`. Los commits llevan solo la descripción y se sube la rama del issue. Al finalizar, `/do-git-flow issue-finish N` pasa los tests, hace squash merge en `develop`, cierra el issue y elimina el worktree.

## 5. Git

 `/do-git-flow` es el único propietario de Git. Ninguna otra skill hace commits, ramas, merges ni push. `develop` es la rama de integración y `main` la de producción; `publish` avanza `main` hasta `develop` con fast-forward.

## Temas de las skills

- [/do-sdd](do-sdd/TEMA.md): especificación e implementación del issue.
- [/do-code](do-code/TEMA.md): planes y revisión de calidad.
- [/do-git-flow](do-git-flow/TEMA.md): ramas, worktrees, commits y publicación.

Las `k-*` y las importadas de `agent-kit` se consultan en `.opencode/skills/`; la página [Skills](skills.md) dice cuál se usa para qué.