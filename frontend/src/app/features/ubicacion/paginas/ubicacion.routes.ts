import { Routes } from '@angular/router';
import { UbicacionListadoComponent } from './ubicacion-listado/ubicacion-listado';
import { UbicacionFormularioComponent } from './ubicacion-formulario/ubicacion-formulario';

export const UBICACION_ROUTES: Routes = [
  {
    path: '',
    component: UbicacionListadoComponent,
  },
  {
    path: 'nueva',
    component: UbicacionFormularioComponent,
  },
  {
    path: ':id/editar',
    component: UbicacionFormularioComponent,
  },
];

export const routes = UBICACION_ROUTES;