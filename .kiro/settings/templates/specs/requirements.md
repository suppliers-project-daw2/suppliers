# Requirements Document

## Introduction
{{INTRODUCTION}}
<!-- 2-4 frases en el idioma de spec.json: (a) quién tiene el problema, (b) situación actual, (c) qué debe cambiar. Sin decisiones técnicas ni nombres de clases. -->

<!-- Incluir solo si el alcance puede malinterpretarse o si la feature toca sistemas o specs adyacentes -->
## Boundary Context (Optional)
- **In scope**: {{IN_SCOPE_BEHAVIORS}}
- **Out of scope**: {{OUT_OF_SCOPE_BEHAVIORS}}
- **Adjacent expectations**: {{ADJACENT_SYSTEM_OR_SPEC_EXPECTATIONS}}

## Requirements

### Requirement 1: {{REQUIREMENT_AREA_1}}
<!-- Los títulos deben empezar por un ID numérico ("Requirement 1: ...", "1. ...", "2 Feature: ..."). Prohibidos los IDs alfabéticos como "Requirement A". -->
**Objetivo:** Como {{ROLE}}, quiero {{CAPABILITY}} para que {{BENEFIT}}

#### Acceptance Criteria
<!-- EARS: mantén en inglés las palabras fijas (When / If / While / Where / The ... shall) y escribe en español solo las partes variables ([evento], [precondición], [respuesta/acción]). -->
1. When [evento], the [sistema] shall [respuesta/acción]
2. If [disparador], then the [sistema] shall [respuesta/acción]
3. While [precondición], the [sistema] shall [respuesta/acción]
4. Where [la feature está incluida], the [sistema] shall [respuesta/acción]
5. The [sistema] shall [respuesta/acción]

### Requirement 2: {{REQUIREMENT_AREA_2}}
**Objetivo:** Como {{ROLE}}, quiero {{CAPABILITY}} para que {{BENEFIT}}

#### Acceptance Criteria
1. When [evento], the [sistema] shall [respuesta/acción]
2. When [evento] and [condición adicional], the [sistema] shall [respuesta/acción]

<!-- Los requisitos adicionales siguen el mismo patrón. Escribe WHAT (comportamiento observable), no HOW.
     Reglas de dominio del proyecto que suelen aparecer aquí: stock real restrictivo (se descuenta solo en RECIBIDO),
     ciclo del pedido PENDIENTE_DE_PAGO → RECIBIDO → PENDIENTE_DEL_SEGUNDO_PAGO | PREPARADO → ENVIADO → ENTREGADO,
     CANCELADO solo desde PENDIENTE_DE_PAGO, importes con IVA y pago 100 % o 2 × 50 %. -->
