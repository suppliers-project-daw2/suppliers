import { Component, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Municipio } from '../../../../api/municipio/municipio.model';

@Component({
  selector: 'app-municipio-listado',
  imports: [RouterLink],
  templateUrl: './municipio-listado.html',
  styleUrl: './municipio-listado.scss'
})
export class MunicipioListadoComponent {
  readonly municipios = signal<Municipio[]>([
    { codigo: '001', nombre: 'Alzira' },
    { codigo: '002', nombre: 'Gandia' },
    { codigo: '003', nombre: 'Xativa' },
    { codigo: '004', nombre: 'Valencia' },
    { codigo: '005', nombre: 'Mislata' },
  ]);
}