---
type: decision
description: "Decisiones que afectan a todo el proyecto."
---

# Decisiones comunes

## ADR-01 · La wiki es el bundle OKF del proyecto

**Contexto:** la documentación del proyecto estaba repartida entre `README.md`, `.kiro/steering/` y los `SKILL.md`, sin un índice único que dijera qué hay y qué está vigente.

**Decisión:** la documentación viva del proyecto está en `agents_wiki/`, en formato OKF 0.3. `agents.config.js` declara la carpeta de la wiki y `AGENTS.md` manda leer su `index.md` y `wiki-read.md` antes de empezar cualquier tarea.

**Alternativas descartadas:** seguir usando solo `README.md`, porque mezcla presentación, procesos e histórico; usar una carpeta `docs/` sin frontmatter, porque un agente no puede elegir qué leer sin abrir los ficheros.

**Consecuencias:** la wiki cuenta solo cómo es el proyecto ahora y por qué; el histórico queda en Git. Si una página contradice al código, manda el código y se corrige la página.

## ADR-02 · La transacción se delimita en el caso de uso

**Contexto:** las altas fallaban con `TransactionRequiredException` y las consultas por código con
`Session/EntityManager is closed` al mapear relaciones LAZY. Había `@Transactional` repartido entre
servicios y casos de uso, pero los controladores llamaban a los servicios, así que la transacción
del caso de uso no se ejecutaba nunca.

**Decisión:** el caso de uso es la frontera transaccional: `@Transactional` en las escrituras y
`@Transactional(readOnly = true)` en las lecturas. Los casos de uso llaman a los servicios de
dominio, que no llevan anotaciones de transacción, y los controladores solo llaman a los casos de
uso.

**Alternativas descartadas:** anotar los servicios (la transacción quedaría dentro de la lógica de
negocio y un controlador podría saltársela llamándolos directamente); anotar los controladores
(mezcla HTTP con transacciones de negocio); anotar los DAO (demasiado abajo: cada operación sería su
propia transacción y no se podrían agrupar).

**Consecuencias:** toda operación de negocio entra por un caso de uso; una llamada directa a un
servicio puede fallar en escrituras o al tocar relaciones LAZY, porque `open-in-view` está
desactivado.
