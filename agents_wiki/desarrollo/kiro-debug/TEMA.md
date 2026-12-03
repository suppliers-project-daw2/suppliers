---
type: tema
description: "Investigación de fallos por causa raíz."
---

# kiro-debug

- [instrucciones.md](instrucciones.md): Instrucciones completas de la skill.

## Idea del tema

Investiga un fallo con contexto limpio, evidencia local, inspección de configuración y documentación externa antes de proponer un parche.

**Cuándo se usa:** Cuando la implementación se bloquea, la verificación falla o la remediación no converge.

**Fuente operativa:** `.opencode/skills/kiro-debug/`.

La skill se carga desde `.opencode/skills/`; esta wiki conserva su documentación para consultarla sin cargarla. Su manifiesto `agents/openai.yaml` la muestra como «Debug Failure» y desactiva la invocación implícita.
