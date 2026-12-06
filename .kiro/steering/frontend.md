# frontend.md — Convenciones de arquitectura del frontend (Angular)

Este fichero es la **única fuente de verdad** para el frontend. Cualquier componente TypeScript o plantilla HTML que se cree, modifique o revise debe cumplirlo. Cargar siempre antes de tocar `frontend/`.

## 1. Stack y ubicación

- Angular con TypeScript estricto y RxJS. Código en `frontend/src/app/`, recursos en `frontend/src/assets/`.
- Dos áreas claramente separadas: **Zona de Clientes** (catálogo público, registro/autenticación, carrito, pedidos, facturas y albaranes) y **Panel de Trabajador** (almacén, ventas, contabilidad). Un feature de una zona no se monta dentro de la otra.

## 2. Estructura de carpetas

- `core/`: servicios singleton (`providedIn: 'root'`), interceptor de API, guards de rol y modelos compartidos. Una sola instancia de cada servicio.
- `features/<dominio>/`: componentes, rutas hijas, servicios y modelos propios de ese dominio (`catalogo`, `cliente`, `carrito`, `pedidos`, `almacen`, `ventas`, `contabilidad`, …).
- `shared/`: componentes, directivas y pipes reutilizables. Sin lógica de negocio ni servicios de dominio.
- Un feature **no** importa ficheros internos de otro feature: se comparte exclusivamente a través de `core/` o `shared/`.
- Carga diferida desde `app.routes.ts` mediante `loadChildren` de las rutas de cada feature.

## 3. Componentes, tipos y estado

- Componentes **standalone** por defecto, `ChangeDetectionStrategy.OnPush`, señales (`signals`) para estado local e `inject()` para resolver dependencias.
- Prohibido `any` y las aserciones de tipo que oculten cambios de contrato. Los modelos TypeScript espejean los DTOs del backend y se definen una sola vez: en `core/models/` si son compartidos, en el feature si son privados.
- La lógica de negocio (IVA, totales, estados del pedido, disponibilidad real de stock) la calcula el **backend**. El frontend presenta el resultado y valida formato como ayuda, nunca como autorización.
- Formularios **reactivos**. La validación de CIF, IBAN y dirección del INE es orientativa en la UI; la validación definitiva es del backend.
- El carrito vive en un único servicio de `core` con signal/RxJS. No duplicar su estado en varios componentes ni derivar totales en la plantilla.
- No almacenar secretos (API keys, contraseñas, IBAN completo) en `localStorage`/`sessionStorage`.

## 4. Comunicación con la API

- Un único `ApiService` con `HttpClient`. Base `/api`, proxyficada en desarrollo hacia el backend del worktree; el puerto se toma del `.env` del worktree, nunca escrito a mano en el código.
- Manejo de errores centralizado en un interceptor: `400/401/403/404/409` se traducen a mensajes de usuario. Nunca mostrar stack traces ni detalles internos.
- La cabecera `X-API-Key` pertenece a las integraciones programáticas descritas en el README. La persona que usa la web autentica con su sesión/rol: no incrustar claves API en el bundle ni en el cliente.
- Las respuestas se tipan contra los modelos compartidos; no usar `as` forzados para ignorar discrepancias con el backend.

## 5. Rutas, navegación y permisos

- Públicas: catálogo y registro. Protegidas: `/cliente/**` y `/trabajador/**`, con guard que comprueba el rol.
- Cada feature exporta sus rutas hijas; `app.routes.ts` solo orquesta la carga diferida.
- Navegación con `RouterLink` y `Router`; prohibido `window.location` para cambios de ruta internos.

## 6. Estilos y accesibilidad

- Estilos encapsulados por componente. Solo `styles.scss` define tokens globales compartidos (colores, tipografía, espaciado).
- Sin librerías de componentes externas sin una decisión explícita del proyecto; los controles reutilizables se construyen en `shared/`.
- Formularios con etiquetas asociadas y mensajes de error accesibles; `aria-*` cuando el control no sea un elemento nativo.

## 7. Verificación

- Los cambios se validan contra la aplicación levantada en el worktree (`./devops-desktop.sh deploy`) con `cd tests && npm run test:e2e` (Playwright) y `npm run test:api` para los contratos.
- No sustituir la cobertura E2E de los flujos críticos por pruebas unitarias de componentes.
- Los tests unitarios/architectura del backend se ejecutan aparte con `cd backend && mvn package`.

## 8. Git (regla transversal)

- Ninguna orden de Git que modifique el repositorio se escribe a mano. Todo se hace con `/do-git-flow` (`issue-start`, `update`, `commit`, `issue-finish`, `publish`).
- Las skills de implementación no hacen commit ni push: eso es responsabilidad exclusiva de `/do-git-flow`.