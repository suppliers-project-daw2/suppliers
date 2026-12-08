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
- [Skills](desarrollo/skills.md) — Qué es una skill, cuáles usa el proyecto y para qué.
- [Decisiones de desarrollo](desarrollo/ADR.md) — Decisiones sobre el proceso de desarrollo y las skills del proyecto.
- [/do-sdd](desarrollo/do-sdd/TEMA.md) — Especifica e implementa el issue del worktree actual: requisitos, diseño, tareas e implementación.
- [/do-code](desarrollo/do-code/TEMA.md) — Implementación guiada por un plan y revisión de calidad del código del issue actual.
- [/do-git-flow](desarrollo/do-git-flow/TEMA.md) — Único propietario de Git del proyecto: issues, ramas, worktrees, commits, merges y publicación.
- [backend](backend.md) — Memoria de arquitectura backend con Clean Architecture y JdbcTemplate.

## La wiki

- [OKF](OKF.md) — Lo que se usa de Open Knowledge Format (OKF) 0.3 en esta wiki.
- [Cómo se lee la wiki](wiki-read.md) — Cómo se lee la wiki del proyecto.
- [Cómo se escribe la wiki](wiki-update.md) — Cómo se escribe y mantiene la wiki del proyecto.
