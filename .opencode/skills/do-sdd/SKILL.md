---
name: do-sdd
description: Especificar e implementar el issue del worktree actual con cc-sdd. Subcomandos: "spec create" (requisitos, diseño y tareas en .kiro/specs/slug-N/) y "spec impl" (implementa las tareas pendientes).
allowed-tools: Bash(gh issue view *), Bash(git branch *), Bash(mvn *), Bash(npm run *), Read, Write, Edit, Skill
---

# Skill /do-sdd

## Subcomandos

### `spec create`
- Obtiene el número del issue activo leyendo el nombre de la rama en el *worktree*.
- Lee la información del issue mediante GitHub CLI (`gh issue view N`).
- Encadena las cuatro fases de `cc-sdd` [25]:
  1. `/kiro-spec-init`: Inicializa el borrador.
  2. `/kiro-spec-requirements`: Redacta requisitos y criterios de aceptación comprobables con casos de error.
  3. `/kiro-spec-design -y`: Genera el diseño técnico leyendo previamente la arquitectura en `.kiro/steering/`.
  4. `/kiro-spec-tasks -y`: Escribe la lista secuencial de tareas pequeñas [25, 26].
- Guarda los archivos `requirements.md`, `design.md` y `tasks.md` en `.kiro/specs/<slug>-N/` y se detiene para la revisión humana.

### `spec impl`
- Ejecuta `/kiro-impl` sobre las tareas pendientes (`- [ ]`) en `.kiro/specs/<slug>-N/tasks.md`.
- No realiza commits automáticos de Git por cada tarea.
- Tras cada tarea ejecutada, lanza `mvn test` en `backend/` (unitarios y ArchUnit) y marca la tarea como hecha.
- Al finalizar la totalidad de las tareas, ejecuta `npm run test:api` y `npm run test:e2e` en `tests/`.
- Si un test falla, arregla el código de la aplicación y vuelve a probar.