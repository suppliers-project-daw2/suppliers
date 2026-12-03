---
type: tecnico
description: "Flujo de trabajo del proyecto: issues, especificación, implementación, revisión y Git."
---

# Flujo de trabajo

El proyecto sigue un desarrollo dirigido por especificaciones (SDD) con aprobación humana en cada fase. El trabajo se organiza por issues y cada issue se desarrolla en su propio worktree.

## 1. Issue y worktree

Se crea el issue con `/do-git-flow issue-create` y se inicia con `/do-git-flow issue-start N`, que crea la rama `<slug>-N` y el worktree hermano `../proveedores-wt-<slug>-<N>` y mueve la tarjeta a In Progress. La carpeta principal permanece en `develop` y limpia.

## 2. Especificación

`/do-sdd spec create` encadena `kiro-spec-init`, `kiro-spec-requirements`, `kiro-spec-design` y `kiro-spec-tasks`. Genera requisitos, diseño y tareas en `.kiro/specs/<slug>-N/` y se detiene para revisión humana.

## 3. Implementación

`/do-sdd spec impl` invoca `kiro-impl` sobre las tareas pendientes. Cada tarea se implementa con TDD, se revisa con `kiro-review` y se verifica con `kiro-verify-completion`; si algo se bloquea, interviene `kiro-debug`. Al terminar, `kiro-validate-impl` valida la integración de la spec.

## 4. Revisión y cierre

`/do-code review` audita el diff contra `develop` con `k-calidad-codigo` y las convenciones de `.kiro/steering/`. Después, `/do-git-flow commit` agrupa y sube los cambios, y `/do-git-flow issue-finish N` pasa los tests, hace squash merge en `develop`, cierra el issue y elimina el worktree.

## 5. Git

`/do-git-flow` es el único propietario de Git. Ninguna otra skill hace commits, ramas, merges ni push. `develop` es la rama de integración y `main` la de producción; `publish` avanza `main` hasta `develop` con fast-forward.

## Temas de las skills

- [/do-sdd](do-sdd/TEMA.md): especificación e implementación del issue.
- [/do-code](do-code/TEMA.md): planes y revisión de calidad.
- [/do-git-flow](do-git-flow/TEMA.md): ramas, worktrees, commits y publicación.
- [k-calidad-codigo](k-calidad-codigo/TEMA.md): criterios de calidad de código.
- [k-convenciones-backend](k-convenciones-backend/TEMA.md): convenciones del backend.
- [k-convenciones-frontend](k-convenciones-frontend/TEMA.md): convenciones del frontend.
- [Skills de Kiro](kiro-spec-init/TEMA.md): la cadena de especificación, implementación y validación.
