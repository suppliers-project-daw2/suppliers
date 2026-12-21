import { Component, inject, input, signal } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { ComunidadAutonomaApi } from '../../../../api/comunidad-autonoma/comunidad-autonoma-api';
import { ComunidadAutonoma } from '../../../../api/comunidad-autonoma/comunidad-autonoma.model';

@Component({
  selector: 'mlt-comunidad-autonoma-formulario',
  imports: [RouterLink],
  templateUrl: './comunidad-autonoma-formulario.html',
  styleUrl: './comunidad-autonoma-formulario.css',
})
export class ComunidadAutonomaFormulario {
  private readonly comunidadAutonomaApi = inject(ComunidadAutonomaApi);
  private readonly router = inject(Router);

  codigoComunidad = input<string | null>(null);
  modoEdicion = signal(false);
  id = signal<number | null>(null);
  codigo = signal('');
  nombre = signal('');
  aviso = signal('');

  ngOnInit(): void {
    const codigo = this.codigoComunidad();
    if (codigo) {
      this.cargarParaEditar(codigo);
    }
  }

  cambiarCodigo(event: Event): void {
    this.codigo.set((event.target as HTMLInputElement).value);
  }

  cambiarNombre(event: Event): void {
    this.nombre.set((event.target as HTMLInputElement).value);
  }

  guardar(event: Event): void {
    event.preventDefault();
    this.aviso.set('');
    const comunidad: ComunidadAutonoma = {
      codigo: this.codigo().trim(),
      nombre: this.nombre().trim(),
    };
    const destino = ['/comunidades-autonomas'];
    if (this.modoEdicion()) {
      this.comunidadAutonomaApi.actualizar(comunidad.codigo, comunidad).subscribe({
        next: () => this.router.navigate(destino),
        error: (error) => this.aviso.set(this.mensajeDeError(error)),
      });
    } else {
      this.comunidadAutonomaApi.crear(comunidad).subscribe({
        next: () => this.router.navigate(destino),
        error: (error) => this.aviso.set(this.mensajeDeError(error)),
      });
    }
  }

  private mensajeDeError(error: unknown): string {
    const problema = (error as { error?: { detail?: string; errors?: string[] } })?.error;
    if (problema?.errors?.length) {
      return problema.errors.join('. ');
    }
    return problema?.detail ?? 'No se ha podido guardar la comunidad autónoma.';
  }

  cargarParaEditar(codigo: string): void {
    this.comunidadAutonomaApi.obtenerPorCodigo(codigo).subscribe((ca: ComunidadAutonoma) => {
      this.id.set(ca.id ?? null);
      this.codigo.set(ca.codigo);
      this.nombre.set(ca.nombre);
      this.modoEdicion.set(true);
    });
  }

  cancelar(): void {
    this.volverAListado();
  }

  volverAListado(): void {
    this.router.navigate(['/comunidades-autonomas']);
  }
}
