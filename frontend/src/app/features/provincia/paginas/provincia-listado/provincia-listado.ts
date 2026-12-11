import { Component, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Provincia } from '../../../../api/provincia/provincia.model';
import { ProvinciaService } from '../../service/provincia.service';

@Component({
  selector: 'app-provincia-listado',
  imports: [RouterLink],
  templateUrl: './provincia-listado.html',
  styleUrls: ['./provincia-listado.scss']
})
export class ProvinciaListadoComponent {

  readonly provincias = signal<Provincia[]>([]);

  constructor(provinciaService: ProvinciaService) {
    provinciaService.getAll().subscribe({
      next: (provincias) => this.provincias.set(provincias),
      error: (err) => console.error('Error loading provincias:', err)
    });
  }
}