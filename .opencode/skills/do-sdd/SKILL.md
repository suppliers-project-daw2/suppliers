---
name: do-sdd
description: Especificar e implementar el issue del worktree actual. Subcomandos: "spec create" (requisitos, diseño y tareas en .kiro/specs/slug-N/) y "spec impl" (implementa las tareas pendientes).
allowed-tools: Bash(gh issue view *), Bash(git branch *), Bash(mvn *), Bash(npm run *), Read, Write, Edit, Skill
---

# Skill /do-sdd

## Subcomandos

### `spec create`
- Obtiene el número del issue activo leyendo el nombre de la rama en el *worktree*.
- Lee la información del issue mediante GitHub CLI (`gh issue view N`).
- Genera la especificación en `.kiro/specs/<slug>-N/` usando las plantillas de `.kiro/settings/templates/specs/` y el contexto de `.kiro/steering/`:
  1. `requirements.md`: requisitos y criterios de aceptación comprobables, incluyendo casos de error.
  2. `design.md`: diseño técnico alineado con la arquitectura y convenciones del steering.
  3. `tasks.md`: lista secuencial de tareas pequeñas y verificables.
- Guarda los tres archivos y se detiene para la revisión humana.

### `spec impl`
- Ejecuta las tareas pendientes (`- [ ]`) en `.kiro/specs/<slug>-N/tasks.md`.
- No realiza commits automáticos de Git por cada tarea.
- Tras cada tarea ejecutada, lanza `mvn test` en `backend/` (unitarios y ArchUnit) y marca la tarea como hecha.
- Al finalizar la totalidad de las tareas, ejecuta `npm run test:api` y `npm run test:e2e` en `tests/`.
- Si un test falla, arregla el código de la aplicación y vuelve a probar.