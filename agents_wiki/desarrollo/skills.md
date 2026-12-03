---
type: tecnico
description: "Qué es una skill, cómo está organizada y cómo se documenta en la wiki."
---

# Skills

Una skill es una carpeta con un `SKILL.md` y ficheros de apoyo que el agente carga solo cuando la necesita. Su `description` es lo que decide si se carga: por eso debe decir con precisión qué hace y cuándo se usa.

## Estructura

```text
.opencode/skills/<skill>/
├── SKILL.md            # instrucciones y frontmatter (name, description, allowed-tools)
├── rules/              # reglas detalladas que el SKILL.md referencia
├── templates/          # plantillas que rellena la skill
├── subagents/          # prompts de subagentes que lanza la skill
└── agents/openai.yaml  # manifiesto de la skill como agente
```

No todas las skills tienen todas las carpetas: solo las que necesitan apoyo adicional.

## Cómo se documentan

`.opencode/skills/` es la fuente operativa: es lo que el agente carga. La wiki conserva la documentación de cada skill para poder consultarla sin cargarla:

- Cada skill es un tema en `agents_wiki/desarrollo/<skill>/`.
- Su `TEMA.md` (`type: tema`) es la única entrada del tema y resume la idea y cuándo se usa.
- `instrucciones.md` contiene el `SKILL.md` completo; `references/`, `templates/` y `subagentes/` contienen las reglas, plantillas y prompts.
- Esas páginas internas llevan `tags: [noindex]` y no se listan en el índice raíz.

Al cambiar una skill se actualizan su `TEMA.md` y las páginas del tema; si cambia su `description`, también se actualiza su línea en `index.md`.

## Skills activas

| Skill | Papel |
|-------|-------|
| `/do-sdd` | Especificación e implementación del issue. |
| `/do-code` | Planes de trabajo y revisión de calidad. |
| `/do-git-flow` | Único propietario de Git. |
| `k-calidad-codigo` | Criterios de calidad de código. |
| `k-convenciones-backend` | Convenciones del backend (delega en el steering). |
| `k-convenciones-frontend` | Convenciones del frontend (delega en el steering). |
| `kiro-spec-init` | Inicializa la especificación. |
| `kiro-spec-requirements` | Requisitos EARS. |
| `kiro-spec-design` | Diseño técnico. |
| `kiro-spec-tasks` | Tareas de implementación. |
| `kiro-impl` | Implementación con TDD y subagentes. |
| `kiro-review` | Revisión de una tarea. |
| `kiro-verify-completion` | Verificación con evidencia. |
| `kiro-debug` | Depuración por causa raíz. |
| `kiro-validate-impl` | Validación de la spec completa. |
