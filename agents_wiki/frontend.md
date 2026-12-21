---
type: tecnico
description: "Arquitectura del frontend Angular: estructura, signals, rutas, formularios y estilos."
---

# Frontend

Cliente web en Angular 22 con componentes standalone y Signals. Sin NgModules.

## Estructura

- `src/app/api/<entidad>/`: modelo y servicio HTTP (`HttpClient`,
  `@Injectable({ providedIn: 'root' })`).
- `src/app/features/<entidad>/paginas/`: páginas enlazadas a rutas (listado, formulario y el
  fichero de rutas de la feature).
- `src/app/features/<entidad>/componentes/`: componentes reutilizables, como las fichas de
  detalle.
- `src/app/app.routes.ts`: rutas raíz con carga perezosa; cada feature exporta sus rutas.
- `src/styles.css`: estilos globales y utilidades compartidas.

## Estado y datos

- Estado con Signals: `signal()`, `.set()` y `.update()`. Sin NgRx ni almacenes externos.
- Servicios inyectados con `inject()`; los componentes se suscriben con
  `subscribe({ next, error })`.
- Los parámetros de ruta y los query params se reciben como **signal inputs** (`input()`), no con
  `ActivatedRoute` ni `snapshot.paramMap`. Requiere `withComponentInputBinding()` en
  `provideRouter`.

## Formularios

- Binding nativo: `[value]` + `(input)` en campos de texto, `(change)` en selects y `(submit)` en
  el formulario con `event.preventDefault()`. Sin `FormsModule` ni `ngModel`.
- El método del componente hace el cast del evento (`event.target as HTMLInputElement`) y
  actualiza el signal.

## Plantillas

- Control de flujo `@if`, `@for` y `@empty`.
- Property binding `[disabled]`, `[value]`, `[routerLink]`, `[class...]`.
- Los errores del backend (`ProblemDetail`) se muestran en un bloque `.c-aviso`.

## Estilos

- CSS plano: sin SCSS ni variables de tema (tokens).
- BEM con prefijo `c-`: bloque `c-<componente>`, elemento `c-<componente>__<parte>` y modificador
  `c-<componente>--<variante>`.
- Utilidades compartidas en `styles.css`: `c-pagina`, `c-boton`, `c-tabla`, `c-formulario`,
  `c-aviso`, `c-vacio`, `c-acciones`.

## Rutas

Cada feature define sus rutas en `paginas/<entidad>.routes.ts` y se carga con `loadChildren`
(o `loadComponent`). La raíz redirige a `/comunidades-autonomas`. Las fichas usan `:codigo` y los
formularios de edición `:codigo<Entidad>`.

## Cómo se arranca

Ver [Compilar y arrancar](comun/compilar-y-arrancar.md).
