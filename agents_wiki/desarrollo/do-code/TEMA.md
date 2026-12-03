---
type: tema
description: "Implementación guiada por un plan y revisión de calidad del código del issue actual."
---

# /do-code

- [instrucciones.md](instrucciones.md): Instrucciones completas de la skill.
- [subagentes/revisor.md](subagentes/revisor.md): Prompt del subagente revisor de `/do-code`.

## Idea del tema

Ejecuta un plan `plan_*.md` tarea a tarea (`impl`) o audita el diff de la rama contra `develop` con un subagente revisor (`review`).

**Cuándo se usa:** En trabajo no CRUD con un plan y antes de finalizar cualquier issue, con `/do-code review`.

**Herramientas permitidas:** `mvn`, `npm run`, `git diff`, lectura, escritura, edición y subagentes (`Agent`).

**Fuente operativa:** `.opencode/skills/do-code/`.

La skill se carga desde `.opencode/skills/`; esta wiki conserva su documentación para consultarla sin cargarla.
