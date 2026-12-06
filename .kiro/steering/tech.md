# tech.md — Contexto técnico

Contexto técnico básico para las skills del proyecto. Las convenciones detalladas y obligatorias son `backend.md` (Java/SQL) y `frontend.md` (TypeScript/HTML); este fichero resume el stack y la arquitectura.

## 1. Stack

### Backend

- **Java 25**, **Spring Boot**, **Maven** (`backend/pom.xml`).
- **MariaDB** + **Spring Data JPA / Hibernate**.
- **Flyway** para el esquema de base de datos.
- **Spring AMQP** para RabbitMQ.
- **JUnit 5 + Mockito** (unitarios) y **ArchUnit** (arquitectura).

### Frontend

- **Angular** con **TypeScript estricto** y **RxJS**.
- Componentes **standalone**, `ChangeDetectionStrategy.OnPush`, señales (`signals`) e `inject()`.
- Formularios reactivos y `HttpClient` centralizado en un `ApiService`.
- Estilos encapsulados por componente; tokens globales en `styles.scss`.

### Tests

- Backend: `cd backend && mvn package` (unitarios, Mockito y ArchUnit).
- API REST y E2E: **Playwright/Chromium** en `tests/`, con `npm run test:api` y `npm run test:e2e` contra la app levantada.

## 2. Arquitectura backend

- **Organización interna**: por **capas** (controller/application/domain/infrastructure). Dirección de dependencias hacia el dominio: `controller → application → domain` e `infrastructure → domain`. El dominio no depende de Spring, JPA, Jackson ni de capas externas.
- **Despliegue**: **monolito modular** (una única aplicación desplegable). Los módulos de negocio tienen límites y APIs internas explícitas; colaboran dentro del mismo proceso mediante sus APIs públicas (o eventos internos cuando aplique). No confundir con “monolito desordenado”.
- `application` declara interfaces de repositorio; `infrastructure` las implementa. No se inyecta un `JpaRepository` en un caso de uso.
- Reglas de capas y límites de módulo verificables con ArchUnit (y, si se adopta, Spring Modulith como complemento). Ver `backend.md` para el detalle.

| Capa | Responsabilidad |
|------|-----------------|
| `controller` | HTTP, DTOs y códigos de respuesta. Sin reglas de negocio ni entidades JPA en la firma. |
| `application` | Casos de uso, orquestación y límites transaccionales (`@Transactional`). |
| `domain` | Entidades, objetos de valor, reglas de negocio e interfaces de repositorio. |
| `infrastructure` | Adaptadores JPA/Spring Data, RabbitMQ, configuración y clientes externos. |

## 3. Persistencia

- Esquema gestionado por **Flyway** con migraciones `V<n>__descripcion.sql`, secuenciales y acumulativas. Nunca se edita una migración ya aplicada.
- Prohibido `spring.jpa.hibernate.ddl-auto=update` en perfiles compartidos o producción.
- `@Transactional` en `application`; `spring.jpa.open-in-view=false`.
- Los repositorios Spring Data viven solo en `infrastructure`.

## 4. API REST

- Prefijo `/api`.
- Operaciones documentadas con cabecera `X-API-Key`: `GET /api/materiales`, `POST /api/pedidos`, `POST /api/pedidos/{numero}/cancelacion`.
- DTOs de entrada/salida separados de las entidades; validación con Bean Validation.
- Errores coherentes: `400` validación, `401` sin clave/sesión, `403` sin permiso, `404` no encontrado, `409` conflicto de estado o stock.
- Nunca se exponen `apiKey`, contraseñas ni el IBAN completo.

## 5. Mensajería RabbitMQ

- **Escucha**: `comercio.transferencia.recibida.{CIF}`, `comercio.pedido.estado.{CIF}` y `comercio.factura.emitida.{CIF}`.
- **Publica**: `comercio.pedido.estado.{CIFfabrica}` y `comercio.factura.emitida.{CIFfabrica}`.
- Cada consumidor es **idempotente**: un mensaje repetido no descuenta stock dos veces ni cambia un estado ya consolidado.
- El evento decide la confirmación de pago y el estado logístico, no la petición del cliente.

## 6. Arquitectura frontend

- `core/`: servicios singleton (`providedIn: 'root'`), interceptor de API, guards de rol y modelos compartidos.
- `features/<dominio>/`: componentes, rutas hijas, servicios y modelos del dominio (`catalogo`, `cliente`, `carrito`, `pedidos`, `almacen`, `ventas`, `contabilidad`, …).
- `shared/`: componentes, directivas y pipes reutilizables, sin lógica de negocio.
- Carga diferida desde `app.routes.ts` con `loadChildren`; un feature no importa ficheros internos de otro.
- La lógica de negocio la calcula el **backend**; el frontend presenta el resultado y valida formato como ayuda.
- Prohibido `any` y las aserciones de tipo que oculten cambios de contrato.

## 7. Entorno de desarrollo local

Cada worktree se opera con `./devops-desktop.sh` y su propio `.env`:

```bash
./devops-desktop.sh deploy      # MariaDB en Docker + backend Spring Boot + frontend Angular
./devops-desktop.sh status
./devops-desktop.sh log
./devops-desktop.sh undeploy    # conserva los datos en tmp/db
./devops-desktop.sh delete-db   # reinicia la base de datos del worktree
```

- Los puertos se toman del `.env` del worktree; nunca se fijan en el código.
- El frontend se sirve en el puerto del `.env` y proxifica `/api` hacia el backend.

## 8. Git y verificación

- Todo el flujo de ramas, worktrees, commits, merges y publicación se hace con `/do-git-flow` (`issue-create`, `issue-start`, `update`, `commit`, `issue-finish`, `publish`, `bajar`, `subir`). Ninguna otra skill ni el usuario ejecutan Git manual.
- Las skills de implementación no ejecutan comandos Git que modifiquen el repositorio: pueden leer `git status`/`git diff`, pero no hacen `add`, `commit`, `push`, `branch`, `merge`, `rebase`, `stash` ni `reset`.
- `/do-git-flow` es el único propietario de Git.
- Verificación completa: `cd backend && mvn package`, `cd tests && npm run test:api` y `cd tests && npm run test:e2e`.
- Los tests API/E2E complementan los tests de backend y la revisión de calidad; no los sustituyen.
