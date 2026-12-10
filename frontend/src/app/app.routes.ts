import { Routes } from '@angular/router';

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
    path: '**',
    redirectTo: 'comunidad-autonoma',
  },
];