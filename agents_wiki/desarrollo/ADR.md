---
type: decision
description: "Decisiones sobre el proceso de desarrollo y las skills del proyecto."
---

# Decisiones de desarrollo

## ADR-01 · Las skills se documentan en la wiki como temas

**Contexto:** las skills activas estaban solo en `.opencode/skills/`; el agente las descubre por la `description` de cada `SKILL.md`, pero no hay una visión de conjunto ni una explicación consultable sin cargar la skill.

**Decisión:** cada skill activa se documenta como un tema en `agents_wiki/desarrollo/<skill>/`, con su `TEMA.md` como entrada, las instrucciones completas en `instrucciones.md` y las referencias, plantillas y subagentes en subcarpetas.

**Alternativas descartadas:** una sola página con todas las skills, porque crece sin límite y mezcla asuntos; mantener solo `.opencode/skills/`, porque no hay índice consultable ni contexto para un agente nuevo.

**Consecuencias:** `.opencode/skills/` sigue siendo la fuente operativa de las skills; la wiki es su documentación. Al cambiar una skill se actualizan su `TEMA.md` y las páginas del tema.
