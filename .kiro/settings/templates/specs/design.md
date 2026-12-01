# Design Document Template

---
**Propósito**: Aportar detalle suficiente para que cualquier implementador llegue a las mismas decisiones y no haya deriva de interpretación.

**Enfoque**:
- Incluye solo las secciones que informan decisiones de implementación.
- Omite las secciones opcionales salvo que eviten errores reales.
- Ajusta el nivel de detalle a la complejidad de la feature.
- Prefiere diagramas y tablas frente a prosa extensa.

**Aviso**: acercarse a las 1000 líneas indica una feature demasiado compleja; simplifica el diseño o divídela en varias specs.
---

> Las secciones pueden reordenarse (por ejemplo, adelantar `Requirements Traceability`) si mejora la claridad. Dentro de cada sección mantén el orden **Resumen → Alcance → Decisiones → Impactos/Riesgos**.

## Overview — Visión general
2-3 párrafos como máximo.
**Purpose**: Esta feature aporta [valor concreto] a [usuarios objetivo].
**Users**: [Grupos de usuario] la usarán para [flujos concretos].
**Impact** (si aplica): Cambia el [estado actual del sistema] mediante [modificaciones concretas].

### Goals — Objetivos
- Objetivo principal 1
- Objetivo principal 2
- Criterio de éxito medible

### Non-Goals — Fuera de alcance
- Funcionalidad explícitamente excluida
- Trabajo futuro fuera del alcance actual
- Integraciones aplazadas

## Boundary Commitments — Compromisos de frontera

Define en términos concretos la frontera de responsabilidad de esta spec. Es el ancla para la arquitectura, las tareas y la validación posterior.

### This Spec Owns — Qué posee esta spec
- Capacidades y comportamientos de los que esta spec es responsable
- Datos de los que es dueña o autoridad
- Interfaces o contratos que define o estabiliza

### Out of Boundary — Fuera de límites
- Preocupaciones relacionadas que esta spec NO asume
- Trabajo delegado a otra spec, subsistema existente o fase posterior
- Cambios que esta spec no debe absorber como «una cosita más»

### Allowed Dependencies — Dependencias permitidas
- Sistemas/specs/componentes de los que este diseño puede depender
- Infraestructura compartida que puede usar
- Restricciones de dependencia que no se pueden violar (en este proyecto: `controller → application → domain` e `infrastructure → domain`)

### Revalidation Triggers — Disparadores de revalidación
Enumera los cambios que obligan a las specs o consumidores dependientes a revisar la integración.

- Cambios en la forma de un contrato (API REST o evento RabbitMQ)
- Cambios de propiedad de datos
- Cambios de dirección de dependencias
- Cambios en prerrequisitos de arranque o ejecución (variables de entorno, migraciones Flyway)

## Architecture — Arquitectura

> Usa `research.md` solo como contexto de descubrimiento; mantén `design.md` autocontenido para el revisor.
> Captura las decisiones en texto y deja el detalle estructural a los diagramas; no repitas la misma información.
> Las secciones de apoyo deben ser lo más ligeras posible salvo que aclaren de verdad la frontera, las dependencias o las costuras de integración.

### Existing Architecture Analysis (if applicable) — Análisis de la arquitectura existente (si aplica)
Cuando se modifica un sistema existente:
- Patrones y restricciones de la arquitectura actual
- Fronteras de dominio existentes que se deben respetar
- Puntos de integración que deben mantenerse
- Deuda técnica que se aborda o se rodea

### Architecture Pattern & Boundary Map — Patrón de arquitectura y mapa de fronteras
**RECOMENDADO**: incluye un diagrama Mermaid del patrón elegido y de las fronteras del sistema (obligatorio en features complejas, opcional en añadidos simples).

**Architecture Integration**:
- Patrón seleccionado: [nombre y justificación breve]
- Fronteras de dominio/feature: [cómo se separan responsabilidades para evitar conflictos]
- Patrones existentes preservados: [lista de patrones clave]
- Justificación de componentes nuevos: [por qué hace falta cada uno]
- Cumplimiento del steering: [principios mantenidos de `backend.md` y `frontend.md`]

