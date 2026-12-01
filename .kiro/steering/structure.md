# structure.md — Estructura del repositorio

Contexto básico de organización para las skills Kiro. Las convenciones de código están en `backend.md` y `frontend.md`.

## 1. Árbol

```text
proveedores/
├── AGENTS.md                       # Memoria y reglas obligatorias para el agente de IA
├── README.md                       # Documentación principal del proyecto
├── .opencode/skills/               # Skills activas: propias + Kiro (cc-sdd)
├── .kiro/
│   ├── settings/templates/specs/   # Plantillas de requisitos, diseño y tareas
│   ├── specs/                      # Especificaciones históricas por issue
│   └── steering/                   # Contexto y convenciones del proyecto
│       ├── product.md              # Producto, usuarios, alcance y reglas de negocio
│       ├── tech.md                 # Stack y arquitectura
│       ├── structure.md            # Este fichero: estructura del repositorio
│       ├── backend.md              # Convenciones obligatorias del backend
│       └── frontend.md             # Convenciones obligatorias del frontend
├── backend/                        # API REST en Spring Boot + Java 25 (Maven)
│   ├── src/main/java/              # Código de producción (controller/application/domain/infrastructure)
│   ├── src/main/resources/         # Configuración y migraciones Flyway
│   │   └── db/migration/           # Migraciones V<n>__descripcion.sql
│   └── src/test/java/              # JUnit 5, Mockito y ArchUnit
├── frontend/                       # Cliente web en Angular
│   └── src/
│       ├── app/                    # core/, features/<dominio>/, shared/
│       └── assets/
├── tests/                          # Suite de tests contra la app levantada
│   ├── api/                        # Tests de API REST
│   └── e2e/                        # Tests E2E con Playwright
└── scripts/                        # Scripts Bash para el tablero de GitHub Projects
    ├── issue_create.sh
    ├── issue_in_progress.sh
    └── issue_close.sh
```

## 2. Dónde va cada cosa

| Tipo de cambio | Ubicación |
|----------------|-----------|
| Código backend | `backend/src/main/java/` (un único paquete raíz) |
| Configuración backend | `backend/src/main/resources/` y perfiles `application-*.yml` |
| Migraciones de esquema | `backend/src/main/resources/db/migration/` |
| Tests unitarios/arquitectura | `backend/src/test/java/` |
| Código Angular | `frontend/src/app/` |
| Servicios, guards y modelos compartidos | `frontend/src/app/core/` |
| Feature de dominio | `frontend/src/app/features/<dominio>/` |
| Componentes reutilizables | `frontend/src/app/shared/` |
| Tests de API | `tests/api/` |
| Tests E2E | `tests/e2e/` |
| Automatización del tablero | `scripts/` |
| Specs de una feature | `.kiro/specs/<slug>-N/` (`requirements.md`, `design.md`, `tasks.md`) |

## 3. Reglas de estructura

- Un **único paquete raíz** en el backend, coherente con el `groupId` de `backend/pom.xml`. No se crean paquetes paralelos ni clases en el paquete por defecto.
- En el backend se adopta **monolito modular por capacidades de negocio**: dentro del paquete raíz, cada módulo agrupa su capacidad; lo público del módulo es su API/contrato (y DTOs asociados) y el resto vive en paquetes **internos** (p. ej. `internal`) no consumidos por otros módulos. Ver `backend.md`.
- Cada feature del frontend es autocontenido; se comparte solo a través de `core/` o `shared/`, nunca importando ficheros internos de otro feature.
- Los modelos TypeScript espejean los DTOs del backend y se definen una sola vez: en `core/models/` si son compartidos, en el feature si son privados.
- Las migraciones Flyway son secuenciales, acumulativas e inmutables una vez aplicadas.
- `.kiro/specs/` es **histórico**; la fuente de verdad es siempre el código. No se leen specs de otros issues salvo petición explícita.

## 4. Worktrees y ramas

- La carpeta principal `proveedores/` permanece fija en `develop` y limpia.
- Cada issue se desarrolla en un worktree hermano `../proveedores-wt-<slug>-<N>`, con su propia rama `<slug>-N` y sus puertos en `.env`.
- El flujo de Git es `develop` → `main`; no existe rama `release`.
- Toda operación de Git (ramas, worktrees, commits, merges y publicación) se hace con `/do-git-flow`.

## 5. Ficheros clave

- `AGENTS.md`: memoria y reglas obligatorias del agente.
- `README.md`: visión de negocio, arquitectura y flujo de trabajo.
- `.kiro/steering/backend.md`: única fuente de verdad para Java/SQL.
- `.kiro/steering/frontend.md`: única fuente de verdad para TypeScript/HTML.
- `scripts/issue_*.sh`: creación, paso a In Progress y cierre de issues en GitHub Projects.

## 6. Jerarquía de fuentes de verdad

1. El **código** en `backend/` y `frontend/`.
2. `backend.md` y `frontend.md` para convenciones técnicas.
3. `product.md`, `tech.md` y `structure.md` para contexto de producto, stack y organización.
4. `AGENTS.md` para reglas de proceso.
5. `.kiro/specs/` como histórico, nunca como especificación vigente.
