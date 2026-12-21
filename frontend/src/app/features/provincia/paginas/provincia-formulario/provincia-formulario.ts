import { Component, inject, input, signal } from '@angular/core';
import { Router } from '@angular/router';

import { ProvinciaApi } from '../../../../api/provincia/provincia-api';
import { Provincia } from '../../../../api/provincia/provincia.model';
import { ComunidadAutonomaApi } from '../../../../api/comunidad-autonoma/comunidad-autonoma-api';
import { ComunidadAutonoma } from '../../../../api/comunidad-autonoma/comunidad-autonoma.model';

@Component({
  selector: 'app-provincia-formulario',
  templateUrl: './provincia-formulario.html',
  styleUrl: './provincia-formulario.css',
})
export class ProvinciaFormulario {
  private readonly provinciaApi = inject(ProvinciaApi);
  private readonly router = inject(Router);
  private readonly comunidadAutonomaApi = inject(ComunidadAutonomaApi);

  codigoProvincia = input<string | null>(null);
  modo: 'crear' | 'editar' = 'crear';
  provincia = signal<Provincia>({
    id: undefined,
    codigo: '',
    nombre: '',
    comunidadAutonomaId: 0,
  });
  idOriginal: number | undefined;
  comunidadesAutonomas = signal<ComunidadAutonoma[]>([]);
  aviso = signal('');

  ngOnInit(): void {
    const codigo = this.codigoProvincia();

    this.comunidadAutonomaApi.listarTodos().subscribe({
      next: (cas) => {
        this.comunidadesAutonomas.set(cas);
        if (codigo) {
          this.cargarProvincia(codigo);
        }
      },
      error: () => {
        this.comunidadesAutonomas.set([]);
        this.aviso.set('No se han podido cargar las comunidades autónomas.');
      },
    });
  }

  private cargarProvincia(codigo: string): void {
    this.provinciaApi.obtenerPorCodigo(codigo).subscribe({
      next: (provincia: Provincia) => {
        this.provincia.set(provincia);
        this.idOriginal = provincia.id;
        this.modo = 'editar';
      },
      error: () => this.aviso.set('No se ha podido cargar la provincia.'),
    });
  }

  cambiarCodigo(event: Event): void {
    this.provincia.update((p) => ({ ...p, codigo: (event.target as HTMLInputElement).value }));
  }

  cambiarNombre(event: Event): void {
    this.provincia.update((p) => ({ ...p, nombre: (event.target as HTMLInputElement).value }));
  }

  cambiarComunidad(event: Event): void {
    this.provincia.update((p) => ({
      ...p,
      comunidadAutonomaId: Number((event.target as HTMLSelectElement).value),
    }));
  }

  guardar(event: Event): void {
    event.preventDefault();
    this.aviso.set('');
    const p = this.provincia();
    if (!p.codigo || !p.nombre || p.comunidadAutonomaId <= 0) {
      this.aviso.set('Completa el código, el nombre y la comunidad autónoma.');
      return;
    }

    if (this.modo === 'crear') {
      this.provinciaApi.crear(p.codigo, p.nombre, p.comunidadAutonomaId).subscribe({
        next: () => this.router.navigate(['/provincias']),
        error: (error) => this.aviso.set(this.mensajeDeError(error)),
      });
    } else {
      this.provinciaApi.actualizar(p.codigo, p.nombre, p.comunidadAutonomaId).subscribe({
        next: () => this.router.navigate(['/provincias']),
        error: (error) => this.aviso.set(this.mensajeDeError(error)),
      });
    }
  }

  volver(): void {
    if (window.history.length > 1) {
      window.history.back();
      return;
    }
    this.router.navigate(['/provincias']);
  }

  cancelar(): void {
    this.volver();
  }

  private mensajeDeError(error: unknown): string {
    const problema = (error as { error?: { detail?: string; errors?: string[] } })?.error;
    if (problema?.errors?.length) {
      return problema.errors.join('. ');
    }
    return problema?.detail ?? 'No se ha podido guardar la provincia.';
  }
}
