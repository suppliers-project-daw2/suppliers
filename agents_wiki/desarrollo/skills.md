---
type: tecnico
description: "Qué es una skill, cuáles usa el proyecto y para qué."
---

# Skills

Una skill es una carpeta en `.opencode/skills/` con un `SKILL.md`; el agente la carga solo cuando la necesita y su `description` decide cuándo. Es la fuente operativa: la wiki no copia su contenido, solo dice qué hay y para qué.

## Skills del proyecto

| Skill | Cuándo se usa |
|-------|---------------|
| `/do-sdd` | Especificar e implementar el issue (`spec create`, `spec impl`). |
| `/do-code` | Implementar un plan y revisar la calidad del diff. |
| `/do-git-flow` | Cualquier operación de Git. |
| `k-calidad-codigo` | Al escribir o revisar Java o TypeScript. |
| `k-convenciones-backend` | Antes de tocar backend; delega en `.kiro/steering/backend.md`. |
| `k-convenciones-frontend` | Antes de tocar frontend; delega en `.kiro/steering/frontend.md`. |

Los `/do-*` tienen tema propio en `agents_wiki/desarrollo/<skill>/`. Las `k-*` se consultan en `.opencode/skills/<skill>/SKILL.md`.

## Skills importadas

De `agent-kit` solo se mantiene `global/k-wiki`, que usan estas páginas. El resto (Angular, Java, Playwright, planes) se importa cuando un issue lo necesite.
