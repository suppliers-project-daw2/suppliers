---
name: k-calidad-codigo
description: Criterios de calidad, legibilidad, mantenibilidad y olores de diseño. Cargar al escribir o revisar cualquier clase Java o TypeScript, y siempre en /do-code review.
---

# k-calidad-codigo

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