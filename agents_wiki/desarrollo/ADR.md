---
type: decision
description: "Decisiones sobre el proceso de desarrollo y las skills del proyecto."
---

# Decisiones de desarrollo

## ADR-01 · Las skills se documentan en la wiki sin copiar su contenido

**Contexto:** las skills activas están en `.opencode/skills/`; el agente las descubre por la `description` de cada `SKILL.md`, pero no hay una visión de conjunto ni una explicación consultable sin cargarlas.

**Decisión:** cada skill propia tiene un tema en `agents_wiki/desarrollo/<skill>/` con un `TEMA.md` que dice qué hace y cuándo se usa. La wiki no copia el `SKILL.md`, las referencias ni los prompts de subagentes: se consultan en `.opencode/skills/`, la fuente operativa. Las `k-*` y las importadas de `agent-kit` se resumen en `desarrollo/skills.md`.

**Alternativas descartadas:** copiar el `SKILL.md` completo en `instrucciones.md`, porque duplica lo que ya está en `.opencode/skills/` y se desactualiza; una sola página con todas las skills, porque crece sin límite y mezcla asuntos.

**Consecuencias:** al cambiar una skill se actualiza su `TEMA.md`; si cambia su `description`, su línea en `index.md`. La wiki se mantiene al día issue a issue y no guarda copias.

## ADR-02 · Las skills del kit se importan por issue

**Contexto:** el kit trae skills de Angular, Java, Playwright y planes, pero `backend/`, `frontend/` y `tests/` están vacíos: el agente no las necesita hasta que haya código de esa tecnología.

**Decisión:** `.opencode/skills/` solo mantiene las skills que el proyecto usa hoy (las propias y `k-wiki`). El resto se importa de `agent-kit` cuando el issue que lo necesite lo pida.

**Consecuencias:** el proyecto empieza mínimo y crece issue a issue; cada importación se añade a `.opencode/skills/`, a la lista de `AGENTS.md` y a `desarrollo/skills.md`.
