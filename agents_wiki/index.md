---
okf_version: "0.3"
title: Proveedores (Maderas del Turia)
description: "Qué hace Proveedores y cómo se trabaja en el proyecto"
---

# Proveedores (Maderas del Turia)

Aplicación web para la gestión integral de un proveedor de materias primas (tableros, herrajes, barnices y tornillería) que vende a fábricas de muebles con stock real restrictivo. Esta wiki cuenta qué hace el producto y cómo se trabaja en el proyecto. El repositorio es todavía el esqueleto del proyecto: `backend/`, `frontend/` y `tests/` solo contienen su `.gitkeep`, y la arquitectura y las convenciones están definidas en `.kiro/steering/`.

## Común

- [Producto](comun/producto.md) — Qué hace Proveedores, para quién y cuáles son sus reglas de negocio.
- [Decisiones comunes](comun/ADR.md) — Decisiones que afectan a todo el proyecto.
- [Glosario](comun/glosario.md) — Las palabras del proyecto y de su proceso de desarrollo y qué significan.

## Desarrollo

- [Flujo de trabajo](desarrollo/flujo.md) — Flujo de trabajo del proyecto: issues, especificación, implementación, revisión y Git.
- [Skills](desarrollo/skills.md) — Qué es una skill, cómo está organizada y cómo se documenta en la wiki.
- [Decisiones de desarrollo](desarrollo/ADR.md) — Decisiones sobre el proceso de desarrollo y las skills del proyecto.
- [/do-sdd](desarrollo/do-sdd/TEMA.md) — Especifica e implementa el issue del worktree actual con cc-sdd: requisitos, diseño, tareas e implementación.
- [/do-code](desarrollo/do-code/TEMA.md) — Implementación guiada por un plan y revisión de calidad del código del issue actual.
- [/do-git-flow](desarrollo/do-git-flow/TEMA.md) — Único propietario de Git del proyecto: issues, ramas, worktrees, commits, merges y publicación.
- [k-calidad-codigo](desarrollo/k-calidad-codigo/TEMA.md) — Criterios de calidad, legibilidad, mantenibilidad y olores de diseño.
- [k-convenciones-backend](desarrollo/k-convenciones-backend/TEMA.md) — Convenciones de arquitectura del backend en Spring Boot.
- [k-convenciones-frontend](desarrollo/k-convenciones-frontend/TEMA.md) — Convenciones de arquitectura del frontend en Angular.
- [kiro-spec-init](desarrollo/kiro-spec-init/TEMA.md) — Inicializa una especificación y genera el nombre del feature.
- [kiro-spec-requirements](desarrollo/kiro-spec-requirements/TEMA.md) — Genera requisitos en formato EARS con compuerta de revisión.
- [kiro-spec-design](desarrollo/kiro-spec-design/TEMA.md) — Genera el diseño técnico de la especificación con descubrimiento, síntesis y compuerta de revisión.
- [kiro-spec-tasks](desarrollo/kiro-spec-tasks/TEMA.md) — Genera las tareas de implementación y analiza el paralelismo.
- [kiro-impl](desarrollo/kiro-impl/TEMA.md) — Implementa las tareas aprobadas con TDD y despacho de subagentes.
- [kiro-review](desarrollo/kiro-review/TEMA.md) — Revisión adversarial de una tarea contra la especificación, sus límites y la evidencia.
- [kiro-verify-completion](desarrollo/kiro-verify-completion/TEMA.md) — Verifica las afirmaciones de completitud con evidencia fresca.
- [kiro-debug](desarrollo/kiro-debug/TEMA.md) — Investigación de fallos por causa raíz.
- [kiro-validate-impl](desarrollo/kiro-validate-impl/TEMA.md) — Validación de integración de la especificación completa.

## La wiki

- [OKF](OKF.md) — Lo que se usa de Open Knowledge Format (OKF) 0.3 en esta wiki.
- [Cómo se lee la wiki](wiki-read.md) — Cómo se lee la wiki del proyecto.
- [Cómo se escribe la wiki](wiki-update.md) — Cómo se escribe y mantiene la wiki del proyecto.
