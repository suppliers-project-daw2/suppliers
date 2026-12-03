---
type: tema
description: "Especifica e implementa el issue del worktree actual con cc-sdd: requisitos, diseño, tareas e implementación."
---

# /do-sdd

- [instrucciones.md](instrucciones.md): Instrucciones completas de la skill.

## Idea del tema

Encadena las skills de Kiro para convertir el issue activo en una especificación en `.kiro/specs/<slug>-N/` y, después, implementar sus tareas pendientes.

**Cuándo se usa:** Al empezar un CRUD o feature completa (`spec create`) y al implementar sus tareas en una conversación limpia (`spec impl`).

**Herramientas permitidas:** leer el issue con `gh`, consultar ramas, `mvn`, `npm run`, lectura, escritura, edición y cargar otras skills (`Skill`).

**Fuente operativa:** `.opencode/skills/do-sdd/`.

La skill se carga desde `.opencode/skills/`; esta wiki conserva su documentación para consultarla sin cargarla.
