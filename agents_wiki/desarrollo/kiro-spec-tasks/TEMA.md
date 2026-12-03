---
type: tema
description: "Genera las tareas de implementación y analiza el paralelismo."
---

# kiro-spec-tasks

- [instrucciones.md](instrucciones.md): Instrucciones completas de la skill.
- [references/tasks-generation.md](references/tasks-generation.md): Reglas para generar tareas de implementación.
- [references/tasks-parallel-analysis.md](references/tasks-parallel-analysis.md): Reglas para detectar tareas paralelizables.

## Idea del tema

Descompone el diseño en tareas ejecutables, ordenadas por dependencias y con límites claros, marcando las que pueden ir en paralelo.

**Cuándo se usa:** Último paso de `/do-sdd spec create`.

**Fuente operativa:** `.opencode/skills/kiro-spec-tasks/`.

La skill se carga desde `.opencode/skills/`; esta wiki conserva su documentación para consultarla sin cargarla.
