---
type: tecnico
description: "Instrucciones completas de la skill `/do-code`."
tags: [noindex]
---

# /do-code

Contenido completo de `.opencode/skills/do-code/SKILL.md`, adaptado a la wiki.

## Índice

- [Subcomandos](#subcomandos)

## Subcomandos

### `impl <fichero-plan.md>`
- Lee las tareas pendientes (`- [ ]`) del archivo indicado (`plan_*.md` o `review.md`).
- Implementa cada tarea de forma secuencial y marca la casilla correspondiente como completada (`- [x]`).
- Ejecuta `mvn test` tras cada tarea e invoca los tests de `tests/` (`npm run test:api`, `npm run test:e2e`) al concluir la lista.

### `review`
- Lanza un **subagente revisor** en modo solo lectura con el contexto limpio.
- Compara el `diff` de la rama actual contra `develop` auditando el cumplimiento de la especificación/plan, las convenciones del steering (`backend.md`/`frontend.md`) y `k-calidad-codigo`.
- Escribe cada hallazgo como una tarea pendiente en `review.md` en la raíz del *worktree*, indicando la gravedad (`GRAVE` o `MEJORABLE`), la ubicación (`fichero:línea`), la regla incumplida y el coste técnico derivado.
