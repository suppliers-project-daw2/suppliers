# backend.md — Convenciones de arquitectura del backend (Spring Boot)

Este fichero es la **única fuente de verdad** para el backend. Cualquier clase Java o fichero SQL que se cree, modifique o revise debe cumplirlo. Cargar siempre antes de tocar `backend/`.

## 1. Stack y ubicación

- Java 25, Spring Boot, Maven (`backend/pom.xml`), MariaDB, Spring Data JPA/Hibernate, Flyway y Spring AMQP (RabbitMQ).
- Código en `backend/src/main/java/`, recursos en `backend/src/main/resources/`, migraciones en `backend/src/main/resources/db/migration/` y tests en `backend/src/test/java/`.
- Un único paquete raíz, coherente con el `groupId` real de `backend/pom.xml` cuando se cree. No inventar paquetes paralelos ni dejar clases en el paquete por defecto.

## 2. Principios y arquitectura (apuntes de referencia)

### 2.1 Arquitectura limpia y dirección de dependencias
- La **arquitectura limpia** protege las reglas de negocio de detalles técnicos y externos (framework, UI, BD, servicios externos). Las reglas se prueban sin levantar infraestructura.
- **Regla de dependencia**: el código depende hacia las políticas de negocio, no hacia los detalles.
- **Inversión de dependencias (DIP)**: el núcleo define las abstracciones (interfaces) que necesita; los detalles externos las implementan.

### 2.2 Organización interna (capas) y despliegue
- Este proyecto se organiza por **capas** (división lógica) y se despliega como **monolito modular** (una única aplicación desplegable con límites explícitos entre capacidades de negocio). No confundir organización interna con estilo de despliegue.
- Enfoques de referencia (para entender decisiones): **capas**, **hexagonal (puertos/adaptadores)** y **cebolla**. La elección concreta del repo es capas + monolito modular; se pueden ajustar según necesidad sin perder el objetivo de proteger el dominio.
- **Monolito modular**: un despliegue, pero cada módulo de negocio tiene límites y API interna explícita; los módulos colaboran dentro del mismo proceso mediante sus APIs públicas. Evita el “monolito desordenado”.

### 2.3 Comunicación
- Dentro del monolito, la comunicación entre módulos puede ser por **llamadas a APIs internas** (síncronas en el mismo proceso) o por **eventos** (asíncronos). Los eventos no implican red ni crean aislamiento transaccional por sí solos.
- Con RabbitMQ (mensajería) el emisor se desacopla del momento de procesamiento; puede haber retrasos y entregas duplicadas: los consumidores deben ser idempotentes.

## 3. Capas y dirección de dependencias

| Capa | Responsabilidad | Prohibido |
|------|-----------------|-----------|
| `controller` | HTTP, DTOs, códigos de respuesta | Reglas de negocio, acceso a repositorios, entidades JPA en la firma |
| `application` | Casos de uso; orquestación y límites transaccionales (`@Transactional`) | Detalles de persistencia o mensajería |
| `domain` | Entidades, objetos de valor, reglas de negocio e interfaces de repositorio | Importar Spring, JPA, Jackson o cualquier clase de `infrastructure`/`controller` |
| `infrastructure` | Adaptadores JPA/Spring Data, RabbitMQ, configuración y clientes externos | Definir reglas de negocio |

- Las dependencias apuntan hacia el dominio: `controller → application → domain` y `infrastructure → domain`. El dominio nunca depende de las capas externas.
- `application` define la interfaz del repositorio que necesita; `infrastructure` la implementa. No se inyecta un `JpaRepository` en un caso de uso.
- Estas reglas se comprueban con ArchUnit en `backend/src/test/java/`.

## 4. Monolito modular: módulos de negocio

- La aplicación se organiza en **módulos de negocio** (por ejemplo `catalog`, `orders`, `users`, `shipping`) dentro del mismo despliegue. Cada módulo agrupa una capacidad concreta y limita cómo la usan otros.
- **API pública del módulo**: lo que otros módulos pueden usar (fachada/servicio de módulo y DTOs del contrato). El resto del código del módulo queda en paquetes **internos** (por convención, bajo `internal` o equivalente).
- Otro módulo **depende del contrato público**, no de implementaciones internas ni de servicios internos del módulo ajeno.
- **Flujos de entrada separados**:
  - Entradas de persona usuaria (HTTP): `Controller → UseCase → Service` (el caso de uso coordina el flujo, aplica comprobaciones de acceso/contexto del usuario antes de llamar al servicio de dominio/aplicación). Los casos de uso representan flujos de entrada; **no** deben llamarse entre sí. Si varios flujos comparten operación, se comparte en el `Service`.
  - Llamadas entre módulos: usan la **API pública del módulo** (`Module → ModuleImpl → Service`), **no** pasan por casos de uso de usuario.

## 5. Modelos privados y relaciones entre módulos

- Los modelos de dominio de cada módulo son **privados** a su implementación interna; otros módulos no deben depender de paquetes internos.
- Para relacionar entidades entre módulos se usan **identificadores** (por ejemplo `UUID` o un tipo definido localmente/contrato), no referencias directas a modelos internos de otro módulo (ej.: `Order` guarda `userId`, `OrderDetail` guarda `productId`). Si se necesitan datos adicionales, se consulta la API pública del módulo propietario.
- Los DTOs expuestos en la API pública del módulo forman parte del contrato; mantenerlos separados de entidades JPA.

