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

## Errores y validación

- Bean Validation en los DTO de entrada.
- `GlobalExceptionHandler` responde `ProblemDetail`: **400** para peticiones inválidas (con la
  lista `errors`) y **422** para reglas de negocio (por ejemplo, borrar algo con hijos).

## Modularidad

- `LocationModule` es la API pública del módulo; lo de dentro de `internal/` no se expone.
- `ApplicationModulesTest` verifica los límites entre módulos.
- El paquete antiguo `com.proveedores.provincia` está excluido del escaneo de componentes.

## Cómo se arranca

Ver [Compilar y arrancar](comun/compilar-y-arrancar.md).
