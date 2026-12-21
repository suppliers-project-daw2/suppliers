import { Component, inject, input, signal } from '@angular/core';
import { RouterLink } from '@angular/router';

import { MunicipioApi } from '../../../../api/municipio/municipio-api';
import { Municipio } from '../../../../api/municipio/municipio.model';

@Component({
  selector: 'app-municipio-listado',
  imports: [RouterLink],
  templateUrl: './municipio-listado.component.html',
  styleUrl: './municipio-listado.component.css',
})
export class MunicipioListadoComponent {
  private readonly municipioApi = inject(MunicipioApi);

  readonly provinciaId = input<string | null>(null);
  readonly municipios = signal<Municipio[]>([]);
  readonly aviso = signal('');

  ngOnInit(): void {
    const provinciaId = Number(this.provinciaId() ?? 1);
    this.municipioApi.listarPorProvincia(provinciaId).subscribe({
      next: (municipios: Municipio[]) => {
        this.municipios.set(municipios);
      },
      error: () => {
        this.aviso.set('No se han podido cargar los municipios.');
      },
    });
  }

  borrar(municipio: Municipio): void {
    if (!confirm(`¿Borrar el municipio ${municipio.nombre}?`)) {
      return;
    }

    this.aviso.set('');
    this.municipioApi.borrar(municipio.codigo).subscribe({
      next: () => this.municipios.update((lista) =>
        lista.filter((item) => item.codigo !== municipio.codigo)),
      error: (error) => this.aviso.set(this.mensajeDeError(error)),
    });
  }

  private mensajeDeError(error: unknown): string {
    const problema = (error as { error?: { detail?: string; errors?: string[] } })?.error;
    if (problema?.errors?.length) {
      return problema.errors.join('. ');
    }
    return problema?.detail ?? 'No se ha podido borrar el municipio.';
  }
}
