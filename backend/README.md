# Backend - Proveedores (Maderas del Turia)

API REST en Spring Boot del proyecto **Proveedores (Maderas del Turia)**, el proveedor de materias
primas que vende a fábricas de muebles. Este documento describe el backend tal y como está ahora
en el repositorio.

---

## 1. Stack

- **Java 25** y **Spring Boot 4.1.2** (Spring Framework 7).
- **Spring Web MVC** para la API REST.
- **Spring Data JPA + Hibernate** con `EntityManager` para la persistencia.
- **MariaDB** como base de datos de desarrollo (`localhost:3307/proveedores_db`).
- **Bean Validation** (`jakarta.validation`) en los DTO de entrada.
- **Spring Modulith** para el monolito modular y la verificación de límites entre módulos.
- **Flyway** y scripts SQL de esquema y datos INE.
- **Maven** como sistema de construcción.

## 2. Estructura

```text
backend/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/proveedores/
    │   │   ├── ProveedoresApplication.java   # arranque de Spring Boot
    │   │   ├── RootController.java           # GET / -> redirige al frontend
    │   │   └── location/                     # módulo de ubicaciones (monolito modular)
    │   │       ├── LocationModule.java       # API pública del módulo
    │   │       ├── dto/                      # DTO públicos del módulo
    │   │       └── internal/
    │   │           ├── application/         # implementación del módulo y casos de uso
    │   │           ├── controller/          # controladores REST y DTO de entrada/salida
    │   │           ├── domain/              # modelos, repositorios de dominio y servicios
    │   │           └── persistence/         # DAO con EntityManager, entidades y mappers
    │   └── resources/
    │       ├── application.properties
    │       └── db/migration/                 # V1 comunidad, V2 provincia, V3 municipio
    └── test/java/com/proveedores/
        └── ApplicationModulesTest.java      # verifica los límites del monolito modular
```

## 3. Arquitectura

El backend es un **monolito modular** con un módulo principal, `location`, que agrupa las
entidades de ubicación del dominio: **comunidad autónoma, provincia y municipio**.

Dentro del módulo se separan las capas:

- **Controller**: expone los endpoints REST y valida los DTO.
- **Casos de uso** (`internal/application/usecase`): delimitan la transacción con
  `@Transactional` y delegan en los servicios de dominio.
- **Service** (`internal/domain/service`): reglas de negocio puras, sin transacciones propias.
- **Domain**: modelos y contratos de repositorio.
- **Persistence / DAO**: acceso a datos con `EntityManager`, entidades JPA y mappers.

El flujo de una petición es: **Controller -> Caso de uso -> Servicio -> Repositorio/DAO**.

`LocationModule` es la API pública del módulo: lo de dentro de `internal/` no se expone al
exterior. `ProveedoresApplication` excluye del escaneo de componentes el paquete antiguo
`com.proveedores.provincia`, que queda como código legacy desactivado.

## 4. Modelo de dominio

| Entidad | Campos principales | Reglas |
|---|---|---|
| `ComunidadAutonoma` | `id`, `codigo`, `nombre`, `provincias` | El código INE son 2 dígitos |
| `Provincia` | `id`, `codigo`, `nombre`, `comunidadAutonomaId`, `municipios` | Código de 2 dígitos; pertenece a una comunidad |
| `Municipio` | `id`, `codigo`, `nombre`, `provinciaId` | Código INE de 5 dígitos (2 de provincia + 3 de municipio); nombre no vacío; provincia obligatoria |

Los códigos se guardan como `String` para no perder los ceros a la izquierda (`"01"`,
`"46250"`).

## 5. API REST

Base: `http://localhost:8080`. Todas las respuestas son JSON.

