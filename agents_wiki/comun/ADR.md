---
type: decision
description: "Decisiones que afectan a todo el proyecto."
---

# Decisiones comunes

## ADR-01 · La wiki es el bundle OKF del proyecto

**Contexto:** la documentación del proyecto estaba repartida entre `README.md`, `.kiro/steering/` y los `SKILL.md`, sin un índice único que dijera qué hay y qué está vigente.

**Decisión:** la documentación viva del proyecto está en `agents_wiki/`, en formato OKF 0.3. `agents.config.js` declara la carpeta de la wiki y `AGENTS.md` manda leer su `index.md` y `wiki-read.md` antes de empezar cualquier tarea.

**Alternativas descartadas:** seguir usando solo `README.md`, porque mezcla presentación, procesos e histórico; usar una carpeta `docs/` sin frontmatter, porque un agente no puede elegir qué leer sin abrir los ficheros.

**Consecuencias:** la wiki cuenta solo cómo es el proyecto ahora y por qué; el histórico queda en Git. Si una página contradice al código, manda el código y se corrige la página.
