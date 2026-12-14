import { Routes } from '@angular/router';

import { UBICACION_ROUTES } from './features/ubicacion/ubicacion.routes';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'comunidad-autonoma',
    pathMatch: 'full',
  },
  {
    path: 'comunidad-autonoma',
    loadChildren: () =>
      import('./features/comunidad-autonoma/paginas/comunidad-autonoma.routes').then(
        (m) => m.COMUNIDAD_AUTONOMA_ROUTES
      ),
  },
  {
    path: 'municipio',
    loadChildren: () =>
      import('./features/municipio/paginas/municipio-listado/municipio.routes').then(
        (m) => m.MUNICIPIO_ROUTES
      ),
  },
  {
    path: 'provincia',
    loadChildren: () =>
      import('./features/provincia/paginas/provincia.routes').then(
        (m) => m.PROVINCIA_ROUTES
      ),
  },
  {
    path: 'ubicacion',
    loadChildren: () =>
      import('./features/ubicacion/ubicacion.routes').then(
        (m) => m.UBICACION_ROUTES
      ),
  },
  {
    path: '**',
    redirectTo: 'comunidad-autonoma',
  },
];