import { Routes } from '@angular/router';
import { MunicipioListadoComponent } from './municipio-listado/municipio-listado.component';
import { MunicipioFormularioComponent } from './municipio-formulario/municipio-formulario.component';
import { MunicipioFicha } from '../componentes/municipio-ficha/municipio-ficha';

export const MUNICIPIO_ROUTES: Routes = [
  {
    path: '',
    component: MunicipioListadoComponent,
  },
  {
    path: 'formulario',
    component: MunicipioFormularioComponent,
  },
  {
    path: 'formulario/:codigoMunicipio',
    component: MunicipioFormularioComponent,
  },
  {
    path: ':codigo',
    component: MunicipioFicha,
  },
];
