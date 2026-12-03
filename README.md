# Proveedores: Maderas del Turia — Proyecto DAW2

Aplicación web para la gestión integral de un proveedor de materias primas (tableros, herrajes, barnices, tornillería) que vende a fábricas de muebles con **stock real restrictivo**, desarrollada en la 2ª evaluación del ciclo de Desarrollo de Aplicaciones Web (DAW2).

---

## 1. Visión General del Negocio y Ecosistema

El proyecto forma parte de un ecosistema interconectado de 5 aplicaciones independientes desarrolladas en Angular y Spring Boot, que simulan la cadena de suministro comercial del sector del mueble interconectándose a través de RabbitMQ:

* **Tienda**: Vende muebles a particulares sin mantener stock previo (solicita cada unidad a la fábrica).
* **Fábrica**: Produce muebles bajo pedido y los vende a tiendas, comprando materia prima a los proveedores.
* **Proveedores (Maderas del Turia)**: Administra el almacén real en Quart de Poblet (Valencia) y vende materias primas a las fábricas.
* **Transporte (Transportes Levante)**: Realiza los envíos físicos de mercancía entre las distintas empresas.
* **Banco (Banco Mislata)**: Gestiona las cuentas bancarias, cobros y transferencias de todas las empresas.
* **Pasarela VISA**: Entorno simulado por el profesorado para cobros con tarjeta en la tienda.

---

## 2. Arquitectura del Repositorio

El repositorio de la aplicación unifica la capa backend y la capa frontend en un único proyecto:

