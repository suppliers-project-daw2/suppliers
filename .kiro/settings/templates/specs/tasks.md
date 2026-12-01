# Implementation Plan

## Task Format Template

Usa el patrón que mejor encaje con el desglose del trabajo:

### Major task only
- [ ] {{NUMBER}}.{{PARALLEL_MARK}} {{TASK_DESCRIPTION}}
  - {{DETAIL_ITEM_1}} (Incluye detalles solo cuando aporten. Si la tarea es autosuficiente, omite las viñetas.)
  - _Requirements: {{REQUIREMENT_IDS}}_

### Major + Sub-task structure
- [ ] {{MAJOR_NUMBER}}. {{MAJOR_TASK_SUMMARY}}
- [ ] {{MAJOR_NUMBER}}.{{SUB_NUMBER}}{{SUB_PARALLEL_MARK}} {{SUB_TASK_DESCRIPTION}}
  - {{DETAIL_ITEM_1}}
  - {{DETAIL_ITEM_2}}
  - {{OBSERVABLE_COMPLETION_ITEM}} (Al menos una viñeta debe indicar la condición observable de finalización: comportamiento, endpoint, estado persistido, pantalla o test en verde.)
  - _Boundary: {{COMPONENT_NAMES}}_ (Solo para tareas `(P)`. Omítelo cuando el alcance sea obvio.)
  - _Depends: {{TASK_IDS}}_ (Solo para dependencias entre grupos no evidentes. La mayoría de tareas lo omiten.)
  - _Requirements: {{REQUIREMENT_IDS}}_ (Solo IDs numéricos; sin descripciones, paréntesis ni traducciones.)

> **Marcador de paralelismo**: inserta ` (P)` inmediatamente después del número de tarea para las tareas que puedan ejecutarse en paralelo. Omite el marcador en modo `--sequential`.
>
> **Cobertura de tests opcional**: cuando una subtarea de test sea aplazable y esté ligada a criterios de aceptación ya cubiertos por la implementación, marca el checkbox como `- [ ]*` y explica los requisitos referenciados en las viñetas.
>
> **Orden de fases** del proyecto: 1) Fundación (configuración, migración Flyway, contratos y utilidades compartidas), 2) Núcleo (dominio y casos de uso en backend, features en frontend), 3) Integración (controladores, `ApiService`, RabbitMQ, rutas), 4) Validación (tests de API en `tests/api/` y E2E en `tests/e2e/`).
>
> **Reglas propias del proyecto**: Java 25/Spring Boot en `backend/` con capas `controller → application → domain` e `infrastructure → domain`; Angular en `frontend/` con `core/`, `features/<dominio>/` y `shared/`; migraciones Flyway `V<n>__descripcion.sql` inmutables; sin lógica de negocio duplicada entre frontend y backend.