## 6. Verificación de límites (ArchUnit / Spring Modulith)

- ArchUnit se usa para reglas de capas y también para límites entre módulos (por ejemplo, prohibir que código fuera de un módulo dependa de `*.internal..` del módulo).
- Si se usa **Spring Modulith**, el modelo modular se deriva de paquetes; la verificación se ejecuta como test (p. ej. `ApplicationModules.verify()`) y ayuda a detectar ciclos, accesos a internos y dependencias no permitidas. Es una comprobación automatizada del modelo, **no** una garantía en tiempo de compilación. ArchUnit sigue siendo útil para reglas finas dentro de cada módulo.
- `package-info.java` puede usarse para declarar interfaces nombradas y dependencias permitidas entre módulos cuando el enfoque lo requiera.

## 7. Reglas de negocio del dominio

- **Stock real restrictivo**: el stock solo se descuenta cuando el pedido pasa a `RECIBIDO` (pago confirmado). Nunca al crear el pedido.
- **Ciclo del pedido**: `PENDIENTE_DE_PAGO → RECIBIDO → (PENDIENTE_DEL_SEGUNDO_PAGO | PREPARADO) → ENVIADO → ENTREGADO`; `CANCELADO` solo desde `PENDIENTE_DE_PAGO` y sin confirmar. Toda transición se valida en el dominio; las demás están prohibidas.
- El cliente se identifica por **CIF**; su `apiKey` es un secreto, nunca un identificador público.
- Importes y precios se expresan con IVA; el cálculo de totales, IVA y divisiones de pago (100 % o 2 × 50 %) es cálculo puro en el dominio, sin E/S ni duplicar la misma decisión en dos clases.
- Los retornos defensivos (`null`, listas vacías) no encubren errores de negocio: se usan excepciones de dominio con significado.

## 8. Persistencia

- Esquema gestionado por Flyway con migraciones `V<n>__descripcion.sql`, secuenciales y acumulativas. **Nunca** editar una migración ya aplicada: se añade una nueva.
- Prohibido `spring.jpa.hibernate.ddl-auto=update` en perfiles compartidos o producción; el esquema lo crea Flyway.
- Los repositorios Spring Data viven solo en `infrastructure` e implementan interfaces declaradas en `domain`.
- `@Transactional` se pone en `application`, no en controladores ni en entidades. Un caso de uso = una transacción. Mantener `spring.jpa.open-in-view=false`.

## 9. API REST

- Prefijo `/api`. Las operaciones documentadas exigen la cabecera `X-API-Key`: `GET /api/materiales`, `POST /api/pedidos`, `POST /api/pedidos/{numero}/cancelacion`.
- DTOs de entrada y salida separados de las entidades. Validación de entrada con Bean Validation en el DTO; el backend valida siempre, aunque el frontend valide la UX.
- Errores coherentes: `400` validación, `401` ausencia de clave/sesión, `403` sin permiso, `404` no encontrado, `409` conflicto de estado o stock. Sin stack traces ni mensajes internos en la respuesta.
- Nombres de recursos en plural y sustantivos en la URL; el número de pedido viaja en el path. Nunca exponer `apiKey`, contraseñas ni el IBAN completo en respuestas públicas.

## 10. Mensajería RabbitMQ

- Escucha: `comercio.transferencia.recibida.{CIF}`, `comercio.pedido.estado.{CIF}`, `comercio.factura.emitida.{CIF}`.
- Publicación: `comercio.pedido.estado.{CIFfabrica}` y `comercio.factura.emitida.{CIFfabrica}`.
- Cada consumidor es **idempotente**: un mensaje repetido no debe descontar stock dos veces ni cambiar un estado ya consolidado. Clave de idempotencia: número de pedido y concepto.
- La confirmación de pago y el estado logístico los decide el evento, no la petición del cliente. Los mensajes se validan antes de aplicarlos.

## 11. Configuración y seguridad

- Secretos y URLs por variables de entorno o perfiles `application-*.yml`; `.env` está ignorado y es específico de cada worktree.
- No fijar puertos en el código: desarrollo usa los puertos configurados en el `.env` del worktree (backend tras el proxy de Angular en `/api`).
- La base de datos local se reinicia con `./devops-desktop.sh delete-db`; el backend no debe asumir datos precargados.

## 12. Verificación

- `cd backend && mvn package` ejecuta JUnit 5 + Mockito y los tests de arquitectura ArchUnit desde `backend/src/test/java/`.
- Mínimo esperado: una prueba por regla de dominio, caso de uso con repositorios simulados, regla ArchUnit de capas y prueba de consumidor/publicador RabbitMQ.
- Los tests de API y E2E no viven aquí: están en `tests/` y se ejecutan contra la aplicación levantada con `npm run test:api` / `npm run test:e2e`.

## 13. Git (regla transversal)

- Ninguna orden de Git que modifique el repositorio se escribe a mano. Todo se hace con `/do-git-flow` (`issue-start`, `update`, `commit`, `issue-finish`, `publish`).
- Las skills de implementación no hacen commit ni push: eso es responsabilidad exclusiva de `/do-git-flow`.