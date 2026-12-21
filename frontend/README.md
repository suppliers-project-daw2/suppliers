# Frontend - Proveedores (Maderas del Turia)

Cliente web en Angular del proyecto **Proveedores (Maderas del Turia)**. Este documento describe
el frontend tal y como está ahora en el repositorio.

---

## 1. Stack

- **Angular 22.1** con componentes standalone (sin NgModules).
- **TypeScript 6** y **RxJS 7.8**.
- **CSS** plano: una hoja global (`src/styles.css`) y una hoja por componente.
- **Vitest** configurado como runner de tests (actualmente sin ficheros de test).
- **Angular CLI** (`@angular/build`) para servir y compilar.

## 2. Estructura

```text
frontend/
├── angular.json
├── package.json
├── proxy.conf.json                     # /api -> http://localhost:8080
└── src/
    ├── index.html
    ├── main.ts                         # bootstrapApplication(App, appConfig)
    ├── styles.css                      # estilos globales y utilidades BEM (c-...)
    └── app/
        ├── app.config.ts               # providers globales
        ├── app.routes.ts               # rutas raíz con carga perezosa
        ├── app.ts / app.html            # componente raíz con <router-outlet />
        ├── api/                        # capa de acceso al backend
        │   ├── comunidad-autonoma/     # comunidad-autonoma-api.ts + .model.ts
        │   ├── provincia/              # provincia-api.ts + .model.ts
        │   └── municipio/              # municipio-api.ts + .model.ts
        └── features/
            ├── comunidad-autonoma/
            │   ├── componentes/comunidad-autonoma-ficha/
            │   └── paginas/
            │       ├── comunidad-autonoma.routes.ts
            │       ├── comunidad-autonoma-listado/
            │       └── comunidad-autonoma-formulario/
            ├── provincia/
            │   ├── componentes/provincia-ficha/
            │   └── paginas/
            │       ├── provincia.routes.ts
            │       ├── provincia-listado/
            │       └── provincia-formulario/
            ├── municipio/
            │   ├── municipio-detalle.component.*
            │   └── paginas/
            │       ├── municipio.routes.ts
            │       ├── municipio-listado/
            │       └── municipio-formulario/
            └── ubicacion/
                └── paginas/ubicacion-listado/   # selector comunidad -> provincia -> municipio
```

## 3. Patrones de código

- **Componentes standalone**: cada uno declara en `imports` solo las directivas que usa.
- **Estado con Signals**: `signal()`, `.set()` y `.update()`. No se usa `NgRx` ni almacenes externos.
- **Inyección de dependencias** con `inject()` (servicios API, `Router`...).
- **Parámetros de ruta como inputs**: los componentes leen `:codigo` o `?provinciaId` con
  `input()`, gracias a `withComponentInputBinding()` del router. No se usa `ActivatedRoute`.
- **Peticiones HTTP**: los servicios de `api/` devuelven `Observable` y los componentes se
  suscriben con `subscribe({ next, error })`.
- **Formularios nativos**: binding `[value]` + evento `(input)` en campos de texto y `(change)` en
  selects; envío con `(submit)` y `event.preventDefault()`. No se usa `FormsModule` ni `ngModel`.
- **Control de flujo**: `@if`, `@for` y `@empty` en las plantillas.
- **Estilos BEM**: clases de componente con prefijo `c-` (ej. `c-provincia-municipios__item`) y
  utilidades compartidas en `styles.css` (`c-pagina`, `c-boton`, `c-tabla`, `c-formulario`,
  `c-aviso`, `c-vacio`...). Sin SCSS ni variables de tema.
- **Errores del backend**: se muestra el mensaje de `ProblemDetail` en un bloque `c-aviso`.

## 4. Rutas

```text
/                          -> redirige a /comunidades-autonomas
/comunidades-autonomas     -> listado
/comunidades-autonomas/formulario                  -> crear
/comunidades-autonomas/formulario/:codigoComunidad -> editar
/comunidades-autonomas/:codigo                     -> ficha

/provincias                -> listado (tabla + panel de municipios)
/provincias/formulario                             -> crear
/provincias/formulario/:codigoProvincia             -> editar
/provincias/:codigo                                -> ficha

/municipios                -> listado (?provinciaId para filtrar)
/municipios/formulario                             -> crear
/municipios/formulario/:codigoMunicipio             -> editar
/municipios/:codigo                                -> detalle

/ubicacion                 -> selector de ubicación encadenado
```

Las rutas raíz se cargan de forma perezosa (`loadChildren` / `loadComponent`). También hay
redirecciones de aliases (`/comunidad-autonoma`, `/comunidades`, `/provincia`) y una ruta
comodín que vuelve a `/comunidades-autonomas`.

## 5. Capa API

Cada servicio es `@Injectable({ providedIn: 'root' })`, inyecta `HttpClient` y apunta al backend
por la ruta relativa `/api/...` (que en desarrollo redirige el proxy de Angular).

| Servicio | Métodos |
|---|---|
| `ComunidadAutonomaApi` | `listarTodos()`, `listarPorId(id)`, `obtenerPorCodigo(codigo)`, `crear(ca)`, `actualizar(codigo, ca)`, `borrar(codigo)` |
| `ProvinciaApi` | `listarTodos()`, `listarPorComunidad(id)`, `obtenerPorCodigo(codigo)`, `crear(codigo, nombre, comunidadAutonomaId)`, `actualizar(codigo, nombre, comunidadAutonomaId)`, `borrar(codigo)` |
| `MunicipioApi` | `listarPorProvincia(id)`, `obtenerPorCodigo(codigo)`, `obtenerPorId(id)`, `crear(codigo, nombre, provinciaId)`, `actualizar(codigo, nombre)`, `borrar(codigo)` |

Modelos:

```ts
interface ComunidadAutonoma { id?: number; codigo: string; nombre: string; }
interface Provincia { id?: number; codigo: string; nombre: string; comunidadAutonomaId: number; }
interface Municipio { id?: number; codigo: string; nombre: string; provinciaId: number; }
```

Los códigos INE se tratan como `String` para conservar los ceros a la izquierda.

## 6. Configuración

`src/app/app.config.ts`:

```ts
providers: [
  provideBrowserGlobalErrorListeners(),
  provideHttpClient(),
  provideRouter(routes, withComponentInputBinding()),
  { provide: LOCALE_ID, useValue: 'es-ES' },
  { provide: DEFAULT_CURRENCY_CODE, useValue: 'EUR' },
]
```

`proxy.conf.json` redirige `/api` a `http://localhost:8080` durante el desarrollo:

```json
{
  "/api": { "target": "http://localhost:8080", "secure": false, "changeOrigin": true }
}
```

## 7. Cómo ejecutarlo

Requisitos: Node.js con npm y el backend arrancado en el puerto 8080.

```bash
cd frontend
npm install
npm start        # ng serve -> http://localhost:4200
```

Otros comandos:

```bash
npm run build    # compila en dist/
npm test         # Vitest (ahora mismo no hay tests de frontend)
```

## 8. Estado actual

- CRUD de comunidades autónomas, provincias y municipios (listar, crear, ver, editar y borrar).
- Listado de provincias con tabla, panel lateral de municipios y enlace a la comunidad de cada
  provincia.
- Selector de ubicación encadenado (`/ubicacion`): comunidad -> provincia -> municipio, pensado
  como base del futuro componente de dirección (calle + CP + municipio) que se incrustará en las
  entidades que lo necesiten.
- Sin autenticación, carrito ni pedidos todavía: el foco actual es el módulo de ubicación.
