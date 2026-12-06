# AGENTS.md — Memoria y Reglas de Arquitectura del Agente

## 1. Visión General del Proyecto
Este repositorio contiene la aplicación **Proveedores (Maderas del Turia)**, desarrollada en Angular y Spring Boot para la gestión de ventas de materias primas a fábricas de muebles con **stock real restrictivo**.

### 1.1 Documentación del proyecto

Lee `agents.config.js`: dice dónde está la wiki. Al empezar cualquier tarea, lee el `index.md` y el `wiki-read.md` de la wiki. Antes de escribir en la wiki, lee su `wiki-update.md`. Las decisiones nuevas van al fichero de decisiones de su tema o al `ADR.md` de su parte.

La wiki está en `agents_wiki/` y usa OKF 0.3. Cuenta cómo es el proyecto ahora y por qué; el histórico está en Git. `.opencode/skills/` sigue siendo la fuente operativa de las skills y la wiki es su documentación.

---

## 2. Estructura del Repositorio
```text
proveedores/
├── AGENTS.md               # Memoria y reglas obligatorias para el agente de IA
├── README.md               # Documentación principal del proyecto
├── agents.config.js        # Configuración del proyecto: carpeta de la wiki
├── agents_wiki/            # Wiki OKF: documentación viva del proyecto
├── .opencode/skills/       # Skills activas del proyecto
├── .kiro/
│   ├── settings/templates/specs/   # Plantillas de requisitos, diseño y tareas
│   ├── specs/              # Especificaciones históricas por issue
│   └── steering/           # product.md, tech.md, structure.md, backend.md y frontend.md
├── backend/                # API REST en Spring Boot + Java 25 (MariaDB, JPA, Flyway)
├── frontend/               # Cliente web en Angular (Zona de Clientes y Panel de Trabajador)
├── tests/                  # Suite de tests de API REST y E2E con Playwright
└── scripts/                # Scripts Bash para automatización del tablero de GitHub Projects
```

Nota sobre especificaciones históricas: `.kiro/specs/` es histórico; la fuente de verdad es siempre el código. El agente no debe leer especificaciones de otros issues salvo que se le pida explícitamente.

### 2.1 Steering vs. especificación

- **Steering** (`.kiro/steering/`): reglas y contexto globales del proyecto, siempre vigentes.
- **Specs** (`.kiro/specs/`): proceso formal de cada feature (requisitos, diseño y tareas); histórico una vez cerrado el issue.

Steering cargado:

| Fichero | Contenido |
|---------|-----------|
| `backend.md` | Arquitectura Spring Boot, reglas de dominio, persistencia, API, RabbitMQ y tests. |
| `frontend.md` | Arquitectura Angular, componentes, estado, API, rutas, estilos y E2E. |
| `product.md` | Producto, usuarios, alcance y reglas de negocio. |
| `tech.md` | Stack, arquitectura y entorno de desarrollo. |
| `structure.md` | Estructura del repositorio y ubicación de cada tipo de cambio. |

Las convenciones detalladas de implementación están siempre en `backend.md` y `frontend.md`.

---

## 3. Skills instaladas

Todas las skills activas están en `.opencode/skills/`.

| Skill | Uso |
|-------|-----|
| `/do-sdd` | `spec create` (requisitos, diseño y tareas en `.kiro/specs/<slug>-N/`) y `spec impl` (implementación de tareas pendientes). |
| `/do-code` | `impl <plan.md>` y `review` (subagente revisor → `review.md`). |
| `/do-git-flow` | Único propietario de ramas, worktrees, commits, merges y publicación. |
| `k-calidad-codigo` | Calidad, legibilidad y olores de diseño; obligatoria en `/do-code review`. |
| `k-convenciones-backend` | Delega en `.kiro/steering/backend.md` (fuente de verdad). |
| `k-convenciones-frontend` | Delega en `.kiro/steering/frontend.md` (fuente de verdad). |

**Skills importadas de `agent-kit` (en `.opencode/skills/`)**

- `global/k-wiki`: leer y escribir la wiki.

El resto de skills del kit (Angular, Java, Playwright, planes) se importa solo cuando el issue lo necesite.

Reglas de uso:
- Cada skill es un directorio con `SKILL.md`; se seleccionan por su descripción y se leen solo las referencias necesarias.
- `.opencode/skills/` es la fuente operativa de las skills.
- `/do-sdd` usa las plantillas de `.kiro/settings/templates/specs/` y el steering de `.kiro/steering/` para generar specs en `.kiro/specs/<slug>-N/`.
- Las skills propias no ejecutan Git salvo `/do-git-flow` (propietario exclusivo).

---