```text
proveedores/
├── AGENTS.md               # Memoria y reglas de arquitectura para el agente de IA
├── README.md               # Documentación principal del proyecto
├── agents.config.js        # Configuración del proyecto: carpeta de la wiki
├── agents_wiki/            # Wiki OKF: documentación viva del proyecto
├── .opencode/skills/       # Skills activas: propias + Kiro
├── .kiro/                  # SDD (specs), steering y plantillas compartidas
│   ├── settings/templates/specs/
│   ├── specs/
│   └── steering/           # product.md, tech.md, structure.md, backend.md y frontend.md
├── backend/                # API REST en Spring Boot + Java 25 (MariaDB, JPA, Flyway)
│   └── src/
├── frontend/               # Cliente web en Angular (Zona de Clientes y Panel de Trabajador)
│   └── src/
├── tests/                  # Suite de tests de API e integración E2E con Playwright
│   ├── api/
│   └── e2e/
└── scripts/                # Scripts Bash para automatizar tarjetas en GitHub Projects
    ├── issue_create.sh
    ├── issue_in_progress.sh
    └── issue_close.sh

Nota de infraestructura: La configuración de contenedores Docker y scripts de despliegue en servidor de producción se gestionan en un repositorio independiente llamado proveedores-devops.

2.1. Skills y memoria del agente

    Las skills activas están en .opencode/skills/ (el antiguo .opencode/skillls ya no se usa). Cada skill es un directorio con SKILL.md y se seleccionan por su descripción, leyendo solo las referencias necesarias.

    Propias: /do-sdd (spec create / spec impl), /do-code (impl / review), /do-git-flow (único responsable de Git), k-calidad-codigo, k-convenciones-backend y k-convenciones-frontend.

    Kiro, instaladas con npx cc-sdd@latest --opencode-skills --lang es: kiro-spec-init, kiro-spec-requirements, kiro-spec-design, kiro-spec-tasks, kiro-impl, kiro-review, kiro-verify-completion, kiro-debug y kiro-validate-impl.

    Las convenciones de arquitectura están en .kiro/steering/backend.md y .kiro/steering/frontend.md; son la única fuente de verdad para las skills k-convenciones-*. Las skills Kiro leen además product.md, tech.md y structure.md como contexto básico de producto, stack y organización del repositorio.

2.2. Steering y especificaciones

    Steering (.kiro/steering/): reglas y contexto globales del proyecto, siempre vigentes. Ficheros disponibles:

    backend.md: arquitectura Spring Boot, reglas de dominio, persistencia, API, RabbitMQ y tests.
    frontend.md: arquitectura Angular, componentes, estado, API, rutas, estilos y E2E.
    product.md: producto, usuarios, alcance y reglas de negocio.
    tech.md: stack, arquitectura y entorno de desarrollo.
    structure.md: estructura del repositorio y ubicación de cada tipo de cambio.

    Specs (.kiro/specs/): proceso formal de cada feature (requisitos, diseño y tareas) generado por /do-sdd. Es histórico: una vez cerrado el issue, la fuente de verdad es el código.

2.3. Flujo de desarrollo (SDD)

    El proyecto sigue un desarrollo dirigido por especificaciones con aprobación humana en cada fase (requisitos → diseño → tareas → implementación). La opción -y solo acelera aprobaciones, no salta las compuertas de revisión.

    1. CRUD / feature completa: /do-sdd spec create encadena las cuatro skills de especificación y genera requisitos, diseño y tareas en .kiro/specs/<slug>-N/; se detiene para revisión humana.
    2. Implementación: /do-sdd spec impl en una conversación limpia (/clear) invoca /kiro-impl sobre las tareas pendientes de tasks.md, con revisión por tarea (kiro-review), verificación con evidencia fresca (kiro-verify-completion), depuración (kiro-debug) y validación final (kiro-validate-impl).
    3. Trabajo no CRUD: se genera un plan plan_<algo>.md y se ejecuta /do-code impl plan_<algo>.md en una conversación nueva.
    4. Revisión de calidad: /do-code review antes de finalizar; escribe los hallazgos en review.md.
    5. Git: /kiro-impl no commitea: marca tareas y deja los cambios para /do-git-flow commit.
    6. Idioma: el agente piensa en inglés y responde en español; todo Markdown de las specs se escribe en el idioma configurado en spec.json.language.

2.4. Wiki del proyecto

    La documentación viva está en agents_wiki/, en formato OKF 0.3. agents.config.js declara la carpeta y AGENTS.md manda leer agents_wiki/index.md y agents_wiki/wiki-read.md al empezar cualquier tarea; antes de escribir se lee agents_wiki/wiki-update.md.

    Cada skill activa se documenta como un tema en agents_wiki/desarrollo/<skill>/: su TEMA.md es la entrada y las instrucciones completas, referencias, plantillas y subagentes quedan en páginas internas con tags: [noindex]. .opencode/skills/ sigue siendo la fuente operativa.

    Índice: agents_wiki/index.md. Reglas de la wiki: agents_wiki/OKF.md, wiki-read.md y wiki-update.md.

3. Perfiles de Usuario y Funcionalidades
Cliente (Fábrica de Muebles)

    Navegación pública: Consulta del catálogo de materiales con stock disponible y precios con IVA sin registro previo.
    Registro y Autenticación: Alta mediante CIF, IBAN, dirección de entrega normalizada del INE y contraseña.
    Carrito y Pedidos: Añadido de artículos al carrito, tramitación de pedidos con opción de pago único o en 2 plazos del 50%.
    Integración API: Acceso programático mediante la cabecera X-API-Key para consultar el catálogo, realizar pedidos y cancelarlos si están sin pagar.
    Documentación: Descarga en PDF de facturas emitidas y albaranes de envío.

Trabajador (Maderas del Turia)

    Acceso predeterminado: Credenciales iniciales admin / admin.
    Gestión de Almacén: Alta de materiales, bultos (medidas/pesos), categorías y registro de EntradaMaterial para incrementar existencias.
    Operativa de Ventas: Confirmación de transferencias, marcado de pedidos preparados y contratación del transporte.
    Contabilidad: Consulta y desglose del IVA trimestral a pagar a Hacienda y conciliación del saldo teórico en el banco.

4. Ciclo de Vida del Pedido
El pedido es la entidad central del sistema y pasa por 7 estados estrictamente definidos:

               [ PENDIENTE_DE_PAGO ] ──────────► [ CANCELADO ] (Solo sin confirmar)
                        │
       (Llega 1.er pago: 50% o 100%)
                        ▼
                   [ RECIBIDO ] ─── (Factura emitida y Stock descontado)
                        │
      ┌─────────────────┴─────────────────┐
      │ (Falta 50% restante)              │ (Pagado 100%)
      ▼                                   ▼
[ PENDIENTE_DEL_SEGUNDO_PAGO ]     [ PREPARADO ]
      │ (Llega 2º pago)                   │
      └─────────────────┬─────────────────┘
                        ▼ (Recogida del transportista)
                   [ ENVIADO ] ─── (Albarán emitido)
                        │
                        ▼ (Entrega en la fábrica cliente)
                  [ ENTREGADO ]

5. Modelo de Entidades de Base de Datos

    Clientes y Usuarios: Cliente (con CIF e apiKey), Trabajador.
    Catálogo y Almacén: Material (precio, unidad, stock, bulto), Categoria, CategoriaMaterial, EntradaMaterial, Foto.
    Ventas y Carrito: Carrito, LineaCarrito, Pedido, LineaPedido, Pago.
    Logística y Compras: Compra (al transporte), Expedicion, Bulto, PagoCompra, FacturaRecibida, PagoFactura.
    Configuración y Ubicaciones INE: Configuracion, ComunidadAutonoma, Provincia, Municipio.

6. Integraciones (API REST y RabbitMQ)
Endpoints API REST (cabecera X-API-Key obligatoria)

    GET /api/materiales: Consulta del catálogo con precios y existencias.
    POST /api/pedidos: Creación de un pedido (devuelve el IBAN y el número de pedido como concepto).
    POST /api/pedidos/{numero}/cancelacion: Cancelación de un pedido en estado PENDIENTE_DE_PAGO.

RabbitMQ — Escucha

    comercio.transferencia.recibida.{CIF} (Banco): Registra pagos entrantes en el pedido indicado en el concepto.
    comercio.pedido.estado.{CIF} (Transporte): Actualiza el estado de las compras y expediciones.
    comercio.factura.emitida.{CIF} (Transporte): Asocia la factura del envío a la compra correspondiente.

RabbitMQ — Publicación

    comercio.pedido.estado.{CIFfabrica} (Fábrica): Notifica los cambios de estado del pedido (RECIBIDO, PREPARADO, ENVIADO, ENTREGADO, CANCELADO).
    comercio.factura.emitida.{CIFfabrica} (Fábrica): Envía los datos de la factura tras la confirmación del pedido.

7. Entorno de Desarrollo Local (devops-desktop.sh)
La aplicación se gestiona mediante el script unificado ./devops-desktop.sh, que orquesta los tres servidores locales (MariaDB en Docker, backend Spring Boot y frontend Angular):

# Compilar y arrancar la aplicación completa con datos de prueba
./devops-desktop.sh deploy

# Comprobar el estado de los tres servidores
./devops-desktop.sh status

# Mostrar los últimos logs del backend
./devops-desktop.sh log

# Parar la aplicación conservando los datos de la base de datos
./devops-desktop.sh undeploy

# Borrar la base de datos del worktree para reiniciar con datos de prueba
./devops-desktop.sh delete-db

    Frontend: http://localhost:4200 (o el puerto asignado en el .env de tu worktree).
    Backend API: http://localhost:8080/api (proxyficado a través de Angular en /api).

8. Flujo de Trabajo en Git (/do-git-flow)
Atención: Ningún comando de Git que modifique el repositorio se escribe a mano. Se utiliza la skill /do-git-flow, también desde las skills Kiro: /kiro-impl solo marca tareas y delega el commit en /do-git-flow commit.

    main: Rama por defecto en GitHub y rama de producción.
    develop: Rama de integración local.
    Worktrees independientes: Cada issue se desarrolla en un directorio aislado (../proveedores-wt-<slug>-<N>) con sus propios puertos asignados en .env.

Comandos del ciclo de vida de un Issue:

    Crear el Issue: /do-git-flow issue-create "Título" "Descripción" [feature|bug]
    Iniciar el Issue: /do-git-flow issue-start N (Crea rama y worktree desde develop)
    Sincronizar cambios: /do-git-flow update (Trae lo último de develop a la rama)
    Hacer Commits y Push: /do-git-flow commit (Agrupa cambios y sube a GitHub)
    Finalizar el Issue: /do-git-flow issue-finish N (Pasa tests, squash merge a develop y borra worktree)
    Publicar a Producción: /do-git-flow publish (Avanza main hasta develop)

9. Estrategia de Testing
El proyecto aplica cuatro niveles de verificación automatizada:

# Unitarios y Arquitectura (JUnit 5, Mockito, ArchUnit)
cd backend && mvn package

# Tests de API REST y E2E en navegador Chromium (Playwright)
cd tests && npm run test:api
cd tests && npm run test:e2e

    /kiro-validate-impl <feature> actúa como compuerta final de la spec; complementa estos comandos, no los sustituye.
    /do-test <tipo> create: Genera la suite de tests unitarios, de arquitectura, API o E2E.
    /do-test <tipo> repair: Analiza fallos de tests y decide si actualizar el test (cambio intencionado) o reparar el código (regresión).

10. Despliegue en Producción (devops-cloud.sh)
El despliegue en servidor de producción se gestiona desde el repositorio proveedores-devops:

# En el ordenador local o servidor remoto:
./devops-cloud.sh deploy main
./devops-cloud.sh status main
./devops-cloud.sh log main
./devops-cloud.sh undeploy main

Autor

    Desarrollado por: **Jorge Pérez**
    Curso: DAW2 — CIPFP Mislata (2ª Evaluación)


---