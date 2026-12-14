import { Component } from '@angular/core';

interface Ubicacion {
  codigo: string;
  nombre: string;
  tipo: string;
  codigoPadre?: string;
}

@Component({
  selector: 'app-ubicacion-listado',
  templateUrl: './ubicacion-listado.html',
  styleUrls: ['./ubicacion-listado.scss']
})
export class UbicacionListadoComponent {
  ubicaciones: Ubicacion[] = [
    { codigo: '1', nombre: 'Provincia de Valencia', tipo: 'PROVINCIA', codigoPadre: undefined },
    { codigo: '1.1', nombre: 'Municipio de Valencia', tipo: 'MUNICIPIO', codigoPadre: '1' },
    { codigo: '1.2', nombre: 'Municipio de Castellón', tipo: 'MUNICIPIO', codigoPadre: '1' },
    { codigo: '2', nombre: 'Provincia de Alicante', tipo: 'PROVINCIA', codigoPadre: undefined },
    { codigo: '2.1', nombre: 'Municipio de Alicante', tipo: 'MUNICIPIO', codigoPadre: '2' },
    { codigo: '2.2', nombre: 'Municipio de Elche', tipo: 'MUNICIPIO', codigoPadre: '2' },
    { codigo: '3', nombre: 'Provincia de Castellón', tipo: 'PROVINCIA', codigoPadre: undefined },
    { codigo: '3.1', nombre: 'Municipio de Castellón', tipo: 'MUNICIPIO', codigoPadre: '3' },
    { codigo: '3.2', nombre: 'Municipio de Benicàssim', tipo: 'MUNICIPIO', codigoPadre: '3' },
  ];
}