### Technology Stack — Stack tecnológico

| Capa | Elección / versión | Rol en la feature | Notas |
|------|--------------------|-------------------|-------|
| Frontend | Angular + TypeScript estricto (señales, standalone, OnPush) | Zona de Clientes o Panel de Trabajador | Features en `frontend/src/app/features/<dominio>/`, compartido en `core/` y `shared/` |
| Backend | Java 25 + Spring Boot (Maven) | API REST y casos de uso | Capas `controller` / `application` / `domain` / `infrastructure` |
| Datos | MariaDB + JPA/Hibernate + Flyway | Persistencia del dominio | Migraciones `V<n>__descripcion.sql` inmutables |
| Mensajería | RabbitMQ (Spring AMQP) | Eventos con la fábrica, el transporte y el banco | Consumidores idempotentes |
| Infraestructura local | Docker (MariaDB) + `devops-desktop.sh` | Ejecución en el worktree | Puertos por `.env`; API a través del proxy `/api` |

> Mantén la justificación breve aquí y, si hace falta más profundidad (trade-offs, benchmarks), añade un resumen con puntero a `Supporting References` y a `research.md`.

## File Structure Plan — Plan de estructura de ficheros

Mapea la estructura de directorios y la responsabilidad de cada fichero para esta feature. Esta sección alimenta directamente las anotaciones `_Boundary:_` de las tareas y los Task Briefs. Elige el nivel de detalle:

- **Features pequeñas**: lista ficheros individuales con su responsabilidad.
- **Features grandes**: describe la estructura por directorios y el patrón por dominio/módulo; lista individualmente solo los ficheros no evidentes.

### Directory Structure — Estructura de directorios
```text
backend/src/main/java/<paquete-raiz>/
├── controller/            # Endpoints y DTOs de esta feature
├── application/           # Casos de uso y límites transaccionales
├── domain/                # Entidades, objetos de valor y reglas
└── infrastructure/        # Adaptadores JPA/RabbitMQ

frontend/src/app/
├── core/                  # Servicios, modelos e interceptores compartidos
├── features/<dominio>/    # Componentes, rutas y modelos del feature
└── shared/                # Componentes reutilizables sin lógica de negocio

backend/src/main/resources/db/migration/   # Migraciones Flyway nuevas
tests/api/                                 # Contratos de la API
tests/e2e/                                 # Flujos críticos en Playwright
```

> Para estructuras repetidas, describe el patrón una vez («`features/<dominio>` sigue el mismo patrón que `catalogo`»). Lista ficheros individuales solo cuando su responsabilidad no sea evidente por la ruta.

### Modified Files — Ficheros modificados
- `ruta/al/fichero/existente.java` — Qué cambia y por qué

> Cada fichero debe tener una responsabilidad clara. Agrupa los ficheros que cambian juntos. No dupliques lo que ya describen `Components and Interfaces`.

## System Flows — Flujos del sistema

Incluye solo los diagramas necesarios para explicar flujos no triviales, en sintaxis Mermaid pura. Patrones habituales:
- Secuencia (interacción entre varias partes)
- Proceso / estados (ramas o ciclo de vida; p. ej. el ciclo del pedido)
- Flujo de datos o eventos (integraciones asíncronas con RabbitMQ)

Omite esta sección en CRUD sencillos.
> Describe brevemente las decisiones de flujo (condiciones de avance, reintentos) después del diagrama en lugar de repetir cada paso.

## Requirements Traceability — Trazabilidad de requisitos

Úsala en features complejas o sensibles al cumplimiento donde los requisitos cruzan varios dominios. Los mapeos 1:1 directos pueden apoyarse en la tabla resumen de `Components and Interfaces`.

Mapea cada ID de requisito (por ejemplo `2.1`) con los elementos de diseño que lo realizan.

| Requirement | Summary | Components | Interfaces | Flows |
|-------------|---------|------------|------------|-------|
| 1.1 | | | | |
| 1.2 | | | | |

> Omite esta sección solo cuando un único componente satisface un único requisito sin preocupaciones transversales.

