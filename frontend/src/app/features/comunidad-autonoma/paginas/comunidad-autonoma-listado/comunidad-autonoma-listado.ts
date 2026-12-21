import { Component, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { ComunidadAutonomaApi } from '../../../../api/comunidad-autonoma/comunidad-autonoma-api';
import { ComunidadAutonoma } from '../../../../api/comunidad-autonoma/comunidad-autonoma.model';

@Component({
  selector: 'app-comunidad-autonoma-listado',
  imports: [RouterLink],
  templateUrl: './comunidad-autonoma-listado.html',
  styleUrl: './comunidad-autonoma-listado.css',
})
export class ComunidadAutonomaListado {
  private readonly comunidadAutonomaApi = inject(ComunidadAutonomaApi);

  readonly comunidades = signal<ComunidadAutonoma[]>([]);
  readonly aviso = signal('');

  constructor() {
    this.comunidadAutonomaApi.listarTodos().subscribe({
      next: (comunidades: ComunidadAutonoma[]) => this.comunidades.set(comunidades),
      error: () => this.aviso.set('No se ha podido cargar las comunidades autónomas.'),
    });
  }

  borrar(comunidad: ComunidadAutonoma): void {
    if (!confirm(`¿Borrar la comunidad autónoma ${comunidad.nombre}?`)) {
      return;
    }

    this.aviso.set('');
    this.comunidadAutonomaApi.borrar(comunidad.codigo).subscribe({
      next: () => this.comunidades.update((lista) =>
        lista.filter((item) => item.codigo !== comunidad.codigo)),
      error: (error) => this.aviso.set(this.mensajeDeError(error)),
    });
  }

  private mensajeDeError(error: unknown): string {
    const problema = (error as { error?: { detail?: string; errors?: string[] } })?.error;
    if (problema?.errors?.length) {
      return problema.errors.join('. ');
    }
    return problema?.detail ?? 'No se ha podido borrar la comunidad autónoma.';
  }
}