### Comunidades autónomas (`/api/comunidades-autonomas`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/comunidades-autonomas` | Lista todas las comunidades |
| GET | `/api/comunidades-autonomas/{codigo}` | Comunidad por código INE |
| GET | `/api/comunidades-autonomas/id/{id}` | Comunidad por id |
| POST | `/api/comunidades-autonomas` | Crea una comunidad (201) |
| PUT | `/api/comunidades-autonomas/{codigo}` | Actualiza el nombre |
| DELETE | `/api/comunidades-autonomas/{codigo}` | Borra si no tiene provincias (204) |

### Provincias (`/api/provincias`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/provincias` | Lista todas las provincias |
| GET | `/api/provincias?comunidadAutonomaId={id}` | Provincias de una comunidad |
| GET | `/api/provincias/{codigo}` | Provincia por código INE |
| GET | `/api/provincias/id/{id}` | Provincia por id |
| POST | `/api/provincias` | Crea una provincia (201) |
| PUT | `/api/provincias/{codigo}` | Actualiza nombre y comunidad |
| DELETE | `/api/provincias/{codigo}` | Borra si no tiene municipios (204) |

### Municipios (`/api/municipios`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/municipios?provinciaId={id}` | Municipios de una provincia (parámetro obligatorio) |
| GET | `/api/municipios/{codigo}` | Municipio por código INE |
| GET | `/api/municipios/id/{id}` | Municipio por id |
| POST | `/api/municipios` | Crea un municipio (201) |
| PUT | `/api/municipios/{codigo}` | Actualiza el nombre |
| DELETE | `/api/municipios/{codigo}` | Borra el municipio (204) |

### Raíz

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/` | Redirige (302) a la URL del frontend configurada en `app.frontend-url` |

## 6. Validación y errores

- Los DTO de entrada llevan anotaciones de Bean Validation (código con formato, nombre
  obligatorio, ids positivos).
- `GlobalExceptionHandler` centraliza las respuestas de error como `ProblemDetail`:
  - **400**: petición inválida; incluye la propiedad `errors` con los mensajes de cada campo.
  - **422**: regla de negocio incumplida (por ejemplo, borrar una comunidad con provincias o
    crear un código duplicado).

## 7. Persistencia y transacciones

- Los DAO usan `EntityManager` con consultas JPQL y entidades JPA (`ComunidadAutonomaEntity`,
  `ProvinciaEntity`, `MunicipioEntity`).
- La transacción se abre en los **casos de uso**: las lecturas con
  `@Transactional(readOnly = true)` y las escrituras con `@Transactional`. Los servicios de
  dominio no llevan anotaciones de transacción; se ejecutan dentro de la del caso de uso.
- Hace falta porque `spring.jpa.open-in-view=false`: las relaciones LAZY y las escrituras
  necesitan una transacción abierta.
- Las migraciones `V1__db_comunidad_autonoma.sql`, `V2__db_provincia.sql` y
  `V3__db_municipio.sql` crean las tablas y cargan los datos INE de España.

## 8. Configuración

`src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mariadb://localhost:3307/proveedores_db?...
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:root}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.open-in-view=false
server.port=8080
app.frontend-url=http://localhost:4200/comunidades-autonomas
```

## 9. Cómo ejecutarlo

Requisitos: Java 25+, Maven y MariaDB escuchando en el puerto 3307 con la base
`proveedores_db`.

```bash
cd backend
mvn spring-boot:run
```

La API queda en `http://localhost:8080`. Para compilar el jar:

```bash
mvn package
```

## 10. Tests

```bash
cd backend
mvn test
```

Actualmente hay un test de arquitectura (`ApplicationModulesTest`) que comprueba que el
monolito modular respeta sus límites con Spring Modulith.

## 11. Estado actual

- El módulo `location` es la parte activa del backend (comunidad, provincia y municipio).
- El paquete `com.proveedores.provincia` es código legacy excluido del escaneo de componentes.
- No hay autenticación, autorización ni seguridad implementadas todavía.
- El frontend consume esta API a través del proxy de Angular en `/api`.
