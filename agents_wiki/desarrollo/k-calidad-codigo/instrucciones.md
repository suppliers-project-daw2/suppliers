---
type: tecnico
description: "Instrucciones completas de la skill `k-calidad-codigo`."
tags: [noindex]
---

# k-calidad-codigo

Contenido completo de `.opencode/skills/k-calidad-codigo/SKILL.md`, adaptado a la wiki.

## Índice

- [Prioridades en Conflicto](#prioridades-en-conflicto)
- [Olores de Diseño a Prevenir](#olores-de-diseno-a-prevenir)
- [Índice de Reglas Detalladas](#indice-de-reglas-detalladas)

Máxima de calidad: El código se escribe para que una persona lo entienda al leerlo y para que un agente de IA lo modifique sin equivocarse.

## Prioridades en Conflicto
1. Mantenibilidad
2. Testabilidad
3. Determinismo
4. Separación de responsabilidades

## Olores de Diseño a Prevenir
- Una misma decisión lógica tomada en dos lugares distintos.
- Métodos ubicados en clases que no son las dueñas del concepto.
- Bloques `if` que omiten la cobertura de casos límite.
- Retornos defensivos (`return null` o listas vacías) que enmascaran errores reales.

## Índice de Reglas Detalladas
| Fichero | Contenido |
|---------|-----------|
| `metodos.md` | Estructura, tamaño y separación entre cálculo puro y E/S |
| `clases.md` | Responsabilidad única, composición y repositorios de dominio |
| `comentarios.md` | El código se explica solo; comentarios limitados al porqué |
| `tests.md` | Pruebas sin valores duplicados del código ni lógica compleja |
