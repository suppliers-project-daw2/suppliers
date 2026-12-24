---
type: tecnico
description: "Arquitectura del backend Spring Boot: monolito modular, capas, transacciones, persistencia JPA y errores."
---

# Backend

API REST de Proveedores en Spring Boot 4 (Java 25), como monolito modular con Spring Modulith.
El módulo `location` agrupa comunidad autónoma, provincia y municipio.

## Capas

Flujo de una petición:

```text
Controller -> Caso de uso -> Servicio -> Repositorio -> DAO (EntityManager)
```

- **Controller** (`internal/controller`): recibe la petición, valida el DTO y llama al caso de
  uso. Nunca llama a un servicio ni a un repositorio.
- **Caso de uso** (`internal/application/usecase`): delimita la transacción y delega en el
  servicio de dominio. Es la entrada de la lógica de aplicación.
- **Servicio** (`internal/domain/service`): reglas de negocio. No abre transacciones.
- **Repositorio / DAO** (`internal/persistence`): acceso a datos con `EntityManager` y JPQL.

## Transacciones

Se abren en el caso de uso, no en el servicio ni en el controlador:

- Escrituras: `@Transactional`.
- Lecturas: `@Transactional(readOnly = true)`.

Con `spring.jpa.open-in-view=false`, cualquier escritura o acceso a una relación LAZY necesita la
transacción abierta; si no, Hibernate lanza `Session/EntityManager is closed` o
`TransactionRequiredException`. La decisión está en el ADR-02 de [Decisiones](comun/ADR.md).

## Persistencia

- JPA/Hibernate sobre MariaDB. Las entidades JPA viven en `persistence/dao/entity` y los modelos de
  dominio no conocen JPA; los mappers traducen entre ambos.
- Los códigos oficiales (INE) son `String` para conservar los ceros a la izquierda.
- Esquema y datos en migraciones SQL de `src/main/resources/db/migration`.

## DTOs, validación y errores

Los DTO de `internal/controller/dto` son `record` inmutables y se separan por operación:
`<Entidad>Request` en `POST` (con el código INE validado y los campos obligatorios),
`<Entidad>UpdateRequest` en `PUT` (solo los campos modificables) y `<Entidad>Response` para la
salida (`id`, `codigo` como `String` y `nombre`). El controlador valida los DTO de entrada con
`@Valid` y Bean Validation; por ejemplo, `ComunidadAutonomaRequest` exige un `codigo` de dos
dígitos y un `nombre` no vacío de hasta 100 caracteres
(`backend/src/main/java/com/proveedores/location/internal/controller/dto/ComunidadAutonomaRequest.java`).

El código INE es inmutable: el `PUT` lo toma de la ruta (`@PathVariable`) y el DTO de actualización
no lo incluye; los servicios conservan `existente.getCodigo()` al guardar
(`backend/src/main/java/com/proveedores/location/internal/domain/service/impl/ComunidadAutonomaServiceImpl.java:49`).
Así la clave de la entidad no cambia en una actualización y las respuestas siguen devolviendo el
mismo código con sus ceros a la izquierda.

- `GlobalExceptionHandler` responde `ProblemDetail`: **400** para peticiones inválidas (con la
  lista `errors`) y **422** para reglas de negocio (por ejemplo, borrar algo con hijos).

## Modularidad

- `LocationModule` es la API pública del módulo; lo de dentro de `internal/` no se expone.
- `ApplicationModulesTest` verifica los límites entre módulos.
- El backend solo tiene el módulo `location`: los endpoints, modelos, casos de uso y persistencia de
  comunidad autónoma, provincia y municipio viven bajo `com.proveedores.location` (DTOs `record`,
  `Controller -> Caso de uso -> Servicio -> Repositorio/DAO` y JPA). No se mantienen paquetes
  paralelos con implementaciones alternativas de la misma entidad: el código obsoleto se elimina en
  vez de dejarse desactivado, para evitar implementaciones duplicadas y modelos mutables que puedan
  reactivarse o confundirse con la API vigente.

## Cómo se arranca

Ver [Compilar y arrancar](comun/compilar-y-arrancar.md).
