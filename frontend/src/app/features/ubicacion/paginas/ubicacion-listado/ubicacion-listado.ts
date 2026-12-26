import { Component, inject, signal, computed } from '@angular/core';
import { RouterLink } from '@angular/router';

import { ComunidadAutonomaApi } from '../../../../api/comunidad-autonoma/comunidad-autonoma-api';
import { ComunidadAutonoma } from '../../../../api/comunidad-autonoma/comunidad-autonoma.model';
import { MunicipioApi } from '../../../../api/municipio/municipio-api';
import { Municipio } from '../../../../api/municipio/municipio.model';
import { ProvinciaApi } from '../../../../api/provincia/provincia-api';
import { Provincia } from '../../../../api/provincia/provincia.model';

@Component({
  selector: 'app-ubicacion-listado',
  imports: [RouterLink],
  templateUrl: './ubicacion-listado.html',
  styleUrl: './ubicacion-listado.css',
  })
export class UbicacionListadoComponent {
  private readonly comunidadAutonomaApi = inject(ComunidadAutonomaApi);
  private readonly provinciaApi = inject(ProvinciaApi);
  private readonly municipioApi = inject(MunicipioApi);

  readonly comunidadSeleccionada = signal<string>('');
  readonly provinciaSeleccionada = signal<string>('');
  readonly municipioSeleccionado = signal<string>('');

  readonly comunidades = signal<ComunidadAutonoma[]>([]);
  readonly provincias = signal<Provincia[]>([]);
  readonly municipios = signal<Municipio[]>([]);

  readonly computedNombreComunidad = computed(() =>
    this.comunidades().find((item) => item.codigo === this.comunidadSeleccionada())?.nombre ?? '',
  );

  readonly computedNombreProvincia = computed(() =>
    this.provincias().find((item) => item.codigo === this.provinciaSeleccionada())?.nombre ?? '',
  );

  readonly computedNombreMunicipio = computed(() =>
    this.municipios().find((item) => item.codigo === this.municipioSeleccionado())?.nombre ?? '',
  );

  ngOnInit(): void {
    this.comunidadAutonomaApi.listarTodos().subscribe({
      next: (comunidades) => this.comunidades.set(comunidades),
      error: () => this.comunidades.set([]),
    });
  }

  cambiarComunidad(codigo: string): void {
    this.comunidadSeleccionada.set(codigo);
    this.provinciaSeleccionada.set('');
    this.municipioSeleccionado.set('');
    this.provincias.set([]);
    this.municipios.set([]);

    const comunidad = this.comunidades().find((item) => item.codigo === codigo);
    if (comunidad?.id == null) {
      return;
    }

    this.provinciaApi.listarPorComunidad(comunidad.id).subscribe({
      next: (provincias) => this.provincias.set(provincias),
      error: () => this.provincias.set([]),
    });
  }

  cambiarProvincia(codigo: string): void {
    this.provinciaSeleccionada.set(codigo);
    this.municipioSeleccionado.set('');
    this.municipios.set([]);

    const provincia = this.provincias().find((item) => item.codigo === codigo);
    if (provincia?.id == null) {
      return;
    }

    this.municipioApi.listarPorProvincia(provincia.id).subscribe({
      next: (municipios) => this.municipios.set(municipios),
      error: () => this.municipios.set([]),
    });
  }

  cambiarMunicipio(codigo: string): void {
    this.municipioSeleccionado.set(codigo);
  }
}