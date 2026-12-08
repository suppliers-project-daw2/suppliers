---
name: k-convenciones-backend
description: Reglas para la creación de nuevos módulos de backend con Clean Architecture y JdbcTemplate.
---

# Skill: Convenciones de Backend

Cuando se solicite un nuevo módulo backend (ej: `comunidadautonoma`), genera la siguiente estructura dentro del paquete `es.mislata.proveedores.<modulo>`:

## Archivos a generar:
1. `src/main/resources/db/migration/V<N>__crear_<modulo>.sql`
2. `domain/model/<Modulo>.java` (Clase Java normal, NO record)
3. `domain/repository/<Modulo>Repository.java` (Interfaz)
4. `domain/dao/<Modulo>Dao.java` (Nueva capa punto 2.1 cesguiro: Interfaz DAO)
5. `domain/service/<Modulo>Service.java` (Interfaz)
6. `domain/service/impl/<Modulo>ServiceImpl.java` (Clase @Service)
7. `persistence/<Modulo>RepositoryImpl.java` (Clase @Repository con JdbcTemplate)
8. `persistence/dao/<Modulo>Dao.java` (Nueva capa punto 2.1 cesguiro: Interfaz DAO)
9. `persistence/dao/impl/<Modulo>DaoImpl.java` (Nueva capa punto 2.1 cesguiro: Implementación DAO con JdbcTemplate)
10. `controller/<Modulo>Controller.java` (Clase @RestController)

## Reglas Obligatorias:
- Usar exclusivamente `JdbcTemplate` (NO usar JPA/Hibernate).
- El modelo debe ser una clase POJO tradicional (atributos privados, getters, setters, constructores).
- Mantener la separación limpia entre interfaces y clases `Impl`.
- **Patrón Arquitectura por Capas (Section 2.1 cesguiro)**: El dominio define interfaces (`Repository`, `Dao`, `Service`); `persistence` implementa ambas (`RepositoryImpl`, `DaoImpl`); el controller usa el Service sin conocer detalles de persistencia.
- Las dependencias apuntan hacia el dominio: `controller → application → domain` e `infrastructure → domain`. El dominio nunca depende de las capas externas.