## Components and Interfaces — Componentes e interfaces

Proporciona una referencia rápida antes de entrar en el detalle por componente.

- Los resúmenes pueden ser una tabla o una lista compacta:
  | Component | Domain/Layer | Intent | Req Coverage | Key Dependencies (P0/P1) | Contracts |
  |-----------|--------------|--------|--------------|--------------------------|-----------|
  | GestionPedidos | application | Orquesta el ciclo del pedido | 1, 2 | PedidoRepository (P0), StockService (P1) | Service, API |
- Solo los componentes que introducen fronteras nuevas (casos de uso, integraciones externas, persistencia) necesitan bloque detallado. Los componentes de presentación simples pueden quedarse en la fila de resumen con una nota de implementación.

Agrupa los bloques detallados por dominio o capa arquitectónica. Para cada componente detallado, lista los IDs de requisito como `2.1, 2.3` (sin la palabra «Requirement»). Si varios componentes de UI comparten el mismo contrato, referencia una definición base en lugar de duplicar código.

### [Dominio / Capa]

#### [Nombre del componente]

| Campo | Detalle |
|-------|---------|
| Intent | Descripción de una línea de la responsabilidad |
| Requirements | 2.1, 2.3 |
| Owner / Reviewers | (opcional) |

**Responsibilities & Constraints**
- Responsabilidad principal
- Frontera de dominio y alcance transaccional
- Propiedad de datos e invariantes

**Dependencies**
- Entrantes: nombre del componente/servicio — propósito (criticidad)
- Salientes: nombre del componente/servicio — propósito (criticidad)
- Externas: servicio/librería — propósito (criticidad)

Resume aquí los hallazgos de dependencias externas; la investigación profunda (firmas de API, límites de uso, notas de migración) vive en `research.md`.

**Contracts**: Service [ ] / API [ ] / Event [ ] / Batch [ ] / State [ ]  ← marca solo los que apliquen.

##### Service Interface — Interfaz de servicio
```java
public interface [NombreDelComponente]Service {
  ResultadoTipo ejecutar(EntradaTipo entrada);
}
```
- Precondiciones:
- Postcondiciones:
- Invariantes:

##### API Contract — Contrato de API
| Método | Endpoint | Request | Response | Errores |
|--------|----------|---------|----------|---------|
| POST | /api/recurso | CrearRecursoRequest | RecursoResponse | 400, 409, 500 |

> Respeta `backend.md`: `/api`, DTOs separados de entidades, `X-API-Key` en las operaciones documentadas y errores `400/401/403/404/409` sin detalles internos.

##### Event Contract — Contrato de eventos
- Eventos publicados:
- Eventos suscritos:
- Ordenación y garantías de entrega:
- Clave de idempotencia:

> Convención del proyecto: `comercio.<dominio>.<evento>.{CIF}` (p. ej. `comercio.pedido.estado.{CIF}`).

##### Batch / Job Contract — Contrato de proceso por lotes
- Disparador:
- Entrada / validación:
- Salida / destino:
- Idempotencia y recuperación:

##### State Management — Gestión de estado
- Modelo de estado (frontend: señales; backend: agregados y transacciones):
- Persistencia y consistencia:
- Estrategia de concurrencia:

**Implementation Notes**
- Integración:
- Validación:
- Riesgos:

## Data Models — Modelos de datos

Céntrate en las partes del modelo que cambian con esta feature.

### Domain Model — Modelo de dominio
- Agregados y fronteras transaccionales
- Entidades, objetos de valor y eventos de dominio
- Reglas de negocio e invariantes (stock real restrictivo, ciclo del pedido, importes con IVA)
- Diagrama Mermaid opcional para relaciones complejas

### Logical Data Model — Modelo lógico
**Structure Definition**:
- Relaciones y cardinalidad entre entidades
- Atributos y sus tipos
- Claves naturales e identificadores
- Reglas de integridad referencial

**Consistency & Integrity**:
- Fronteras de transacción
- Reglas de borrado en cascada
- Aspectos temporales (versionado, auditoría)

