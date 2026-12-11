import { Component } from '@angular/core';

interface Provincia {
  codigo: string;
  nombre: string;
}

@Component({
  selector: 'app-provincia-listado',
  templateUrl: './provincia-listado.html',
  styleUrls: ['./provincia-listado.scss']
})
export class ProvinciaListadoComponent {
  provincias: Provincia[] = [
    { codigo: 'AL', nombre: 'Almería' },
    { codigo: 'CA', nombre: 'Cádiz' },
    { codigo: 'CO', nombre: 'Córdoba' },
    { codigo: 'GR', nombre: 'Granada' },
    { codigo: 'JA', nombre: 'Jaén' },
    { codigo: 'MÁ', nombre: 'Málaga' },
    { codigo: 'SE', nombre: 'Sevilla' }
  ];
}