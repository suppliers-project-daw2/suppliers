import { Component, inject, input, OnInit, signal } from '@angular/core';
import { Router } from '@angular/router';

import { MunicipioApi } from '../../../../api/municipio/municipio-api';
import { ProvinciaApi } from '../../../../api/provincia/provincia-api';
import { Provincia } from '../../../../api/provincia/provincia.model';

@Component({
  selector: 'app-municipio-formulario',
  templateUrl: './municipio-formulario.component.html',
  styleUrl: './municipio-formulario.component.css',
})
export class MunicipioFormularioComponent implements OnInit {
  private readonly municipioApi = inject(MunicipioApi);
  private readonly provinciaApi = inject(ProvinciaApi);
  private readonly router = inject(Router);

  readonly codigoMunicipio = input<string | null>(null);
  readonly modoEdicion = signal(false);
  readonly provincias = signal<Provincia[]>([]);
  readonly codigo = signal('');
  readonly nombre = signal('');
  readonly provinciaId = signal<number | null>(null);
  readonly aviso = signal('');

  ngOnInit(): void {
    const codigo = this.codigoMunicipio();

    this.provinciaApi.listarTodos().subscribe({
      next: (provincias) => {
        this.provincias.set(provincias);
        if (codigo) {
          this.cargarMunicipio(codigo);
        }
      },
      error: () => this.aviso.set('No se han podido cargar las provincias.'),
    });
  }

  private cargarMunicipio(codigo: string): void {
    this.municipioApi.obtenerPorCodigo(codigo).subscribe({
      next: (municipio) => {
        this.codigo.set(municipio.codigo);
        this.nombre.set(municipio.nombre);
        this.provinciaId.set(municipio.provinciaId);
        this.modoEdicion.set(true);
      },
      error: () => this.aviso.set('No se ha podido cargar el municipio.'),
    });
  }

  cambiarCodigo(event: Event): void {
    this.codigo.set((event.target as HTMLInputElement).value);
  }

  cambiarNombre(event: Event): void {
    this.nombre.set((event.target as HTMLInputElement).value);
  }

  cambiarProvincia(event: Event): void {
    const valor = (event.target as HTMLSelectElement).value;
    this.provinciaId.set(valor ? Number(valor) : null);
  }

  guardar(event: Event): void {
    event.preventDefault();
    this.aviso.set('');
    const provinciaId = this.provinciaId();
    if (provinciaId == null) {
      this.aviso.set('Selecciona una provincia.');
      return;
    }

    if (this.modoEdicion()) {
      this.municipioApi.actualizar(this.codigo(), this.nombre().trim()).subscribe({
        next: () => this.router.navigate(['/municipios'], { queryParams: { provinciaId } }),
        error: (error) => this.aviso.set(this.mensajeDeError(error)),
      });
      return;
    }

    this.municipioApi.crear(this.codigo().trim(), this.nombre().trim(), provinciaId).subscribe({
      next: () => this.router.navigate(['/municipios'], { queryParams: { provinciaId } }),
      error: (error) => this.aviso.set(this.mensajeDeError(error)),
    });
  }

  volver(): void {
    if (window.history.length > 1) {
      window.history.back();
      return;
    }
    this.router.navigate(['/municipios']);
  }

  cancelar(): void {
    this.volver();
  }

  private mensajeDeError(error: unknown): string {
    const problema = (error as { error?: { detail?: string; errors?: string[] } })?.error;
    if (problema?.errors?.length) {
      return problema.errors.join('. ');
    }
    return problema?.detail ?? 'No se ha podido guardar el municipio.';
  }
}
