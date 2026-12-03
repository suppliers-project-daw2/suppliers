---
type: tema
description: "Implementa las tareas aprobadas con TDD y despacho de subagentes."
---

# kiro-impl

- [instrucciones.md](instrucciones.md): Instrucciones completas de la skill.
- [templates/implementer-prompt.md](templates/implementer-prompt.md): Plantilla del subagente implementador.
- [templates/reviewer-prompt.md](templates/reviewer-prompt.md): Plantilla del subagente revisor.
- [templates/debugger-prompt.md](templates/debugger-prompt.md): Plantilla del subagente depurador.

## Idea del tema

Ejecuta las tareas pendientes de `tasks.md` con un subagente por tarea y revisión independiente, o las tareas seleccionadas en el contexto principal.

**Cuándo se usa:** `/do-sdd spec impl` sobre las tareas `- [ ]` de `tasks.md`.

**Fuente operativa:** `.opencode/skills/kiro-impl/`.

La skill se carga desde `.opencode/skills/`; esta wiki conserva su documentación para consultarla sin cargarla.
