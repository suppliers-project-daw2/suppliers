# 🪵 Maderas del Turia — Gestión de Proveedores

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Angular](https://img.shields.io/badge/Angular_17+-DD0031?style=flat-square&logo=angular&logoColor=white)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-FF6600?style=flat-square&logo=rabbitmq&logoColor=white)
![Flyway](https://img.shields.io/badge/Flyway-CC0200?style=flat-square&logo=flyway&logoColor=white)

Aplicación web para la **gestión integral de proveedores de materias primas** destinadas a la industria del mueble. Permite administrar el catálogo de productos, el inventario del almacén, las ventas y los pedidos de las fábricas clientes.

Desarrollado como proyecto del ciclo formativo de **Desarrollo de Aplicaciones Web (DAW2)**.

---

## 📑 Índice

- [🪵 Maderas del Turia — Gestión de Proveedores](#-maderas-del-turia--gestión-de-proveedores)
  - [📑 Índice](#-índice)
  - [🌐 1. Descripción del proyecto](#-1-descripción-del-proyecto)
  - [🔗 2. Ecosistema de aplicaciones](#-2-ecosistema-de-aplicaciones)
    - [Comunicación entre aplicaciones](#comunicación-entre-aplicaciones)
  - [🏗️ 3. Arquitectura del proyecto](#️-3-arquitectura-del-proyecto)
    - [3.1. Estructura del repositorio](#31-estructura-del-repositorio)
    - [3.2. Backend](#32-backend)
    - [3.3. Frontend](#33-frontend)
  - [🚀 4. Puesta en marcha](#-4-puesta-en-marcha)
    - [4.1. Requisitos previos](#41-requisitos-previos)
    - [4.2. Backend](#42-backend)
    - [4.3. Frontend](#43-frontend)
  - [👥 5. Perfiles de usuario](#-5-perfiles-de-usuario)
    - [🏭 Cliente — Fábrica de muebles](#-cliente--fábrica-de-muebles)
    - [👷 Trabajador — Maderas del Turia](#-trabajador--maderas-del-turia)
  - [🤖 6. Flujo de trabajo y herramientas](#-6-flujo-de-trabajo-y-herramientas)
    - [6.1. Desarrollo de funcionalidades](#61-desarrollo-de-funcionalidades)
    - [6.2. Mantenimiento y cambios rápidos](#62-mantenimiento-y-cambios-rápidos)
  - [🛠️ 7. Tecnologías utilizadas](#️-7-tecnologías-utilizadas)
  - [👨‍💻 8. Información del proyecto](#-8-información-del-proyecto)

---

## 🌐 1. Descripción del proyecto

**Maderas del Turia** es una empresa ficticia dedicada al suministro de materias primas para fábricas de muebles, ubicada en Quart de Poblet (Valencia).

La aplicación gestiona la actividad comercial y logística de la empresa, teniendo como característica principal el uso de **stock real restrictivo**: las operaciones comerciales están condicionadas por las existencias disponibles en el almacén.

Entre las materias primas comercializadas se encuentran:

- Tableros y derivados de la madera.
- Herrajes y componentes.
- Barnices y acabados.
- Tornillería y otros elementos de montaje.

La aplicación forma parte de un ecosistema de empresas interconectadas que simula el funcionamiento de una cadena de suministro del sector del mueble.

## 🔗 2. Ecosistema de aplicaciones

El proyecto forma parte de un ecosistema compuesto por cinco aplicaciones independientes, desarrolladas con Angular y Spring Boot, que intercambian información mediante **RabbitMQ**.

| Aplicación | Responsabilidad |
|---|---|
| 🛒 **Tienda** | Comercializa muebles a particulares sin mantener existencias propias. Solicita los productos a las fábricas. |
| 🏭 **Fábrica** | Fabrica muebles bajo pedido, vende a tiendas y adquiere materias primas de los proveedores. |
| 🪵 **Proveedores** | Gestiona el almacén, el catálogo de materias primas y las ventas a las fábricas. |
| 🚚 **Transporte** | Gestiona el transporte físico de mercancías entre las distintas empresas. |
| 🏦 **Banco** | Administra las cuentas bancarias, los cobros y las transferencias de las empresas. |

Además, el ecosistema dispone de una **pasarela VISA simulada**, proporcionada por el profesorado, para gestionar los pagos con tarjeta de la tienda.

### Comunicación entre aplicaciones

Las aplicaciones mantienen su independencia y se comunican mediante mensajería asíncrona utilizando RabbitMQ, permitiendo coordinar los procesos de negocio entre las distintas empresas.

---

## 🏗️ 3. Arquitectura del proyecto

El repositorio sigue una estructura **monorepo**, agrupando el backend y el frontend en un único proyecto.

La solución utiliza una arquitectura basada en la separación de responsabilidades, con un backend organizado como monolito modular y un frontend desarrollado mediante componentes standalone.

### 3.1. Estructura del repositorio

```text
suppliers/
├── AGENTS.md
├── README.md
├── agents.config.json
│
├── agents_wiki/
│   └── ...
│
├── .opencode/
│   └── skills/
│       ├── angular-developer/
│       ├── java-spring-framework/
│       └── ...
│
├── backend/
│   ├── pom.xml
│   └── src/
│       └── ...
│
└── frontend/
    ├── package.json
    └── src/
        └── ...
```

| Directorio / Archivo | Descripción |
|---|---|
| `AGENTS.md` | Directivas generales y contexto para los agentes de desarrollo. |
| `agents.config.json` | Configuración del repositorio y de las herramientas de agentes. |
| `agents_wiki/` | Documentación y conocimiento del proyecto indexado mediante OKF. |
| `.opencode/skills/` | Skills especializadas para el desarrollo con las tecnologías utilizadas. |
| `backend/` | API REST desarrollada con Spring Boot. |
| `frontend/` | Aplicación web desarrollada con Angular. |

### 3.2. Backend

El backend está desarrollado con **Java y Spring Boot**, siguiendo una arquitectura de monolito modular.

Cada módulo representa una funcionalidad o área de negocio independiente, delimitada mediante paquetes y con una API pública propia.

**Organización por módulos**

Los módulos se encuentran dentro del paquete raíz:

```text
es.empresa.suppliers.<modulo>
```

El paquete raíz de cada módulo actúa como su punto de acceso público y expone los DTO necesarios para la comunicación con otros módulos.

**Flujo de ejecución**

Las peticiones siguen un flujo de responsabilidades dividido en capas:

```text
HTTP Request
     │
     ▼
 Controller
     │
     ▼
  UseCase
     │
     ▼
  Service
     │
     ▼
RepositoryImpl
     │
     ▼
  DaoImpl
     │
     ▼
 EntityManager
```

**Principales decisiones técnicas**

- **Separación de responsabilidades:** cada capa tiene una función concreta dentro de la aplicación.
- **Inversión de dependencias (DIP):** las interfaces de los repositorios se definen en `domain` y sus implementaciones se encuentran en `persistence`.
- **Persistencia:** acceso a datos mediante JPA y consultas directas utilizando `EntityManager`.
- **Control de versiones de la base de datos:** migraciones gestionadas mediante Flyway.
- **Validación del esquema:** Hibernate utiliza `spring.jpa.hibernate.ddl-auto=validate` para comprobar la correspondencia entre las entidades y la estructura de la base de datos.

### 3.3. Frontend

El frontend está desarrollado con **Angular 17+**, utilizando componentes standalone y un modelo de reactividad basado en Signals.

**Principales decisiones técnicas**

| Área | Implementación |
|---|---|
| Componentes | Standalone Components. |
| Detección de cambios | `ChangeDetectionStrategy.OnPush`. |
| Inyección de dependencias | Función `inject()`. |
| Estado reactivo | `signal()` y `computed()`. |
| Entradas de componentes | `input()`. |
| Navegación | Angular Router. |
| Carga de funcionalidades | Lazy Loading mediante `loadChildren`. |
| Control Flow | `@if`, `@for` y `@empty`. |
| Estilos | Metodología BEM con prefijo `.c-`. |

Las rutas de cada funcionalidad se organizan en archivos independientes:

```text
paginas/
└── <funcionalidad>/
    └── <funcionalidad>.routes.ts
```

Esta organización permite mantener las funcionalidades desacopladas y facilita la evolución del frontend.

---

## 🚀 4. Puesta en marcha

### 4.1. Requisitos previos

Antes de ejecutar el proyecto, es necesario disponer de:

- Java 17/21.
- Maven.
- Node.js 18 o superior.
- npm.
- Una base de datos relacional compatible con la configuración del proyecto.
- RabbitMQ en ejecución.

### 4.2. Backend

1. Acceder al directorio del backend:

```bash
cd backend
```

2. Configurar las credenciales y los parámetros de conexión de la base de datos y RabbitMQ en `src/main/resources/application.yml` o mediante variables de entorno.

3. Ejecutar la aplicación:

```bash
./mvnw spring-boot:run
```

En Windows:

```bash
mvnw.cmd spring-boot:run
```

### 4.3. Frontend

1. Acceder al directorio del frontend:

```bash
cd frontend
```

2. Instalar las dependencias:

```bash
npm install
```

3. Iniciar el servidor de desarrollo:

```bash
npm start
```

La aplicación estará disponible por defecto en:

```text
http://localhost:4200
```

> **Nota:** El backend, la base de datos y RabbitMQ deben estar correctamente configurados y en ejecución para disponer de todas las funcionalidades de la aplicación.

---

## 👥 5. Perfiles de usuario

La aplicación contempla dos perfiles principales, diferenciados por sus responsabilidades dentro del sistema.

### 🏭 Cliente — Fábrica de muebles

Las fábricas utilizan la aplicación para consultar y adquirir materias primas.

Sus principales operaciones son:

- Consultar el catálogo público de materias primas.
- Consultar la disponibilidad de productos.
- Gestionar el carrito de compra.
- Realizar pedidos al proveedor.
- Integrarse programáticamente mediante la API utilizando la cabecera `X-API-Key`.

### 👷 Trabajador — Maderas del Turia

Los trabajadores gestionan la operativa interna de la empresa.

Sus principales operaciones son:

- Gestionar los materiales del catálogo.
- Administrar el almacén y sus existencias.
- Registrar entradas y salidas de mercancía.
- Gestionar los bultos.
- Administrar las ventas y preparar pedidos.
- Confirmar transferencias bancarias.
- Gestionar las operaciones contables.

---

## 🤖 6. Flujo de trabajo y herramientas

El desarrollo del proyecto utiliza **Git, GitHub y agentes de IA** para organizar las tareas, mantener la documentación y facilitar la implementación de funcionalidades.

El trabajo se organiza mediante Issues y ramas o worktrees independientes, siguiendo las directivas definidas en `AGENTS.md`.

### 6.1. Desarrollo de funcionalidades

Para implementar nuevas funcionalidades o resolver incidencias se sigue este flujo:

**1. Crear una Issue y su Worktree**

Se genera una tarea en GitHub y se prepara un entorno de trabajo aislado:

```text
/do-git-issue-create "tipo(ámbito): descripción del trabajo"
```

**2. Planificar e implementar**

Dentro del directorio del worktree se ejecutan los comandos:

```text
/do-plan
/do-plan-aplicar
```

Estos comandos permiten definir el trabajo y aplicar la implementación correspondiente.

**3. Guardar los cambios y actualizar la documentación**

Una vez terminada la implementación:

```text
/do-git-commit
/do-wiki-update
```

**4. Cerrar la Issue y fusionar los cambios**

Desde el directorio principal del repositorio:

```bash
cd ../suppliers
```

Ejecutar:

```text
/do-git-issue-close <NÚMERO_DE_ISSUE>
```

Este paso permite finalizar la tarea y completar el proceso de integración.

### 6.2. Mantenimiento y cambios rápidos

Para modificaciones pequeñas que no requieren un entorno de trabajo independiente, como actualizaciones de documentación o reorganización de skills, se permite trabajar directamente sobre la rama `develop`.

El flujo es el siguiente:

1. Realizar los cambios necesarios en los archivos.
2. Ejecutar:

```text
/do-git-commit
```

Este comando automatiza la creación de la Issue en GitHub, el registro del commit y el cierre de la tarea.

---

## 🛠️ 7. Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java | Lenguaje de programación del backend. |
| Spring Boot | Desarrollo de la API REST. |
| JPA | Persistencia y acceso a datos. |
| EntityManager | Ejecución de consultas y operaciones sobre la base de datos. |
| Flyway | Gestión de migraciones de base de datos. |
| Angular | Desarrollo de la aplicación web. |
| TypeScript | Lenguaje de programación del frontend. |
| RabbitMQ | Comunicación asíncrona entre aplicaciones. |
| Git | Control de versiones. |
| GitHub | Gestión de código, Issues y colaboración. |
| OpenCode / Agent Kit | Asistencia y automatización del flujo de desarrollo. |

---


## 👨‍💻 8. Información del proyecto

| Dato | Información |
|---|---|
| **Realizado por** | Jorge Pérez |
| **Ciclo formativo** | Desarrollo de Aplicaciones Web |
| **Curso** | 2.º DAW |
| **Módulo** | Proyecto |
| **Proyecto** | Maderas del Turia — Gestión de Proveedores |
| **Curso académico** | 2026-2027 |

---

**Proyecto académico — Desarrollo de Aplicaciones Web (DAW2)**

*Gestión de proveedores y suministro de materias primas para la industria del mueble.*