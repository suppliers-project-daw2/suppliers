import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'comunidades-autonomas',
    pathMatch: 'full',
  },
  {
    path: 'comunidades-autonomas',
    loadChildren: () =>
      import('./features/comunidad-autonoma/paginas/comunidad-autonoma.routes').then(
        (m) => m.COMUNIDAD_AUTONOMA_ROUTES
      ),
  },
  { path: 'comunidad-autonoma', redirectTo: 'comunidades-autonomas' },
  { path: 'comunidades', redirectTo: 'comunidades-autonomas' },
  {
    path: 'provincias',
    loadChildren: () =>
      import('./features/provincia/paginas/provincia.routes').then((m) => m.PROVINCIA_ROUTES),
  },
  { path: 'provincia', redirectTo: 'provincias' },
  {
    path: 'ubicacion',
    loadComponent: () =>
      import('./features/ubicacion/paginas/ubicacion-listado/ubicacion-listado.component').then(
        (m) => m.UbicacionListadoComponent
      ),
  },
  {
    path: 'municipios',
    loadChildren: () =>
      import('./features/municipio/paginas/municipio.routes').then((m) => m.MUNICIPIO_ROUTES),
  },
  {
    path: 'provincia',
    loadChildren: () =>
      import('./features/provincia/paginas/provincia.routes').then(
        (m) => m.PROVINCIA_ROUTES
      ),
  },
  {
    path: '**',
    redirectTo: 'comunidades-autonomas',
  },
];
