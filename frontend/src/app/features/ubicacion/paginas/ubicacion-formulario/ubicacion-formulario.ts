import { Component, inject, signal } from '@angular/core';
import { Router } from '@angular/router';

import { ComunidadAutonomaApi } from '../../../../api/comunidad-autonoma/comunidad-autonoma-api';
import { ProvinciaApi } from '../../../../api/provincia/provincia-api';
import { MunicipioApi } from '../../../../api/municipio/municipio-api';

import { ComunidadAutonoma } from '../../../../api/comunidad-autonoma/comunidad-autonoma.model';
import { Provincia } from '../../../../api/provincia/provincia.model';
import { Municipio } from '../../../../api/municipio/municipio.model';

@Component({
  selector: 'app-ubicacion-formulario',

  templateUrl: './ubicacion-formulario.html',
  styleUrl: './ubicacion-formulario.css',
  })
export class UbicacionFormularioComponent {
  private readonly router = inject(Router);
  private readonly comunidadAutonomaApi = inject(ComunidadAutonomaApi);
  private readonly provinciaApi = inject(ProvinciaApi);
  private readonly municipioApi = inject(MunicipioApi);

  readonly modoEdicion = signal<boolean>(false);
  readonly codigoEdicion = signal<string | null>(null);

  readonly comunidades = signal<ComunidadAutonoma[]>([]);
  readonly provincias = signal<Provincia[]>([]);
  readonly municipios = signal<Municipio[]>([]);

  readonly selectedComunidad = signal<ComunidadAutonoma | null>(null);
  readonly selectedProvincia = signal<Provincia | null>(null);
  readonly selectedMunicipio = signal<Municipio | null>(null);

  readonly form = {
    codigo: signal<string>(''),
    nombre: signal<string>(''),
    comunidadAutonomaCodigo: signal<string>(''),
    provinciaCodigo: signal<string>(''),
    municipioCodigo: signal<string>(''),
  };

  ngOnInit(): void {
    this.cargarComunidades();
  }

  cargarComunidades(): void {
    this.comunidadAutonomaApi.listarTodos().subscribe({
      next: (comunidades) => this.comunidades.set(comunidades),
      error: () => this.comunidades.set([]),
    });
  }

  onComunidadChange(event: Event): void {
    const select = event.target as HTMLSelectElement;
    const codigo = select.value;
    const selected = this.comunidades().find((c) => c.codigo === codigo);
    this.selectedComunidad.set(selected ?? null);
    if (selected?.id) {
      this.provinciaApi.listarPorComunidad(selected!.id).subscribe({
        next: (provincias) => this.provincias.set(provincias),
        error: () => this.provincias.set([]),
      });
    } else {
      this.provincias.set([]);
    }
  }

  onProvinciaChange(event: Event): void {
    const select = event.target as HTMLSelectElement;
    const codigo = select.value;
    const selected = this.provincias().find((p) => p.codigo === codigo);
    this.selectedProvincia.set(selected ?? null);
    if (selected?.id) {
      this.municipioApi.listarPorProvincia(selected!.id).subscribe({
        next: (municipios) => this.municipios.set(municipios),
        error: () => this.municipios.set([]),
      });
    } else {
      this.municipios.set([]);
    }
  }

  onCancelar(): void {
    this.router.navigate(['/ubicacion']);
  }

  onGuardar(): void {
    // Validación simple
    if (!this.form.nombre() || !this.form.comunidadAutonomaCodigo()) {
      return;
    }

    if (this.modoEdicion()) {
      // Actualizar existente
      // this.ubicacionApi.actualizar(this.form.codigo()!, this.form);
    } else {
      // Crear nueva
      // this.ubicacionApi.crear(this.form);
    }

    this.router.navigate(['/ubicacion']);
  }
}