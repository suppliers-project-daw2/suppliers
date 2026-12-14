import { Routes } from '@angular/router';
import { UbicacionListadoComponent } from './paginas/ubicacion-listado/ubicacion-listado.component';
import { UbicacionModule } from './ubicacion.module';

export const UBICACION_ROUTES: Routes = [
  {
    path: '',
    component: UbicacionListadoComponent,
    data: { module: 'UbicacionModule' }
  },
];