import { Routes } from '@angular/router';
import { ComunidadAutonomaListado } from './comunidad-autonoma-listado/comunidad-autonoma-listado';
import { ComunidadAutonomaFormulario } from './comunidad-autonoma-formulario/comunidad-autonoma-formulario';
import { ComunidadAutonomaFicha } from '../componentes/comunidad-autonoma-ficha/comunidad-autonoma-ficha';

export const COMUNIDAD_AUTONOMA_ROUTES: Routes = [
  {
    path: '',
    component: ComunidadAutonomaListado,
  },
  {
    path: 'formulario',
    component: ComunidadAutonomaFormulario,
  },
  {
    path: 'formulario/:codigoComunidad',
    component: ComunidadAutonomaFormulario,
  },
  {
    path: ':codigo',
    component: ComunidadAutonomaFicha,
  },
];