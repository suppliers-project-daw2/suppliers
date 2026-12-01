# Research & Design Decisions Template — Investigación y decisiones de diseño

---
**Propósito**: Registrar hallazgos de descubrimiento, investigaciones técnicas y la justificación que alimenta el diseño.

**Uso**:
- Anotar el trabajo de investigación y sus conclusiones durante la fase de descubrimiento.
- Documentar decisiones y compromisos (trade-offs) demasiado detallados para `design.md`.
- Dejar referencias y evidencias para auditorías o reutilización futuras.
---

## Summary — Resumen
- **Feature**: `<feature-name>`
- **Discovery Scope**: New Feature / Extension / Simple Addition / Complex Integration
- **Key Findings**:
  - Hallazgo 1
  - Hallazgo 2
  - Hallazgo 3

## Research Log — Registro de investigación
Documenta los pasos de investigación relevantes y sus resultados. Agrupa las entradas por tema.

### [Tema o pregunta]
- **Context**: ¿Qué motivó esta investigación?
- **Sources Consulted**: Enlaces, documentación oficial, referencias de API, benchmarks
- **Findings**: Viñetas concisas con los hallazgos
- **Implications**: Cómo afecta a la arquitectura, los contratos o la implementación

_Repite la subsección para cada tema relevante._

## Architecture Pattern Evaluation — Evaluación de patrones de arquitectura
Enumera los patrones o enfoques candidatos. Usa la tabla cuando ayude a comparar.

| Option | Description | Strengths | Risks / Limitations | Notes |
|--------|-------------|-----------|---------------------|-------|
| Hexagonal | Puertos y adaptadores alrededor del dominio | Límites claros y núcleo testeable | Requiere construir la capa de adaptadores | Coincide con `backend.md` (controller/application/domain/infrastructure) |

## Design Decisions — Decisiones de diseño
Registra las decisiones importantes que influyen en `design.md`. Céntrate en las que tengan compromisos relevantes.

### Decision: `<Título>`
- **Context**: Problema o requisito que motiva la decisión
- **Alternatives Considered**:
  1. Opción A — descripción breve
  2. Opción B — descripción breve
- **Selected Approach**: Qué se eligió y cómo funciona
- **Rationale**: Por qué encaja con el contexto del proyecto y el steering
- **Trade-offs**: Beneficios frente a concesiones
- **Follow-up**: Puntos a verificar durante la implementación o las pruebas

_Repite la subsección para cada decisión._

## Risks & Mitigations — Riesgos y mitigaciones
- Riesgo 1 — mitigación propuesta
- Riesgo 2 — mitigación propuesta
- Riesgo 3 — mitigación propuesta

## References — Referencias
Incluye enlaces y citas canónicas (documentación oficial, estándares, ADRs, guías internas).
- [Título](https://example.com) — nota breve sobre su relevancia
- `.kiro/steering/backend.md` y `.kiro/steering/frontend.md` — convenciones obligatorias del proyecto
