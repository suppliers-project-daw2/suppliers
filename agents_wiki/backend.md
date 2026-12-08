---
type: tecnico
description: Memoria de arquitectura backend con Clean Architecture y JdbcTemplate. Documenta la estructura de módulos y convenciones obligatorias.
---
# Memoria de Arquitectura Backend (Spring Boot)

## Estructura de Módulos (Clean Architecture)

Cada entidad/funcionalidad constituye un módulo independiente dentro del paquete base `es.mislata.proveedores.<modulo>`.

### Capas por Módulo:

1. `domain/model/`: Clase Java tradicional (POJO) con atributos privados, constructores por defecto/parámetros y getters/setters. (NO usar `record`). **Actualmente: `ComunidadAutonoma` con `codigo` y `nombre`**.

2. `domain/repository/`: Interfaz Java (Puerto) con los métodos de lectura/escritura. **Actualmente: `ComunidadAutonomaRepository` con `findAll()`, `findByCodigo()`, `save()`, `deleteByCodigo()`**.

3. `domain/service/`: Interfaz Java (Puerto) de la capa de servicio. **Actualmente: `ComunidadAutonomaService` con `listAll()`, `getByCodigo()`, `save()`, `deleteByCodigo()`**.

4. `domain/service/impl/`: Clase `@Service` que implementa la interfaz de servicio y delega en el repositorio. **Actualmente: `ComunidadAutonomaServiceImpl` inyecta tanto `Repository` como `Dao` según arquitectura punto 2.1**.

5. `domain/dao/`: **Capa punto 2.1 de cesguiro (Arquitectura por Capas)**. Interfaz DAO que define el contrato de acceso a datos, independiente de la tecnología de persistencia. **Actualmente: `ComunidadAutonomaDao` (interfaz) - Firma de métodos: `findAll()`, `findByCodigo()`, `save()`, `deleteByCodigo()`**.

6. `persistence/`: Adaptador de persistencia con `@Repository` que implementa la interfaz del repositorio usando `JdbcTemplate` y SQL nativo. **Actualmente: `ComunidadAutonomaRepositoryImpl` implementa `ComunidadAutonomaRepository` (interfaz domain) y colabora con `ComunidadAutonomaDaoImpl` para operaciones de bajo nivel**.

7. `controller/`: Controlador REST con `@RestController` mapeado en `/api/<modulo-kebab-case>`. **Actualmente: `ComunidadAutonomaController` con inyección por constructor (sin `@Autowired`), 3 endpoints: GET {codigo}, POST, DELETE**.

## Base de Datos

- Migraciones gestionadas con **Flyway** en `src/main/resources/db/migration/V<N>__<descripcion>.sql`.
- Los códigos oficiales (como los del INE) son siempre `VARCHAR` (cadenas de texto en Java `String`) para mantener ceros a la izquierda (ej: `'01'`).
- **Estructura actual de la tabla `comunidad_autonoma`**: `codigo VARCHAR(2) NOT NULL PRIMARY KEY`, `nombre VARCHAR(255) NOT NULL`.

## Reglas Obligatorias (del skill @k-convenciones-backend):

- Usar exclusivamente `JdbcTemplate` (NO usar JPA/Hibernate en la capa de persistencia).
- El modelo debe ser una clase POJO tradicional (atributos privados, getters, setters, constructores).
- Mantener la separación limpia entre interfaces y clases `Impl`.
- **Arquitectura por capas punto 2.1 (cesguiro)**: Estructura obligatoria por módulo:
  1. `domain/dao/<Modulo>Dao.java` → Interfaz DAO (firmas CRUD, sin Spring)
  2. `persistence/dao/impl/<Modulo>DaoImpl.java` → Implementación DAO con JdbcTemplate
  3. `domain/repository/<Modulo>Repository.java` → Interfaz Repository (abstracción dominio)
  4. `persistence/repository/impl/<Modulo>RepositoryImpl.java` → Implementación Repository con JdbcTemplate
  5. `domain/service/<Modulo>Service.java` → Interfaz Service (inyecta Repository + Dao)
  6. `domain/service/impl/<Modulo>ServiceImpl.java` → @Service que orquesta Repository + Dao
  7. `controller/<Modulo>Controller.java` → @RestController, usa Service por inyección constructor