## 4. Reglas Absolutas de Git (/do-git-flow)

    PROHIBIDO EL GIT MANUAL: Queda estrictamente prohibido ejecutar comandos de Git que modifiquen el repositorio (git branch, git checkout, git merge, git push, git pull, git rebase, git reset, git stash).
    TODA OPERACIÓN VÍA SKILL: Todo el flujo de ramas, worktrees, commits, merges y publicaciones a producción se realiza exclusivamente mediante la skill /do-git-flow. Ninguna otra skill ejecuta comandos Git que modifiquen el repositorio.
    RAMAS BASE Y WORKTREES:
        La carpeta principal (proveedores/) permanece fija en la rama develop y limpia.
        Cada issue se desarrolla en un directorio aislado (worktree) en ../proveedores-wt-<slug>-<N> con sus propios puertos configurados en .env.

Comandos de /do-git-flow

    /do-git-flow issue-create "título" "descripción" [feature|bug] — Crea el issue en GitHub en la columna Todo.
    /do-git-flow issue-start N — Crea la rama <slug>-N y el worktree desde develop, moviendo la tarjeta a In Progress.
    /do-git-flow update — Sincroniza la rama traída de develop en el worktree.
    /do-git-flow commit — Agrupa cambios por intención, crea mensajes de commit estructurados y hace push a GitHub.
    /do-git-flow issue-finish N — Pasa tests, realiza squash merge en develop, hace push, cierra el issue en Done y elimina el worktree.
    /do-git-flow publish — Avanza main hasta develop en GitHub (fast-forward).

Nota: la skill expone exactamente estas operaciones (`issue-create`, `issue-start`, `update`, `commit`, `issue-finish`, `publish`) más los sincronizadores `bajar`/`subir`; `actualizar`, `iniciar` y `finalizar` se aceptan como alias. Este repositorio no usa rama `release`: `publish` avanza `main` hasta `develop` con fast-forward.

---

## 5. Entorno de Desarrollo Local (./devops-desktop.sh)
La aplicación en cada worktree se opera mediante el script Bash de la raíz:

    ./devops-desktop.sh deploy — Compila y arranca los 3 servidores (MariaDB en Docker, backend Spring Boot y frontend Angular).
    ./devops-desktop.sh undeploy — Para los servidores conservando los datos en tmp/db.
    ./devops-desktop.sh status — Muestra el estado de los 3 servidores.
    ./devops-desktop.sh log — Muestra las últimas líneas de tmp/back.log.
    ./devops-desktop.sh delete-db — Borra la base de datos local del worktree para reiniciar con datos de prueba.

---

## 6. Estrategia y Ubicación de Tests
Tests en Backend (backend/)

    Unitarios (JUnit 5 + Mockito) y Arquitectura (ArchUnit): Se ubican en backend/src/test/java/ y se ejecutan dentro del build mediante:

cd backend && mvn package

Tests de Integración y E2E (tests/)

    API REST y E2E (Playwright): Se ubican en tests/api/ y tests/e2e/. Se ejecutan fuera del build, directamente contra la aplicación levantada en el worktree tras reiniciar la base de datos:

cd tests && npm run test:api
cd tests && npm run test:e2e

La verificación final de una spec usa estos comandos; no sustituyen a la revisión de código ni a los tests de backend.

---

## 7. Metodología de Desarrollo (SDD / Plan)

Flujo de aprobación en tres fases: requisitos → diseño → tareas → implementación. La revisión humana es obligatoria en cada fase.

1. **CRUD / feature completa**: `/do-sdd spec create` genera `requirements.md`, `design.md` y `tasks.md` en `.kiro/specs/<slug>-N/` usando las plantillas de `.kiro/settings/templates/specs/` y el steering de `.kiro/steering/`, y se detiene para revisión humana.
2. **Implementación**: `/do-sdd spec impl` en conversación limpia (`/clear`) ejecuta las tareas pendientes (`- [ ]`) de `tasks.md`. Tras cada tarea lanza los tests de backend (`mvn test` en `backend/`); al finalizar todas, lanza los tests API/E2E en `tests/`.
3. **Trabajo no CRUD**: genera un plan `plan_<algo>.md` y ejecuta `/do-code impl plan_<algo>.md` en una conversación nueva.
4. **Revisión de calidad**: ejecuta `/do-code review` antes de finalizar; un subagente revisor verifica el diff y escribe los hallazgos en `review.md`.
5. **Git**: ninguna de estas skills commitea ni hace push; `/do-git-flow commit` es el único responsable de agrupar y subir los cambios.

Reglas de desarrollo:

- Mantén el steering actualizado y verifica la alineación antes de dar una spec por terminada.
- Actúa de forma autónoma dentro del alcance del usuario para completar el trabajo; pregunta solo cuando falte información esencial o la ambigüedad sea crítica.
- **Convenciones**: para Java/SQL manda `.kiro/steering/backend.md`; para TypeScript/HTML manda `.kiro/steering/frontend.md`. Aplica también `k-calidad-codigo` al escribir o revisar código.

---

## 8. Idioma

Piensa en inglés y responde en español. Todo Markdown escrito en ficheros del proyecto (`requirements.md`, `design.md`, `tasks.md`, `research.md`, informes de validación) debe estar en el idioma configurado en `spec.json.language`.
