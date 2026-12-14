import { Component } from '@angular/core';

interface ComunidadAutonoma {
  codigo: string;
  nombre: string;
}

interface Provincia {
  codigo: string;
  nombre: string;
  comunidadAutonomaCodigo: string;
}

interface Municipio {
  codigo: string;
  nombre: string;
  provinciaCodigo: string;
}

@Component({
  selector: 'app-ubicacion-listado',
  templateUrl: './ubicacion-listado.html',
  styleUrls: ['./ubicacion-listado.scss']
})
export class UbicacionListadoComponent {
  comunidades: ComunidadAutonoma[] = [
    { codigo: '1', nombre: 'Comunidad Autonoma 1' },
    { codigo: '2', nombre: 'Comunidad Autonoma 2' },
    { codigo: '3', nombre: 'Comunidad Autonoma 3' },
  ];

  provincias: Provincia[] = [
    { codigo: '1', nombre: 'Provincia 1', comunidadAutonomaCodigo: '1' },
    { codigo: '2', nombre: 'Provincia 2', comunidadAutonomaCodigo: '1' },
    { codigo: '3', nombre: 'Provincia 3', comunidadAutonomaCodigo: '2' },
    { codigo: '4', nombre: 'Provincia 4', comunidadAutonomaCodigo: '3' },
  ];

  municipios: Municipio[] = [
    { codigo: '1', nombre: 'Municipio 1', provinciaCodigo: '1' },
    { codigo: '2', nombre: 'Municipio 2', provinciaCodigo: '1' },
    { codigo: '3', nombre: 'Municipio 3', provinciaCodigo: '2' },
    { codigo: '4', nombre: 'Municipio 4', provinciaCodigo: '3' },
    { codigo: '5', nombre: 'Municipio 5', provinciaCodigo: '4' },
  ];
}