### Physical Data Model — Modelo físico
**Cuándo incluirla**: cuando la implementación requiera decisiones concretas de almacenamiento.

**Base de datos relacional (MariaDB)**:
- Definición de tablas con tipos de datos
- Claves primarias/foráneas y restricciones
- Índices y optimizaciones de rendimiento
- Estrategia de migración Flyway (`V<n>__descripcion.sql`, nueva y no editada)

### Data Contracts & Integration — Contratos de datos e integración

**API Data Transfer**
- Esquemas de petición/respuesta (DTOs)
- Reglas de validación (Bean Validation en el DTO)
- Formato de serialización (JSON)

**Event Schemas**
- Estructura de los eventos publicados
- Estrategia de versionado de esquema
- Reglas de compatibilidad hacia delante y atrás

**Cross-Service Data Management**
- Patrones de transacción distribuida (Saga, 2PC)
- Estrategias de sincronización de datos
- Tratamiento de consistencia eventual

Omite las subsecciones que no apliquen a esta feature.

## Error Handling — Gestión de errores

### Error Strategy — Estrategia de errores
Patrones concretos de gestión de errores y mecanismos de recuperación por tipo.

### Error Categories and Responses — Categorías y respuestas
**Errores de usuario** (4xx): entrada inválida → validación por campo; sin autenticación → guía de acceso; no encontrado → ayuda de navegación
**Errores de sistema** (5xx): fallos de infraestructura → degradación controlada; timeouts → cortacircuitos; agotamiento → limitación de tasa
**Errores de regla de negocio** (422/409): violación de regla → explicación de la condición; conflicto de estado → guía de transición

**Visualización del flujo** (cuando la lógica de negocio sea compleja):
Incluye un flowchart Mermaid solo para escenarios de error complejos con flujo de negocio.

### Monitoring — Monitorización
Registro de errores, logging y monitorización de salud.

## Testing Strategy — Estrategia de pruebas

### Secciones por defecto (adapta los nombres al dominio)
- **Unit Tests** (JUnit 5 + Mockito en `backend/src/test/java/`): 3-5 casos de reglas de dominio y casos de uso con repositorios simulados.
- **Architecture Tests** (ArchUnit): regla de capas `controller → application → domain` e `infrastructure → domain`.
- **Integration Tests** (`tests/api/`): 3-5 contratos REST contra la aplicación levantada, incluidos errores `400/401/403/404/409`.
- **E2E/UI Tests** (Playwright/Chromium en `tests/e2e/`): 3-5 flujos críticos de usuario.
- **Performance/Load** (si aplica): 3-4 escenarios (concurrencia, volumen alto).

## Optional Sections (include when relevant) — Secciones opcionales

### Security Considerations — Seguridad
_Úsala en features con autenticación, datos sensibles, integraciones externas o permisos. Recoge solo decisiones propias de la feature; los controles base están en el steering._
- Modelado de amenazas, controles y requisitos de cumplimiento
- Patrones de autenticación y autorización
- Protección de datos y privacidad (CIF, IBAN, `apiKey`, contraseñas)

### Performance & Scalability — Rendimiento y escalabilidad
_Úsala cuando existan objetivos de rendimiento, carga alta o necesidades de escalado. Registra solo objetivos o compromisos propios de la feature._
- Métricas objetivo y estrategia de medición
- Enfoques de escalado (horizontal/vertical)
- Caché y técnicas de optimización

### Migration Strategy — Estrategia de migración
Incluye un flowchart Mermaid con las fases cuando haya movimiento de esquema o datos.
- Desglose por fases, condiciones de rollback y puntos de validación

## Supporting References (Optional) — Referencias de apoyo (opcional)
- Crea esta sección solo cuando mantener la información en el cuerpo principal perjudique la legibilidad (definiciones muy largas, matrices de opciones, tablas exhaustivas de esquema). El contexto de decisión debe seguir en las secciones principales.
- Enlaza las referencias desde el texto principal en lugar de insertar fragmentos enormes.
- Las notas de investigación y comparativas siguen en `research.md`, pero sus conclusiones deben resumirse en el diseño.
