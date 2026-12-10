import { Component, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { ComunidadAutonoma } from '../../../../api/comunidad-autonoma/comunidad-autonoma.model';

@Component({
  selector: 'app-comunidad-autonoma-listado',
  imports: [RouterLink],
  templateUrl: './comunidad-autonoma-listado.html',
  styleUrl: './comunidad-autonoma-listado.scss',
})

export class ComunidadAutonomaListado {
 
  readonly comunidades = signal<ComunidadAutonoma[]>([

    { codigo: '01', nombre: 'Andalucía' },
    { codigo: '10', nombre: 'Comunitat Valenciana' },
    { codigo: '13', nombre: 'Madrid, Comunidad de' },
  ]);
};