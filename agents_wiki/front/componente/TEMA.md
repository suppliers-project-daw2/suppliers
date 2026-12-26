---
type: tema
description: "Patrones de componentes Angular 17/22 (standalone, signals, routes)"
---
# Componentes Angular 17/22

En Angular 17 y versiones posteriores, los schematics del CLI generan componentes con `standalone: true` por defecto. Ya no es necesario añadir esta propiedad de forma explícita en el decorador `@Component`.

## Señales y estado reactivo

- Usar `signal()` para el estado local de los componentes.
- Usar `computed()` para derivados del estado; en las plantillas se invocan con `()` (ej. `{{ computedNombre() }}`).
- Evitar `ngModel` legacy o decoradores `@Input()` cuando el componente es standalone.
- Las propiedades de entrada se gestionan con `input()` si el componente es padre.

## Rutas y lazy loading

- El router de un módulofeature debe definirse en un archivo separado (ej. `ubicacion.routes.ts`) y cargarse con `loadChildren` en `app.routes.ts`.
- El patrón habitual es:

```typescript
// ubicacion.routes.ts
export const UBICACION_ROUTES: Routes = [...];
export const routes = UBICACION_ROUTES;

// app.routes.ts
{
  path: 'ubicacion',
  loadChildren: () => import('./features/ubicacion/paginas/ubicacion.routes').then(m => m.routes),
},
```

- Cada ruta hija puede tener su propio `component` o `children`, según la complejidad.

## Estilos BEM

- Usar la nomenclatura del proyecto: `c-pagina`, `c-pagina__cabecera`, `c-pagina__titulo`, `c-formulario__campo`, `c-boton`, `c-aviso`, etc.
- Los componentes deben aplicar estas clases en sus plantillas HTML, no estilos inline.

## Control de flujo en plantillas HTML

- Usar `@if`, `@else`, `@for (...) track id` y `@empty` en lugar de *ngIf/ngFor/vieja sintaxis.
- Las directivas `@if` y `@for` son parte del nuevo renderizador de Angular y no requieren imports en el componente.

## Inyección funcional

- Usar `inject()` en lugar de inyección por constructor cuando el componente es standalone.
- Las dependencias se marcan con `providedIn: 'root'` en el servicio o se inyectan directamente.

## Ejemplo de componente standalone

```typescript
@Component({
  selector: 'app-ubicacion-listado',
  standalone: true,          // Por defecto en Angular 17+, pero se mantiene por claridad
  imports: [RouterLink],
  templateUrl: './ubicacion-listado.html',
  styleUrl: './ubicacion-listado.css',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class UbicacionListadoComponent {
  readonly comunidadSeleccionada = signal<string>('');
  readonly provincias = signal<Provincia[]>([]);
  readonly municipios = signal<Municipio[]>([]);

  readonly computedNombreComunidad = computed(() =>
    this.comunidades().find((item) => item.codigo === this.comunidadSeleccionada())?.nombre ?? '',
  );

  ngOnInit(): void { ... }
  cambiarComunidad(codigo: string): void { ... }
}
```