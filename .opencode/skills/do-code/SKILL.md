---
name: do-code
description: Implementación guiada por plan y revisión de calidad de código en el issue actual. Subcomandos: "impl <plan.md>" y "review".
allowed-tools: Bash(mvn *), Bash(npm run *), Bash(git diff *), Read, Write, Edit, Agent
---

# Skill /do-code

## Subcomandos

### `impl <fichero-plan.md>`
- Lee las tareas pendientes (`- [ ]`) del archivo indicado (`plan_*.md` o `review.md`) [28, 30].
- Implementa cada tarea de forma secuencial y marca la casilla correspondiente como completada (`- [x]`) [28, 29].
- Ejecuta `mvn test` tras cada tarea e invoca los tests de `tests/` (`npm run test:api`, `npm run test:e2e`) al concluir la lista [28, 30].

### `review`
- Lanza un **subagente revisor** en modo solo lectura con el contexto limpio [31, 32].
- Compara el `diff` de la rama actual contra `develop` auditando el cumplimiento de la especificación/plan, las convenciones del steering (`backend.md`/`frontend.md`) y `k-calidad-codigo` [33].
- Escribe cada hallazgo como una tarea pendiente en `review.md` en la raíz del *worktree*, indicando la gravedad (`GRAVE` o `MEJORABLE`), la ubicación (`fichero:línea`), la regla incumplida y el coste técnico derivado [32, 34, 35].