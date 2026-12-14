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
    { codigo: '1', nombre: 'Comunidad Autonoma' },
    { codigo: '2', nombre: 'Comunidad Autonoma' },
    { codigo: '3', nombre: 'Comunidad Autonoma' },
  ];

  provincias: Provincia[] = [
    { codigo: '1', nombre: 'Provincia', comunidadAutonomaCodigo: '1' },
    { codigo: '2', nombre: 'Provincia', comunidadAutonomaCodigo: '1' },
    { codigo: '3', nombre: 'Provincia', comunidadAutonomaCodigo: '2' },
    { codigo: '4', nombre: 'Provincia', comunidadAutonomaCodigo: '3' },
  ];

  municipios: Municipio[] = [
    { codigo: '1', nombre: 'Municipio', provinciaCodigo: '1' },
    { codigo: '2', nombre: 'Municipio', provinciaCodigo: '1' },
    { codigo: '3', nombre: 'Municipio', provinciaCodigo: '2' },
    { codigo: '4', nombre: 'Municipio', provinciaCodigo: '3' },
    { codigo: '5', nombre: 'Municipio', provinciaCodigo: '4' },
  ];
}