- Las dependencias apuntan hacia el dominio: `controller → application → domain` e `infrastructure → domain`. El dominio nunca depende de las capas externas.
- Los tests de dominio usan mocks de `Repository` y `Dao`; los tests de integración usan la implementación real con H2/MariaDB.

## Migración V1__crear_comunidadautonoma.sql

```sql
CREATE TABLE comunidad_autonoma (
    codigo VARCHAR(2) NOT NULL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL
);
```

## Controlador REST

Los endpoints expuestos son:

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/comunidadautonoma/{codigo}` | Obtener comunidad por código INE (ej: '01', '02') |
| `POST` | `/api/comunidadautonoma` | Crear nueva comunidad (retorna HTTP 201 CREATED) |
| `DELETE` | `/api/comunidadautonoma/{codigo}` | Eliminar comunidad por código |

## Capa de DAO (Arquitectura por Capas Section 2.1 cesguiro)

El módulo implementsa la arquitectura por capas con separación clara entre dominio y persistencia:

### Estructura de la Capa DAO:

| Ubicación | Archivo | Rol |
|-----------|---------|-----|
| `domain/dao/` | `ComunidadAutonomaDao.java` | **Interfaz DAO** - Define el contrato de operaciones de CRUD sin dependencias Spring. Firma: `findAll()`, `findByCodigo(String)`, `save(ComunidadAutonoma)`, `deleteByCodigo(String)`. |
| `persistence/dao/impl/` | `ComunidadAutonomaDaoImpl.java` | **Implementación DAO** - Usa `JdbcTemplate` para ejecutar SQL nativo. Anotada `@Repository`, implementa `ComunidadAutonomaDao`. Inyección de `JdbcTemplate` por convenión del framework. |
| `domain/repository/` | `ComunidadAutonomaRepository.java` | **Interfaz Repository** - Define operaciones de negocio de nivel superior. El dominio depende de esta abstracción. |
| `persistence/repository/impl/` | `ComunidadAutonomaRepositoryImpl.java` | **Implementación Repository** - Implementa `ComunidadAutonomaRepository` usando `JdbcTemplate`. Coordena operaciones de lectura/escritura completas. |
| `domain/service/` | `ComunidadAutonomaService.java` | **Interfaz Service** - Define los casos de uso. Inyecta ambas dependencias: `Repository` + `Dao`. |
| `domain/service/impl/` | `ComunidadAutonomaServiceImpl.java` | **Implementación Service** - `@Service` que delega en Repository y Dao según el flujo de trabajo. Inyección por constructor. |

### Flujo de Dependencias (Inversión de Dependencias):

```
domain/                          ← Capa núcleo, sin dependencias Spring
├── ComunidadAutonoma.java       ← POJO modelo
├── ComunidadAutonomaDao.java    ← Interfaz DAO (firmas CRUD)
└── ComunidadAutonomaRepository.java ← Interfaz Repository (firmas CRUD)

persistence/                     ← Capa detalle, usa JdbcTemplate
├── ComunidadAutonomaDaoImpl.java ← Implementa ComunidadAutonomaDao (JdbcTemplate)
├── ComunidadAutonomaRepositoryImpl.java ← Implementa ComunidadAutonomaRepository (JdbcTemplate)
└── CommunityAutonoma            ← No hay, el modelo está en domain

controller/                      ← Capa presentación, usa Service
└── ComunidadAutonomaController.java ← @RestController, inyección por constructor
```

### Patrones Garantizados:

1. **Inversión de dependencias**: `persistence → domain` (implementa lo que domain define). El dominio nunca depende de `persistence` ni de `Spring`.

2. **Separación de responsabilidades**:
   - `DAO` = operaciones de bajo nivel, SQL nativo, JdbcTemplate
   - `Repository` = operaciones de negocio, lógica de query más compleja
   - `Service` = casos de uso, orquestación, transaccionales

3. **Controller desconocido de persistencia**: El controller inyecta solo `ComunidadAutonomaService`, no toca `JdbcTemplate` ni SQL directamente.

4. **Tests facilitados**: El dominio se puede probar con repositorios simulados (`@Mock`), sin necesidad de levantar BD.