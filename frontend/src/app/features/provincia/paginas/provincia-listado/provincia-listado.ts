import { Component, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';

import { Provincia } from '../../../../api/provincia/provincia.model';
import { ProvinciaApi } from '../../../../api/provincia/provincia-api';
import { MunicipioApi } from '../../../../api/municipio/municipio-api';
import { Municipio } from '../../../../api/municipio/municipio.model';
import { ComunidadAutonomaApi } from '../../../../api/comunidad-autonoma/comunidad-autonoma-api';
import { ComunidadAutonoma } from '../../../../api/comunidad-autonoma/comunidad-autonoma.model';

@Component({
  selector: 'app-provincia-listado',
  imports: [RouterLink],
  templateUrl: './provincia-listado.html',
  styleUrl: './provincia-listado.css',
})
export class ProvinciaListadoComponent {
  private readonly provinciaApi = inject(ProvinciaApi);
  private readonly municipioApi = inject(MunicipioApi);
  private readonly comunidadAutonomaApi = inject(ComunidadAutonomaApi);

  readonly comunidades = signal<ComunidadAutonoma[]>([]);
  readonly provincias = signal<Provincia[]>([]);
  readonly municipiosProvincia = signal<Municipio[]>([]);
  readonly provinciaSeleccionada = signal<string>('');
  readonly provinciaSeleccionadaId = signal<number | null>(null);
  readonly aviso = signal('');

  constructor() {
    this.comunidadAutonomaApi.listarTodos().subscribe({
      next: (comunidades) => this.comunidades.set(comunidades),
      error: () => this.comunidades.set([]),
    });

    this.provinciaApi.listarTodos().subscribe({
      next: (provincias: Provincia[]) => {
        this.provincias.set(provincias);
        const primera = provincias[0];
        if (primera) {
          this.cargarMunicipios(primera);
        }
      },
      error: () => this.aviso.set('No se han podido cargar las provincias.'),
    });
  }

  cargarMunicipios(provincia: Provincia): void {
    if (provincia.id == null) {
      return;
    }

    this.provinciaSeleccionada.set(provincia.nombre);
    this.provinciaSeleccionadaId.set(provincia.id);
    this.municipioApi.listarPorProvincia(provincia.id).subscribe({
      next: (municipios: Municipio[]) => {
        this.municipiosProvincia.set(municipios);
      },
      error: () => this.aviso.set('No se han podido cargar los municipios.'),
    });
  }

  comunidadDe(provincia: Provincia): ComunidadAutonoma | undefined {
    return this.comunidades().find((ca) => ca.id === provincia.comunidadAutonomaId);
  }

  borrar(provincia: Provincia): void {
    if (!confirm(`¿Borrar la provincia ${provincia.nombre}?`)) {
      return;
    }

    this.aviso.set('');
    this.provinciaApi.borrar(provincia.codigo).subscribe({
      next: () => {
        this.provincias.update((lista) => lista.filter((item) => item.codigo !== provincia.codigo));
        if (this.provinciaSeleccionadaId() === provincia.id) {
          this.provinciaSeleccionada.set('');
          this.provinciaSeleccionadaId.set(null);
          this.municipiosProvincia.set([]);
        }
      },
      error: (error) => this.aviso.set(this.mensajeDeError(error)),
    });
  }

  private mensajeDeError(error: unknown): string {
    const problema = (error as { error?: { detail?: string; errors?: string[] } })?.error;
    if (problema?.errors?.length) {
      return problema.errors.join('. ');
    }
    return problema?.detail ?? 'No se ha podido borrar la provincia.';
  }
}
