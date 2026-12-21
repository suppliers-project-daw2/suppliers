import { Routes } from '@angular/router';
import { ProvinciaFicha } from '../componentes/provincia-ficha/provincia-ficha';
import { ProvinciaListadoComponent } from './provincia-listado/provincia-listado';
import { ProvinciaFormulario } from './provincia-formulario/provincia-formulario';

export const PROVINCIA_ROUTES: Routes = [
  {
    path: '',
    component: ProvinciaListadoComponent,
  },
  {
    path: 'formulario',
    component: ProvinciaFormulario,
  },
  {
    path: 'formulario/:codigoProvincia',
    component: ProvinciaFormulario,
  },
  {
    path: ':codigo',
    component: ProvinciaFicha,
  },
];

export const routes = PROVINCIA_ROUTES;