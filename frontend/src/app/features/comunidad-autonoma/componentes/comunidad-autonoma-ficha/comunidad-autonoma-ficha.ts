import { Component, inject, input, signal } from '@angular/core';
import { Router } from '@angular/router';
import { ComunidadAutonomaApi } from '../../../../api/comunidad-autonoma/comunidad-autonoma-api';
import { ComunidadAutonoma } from '../../../../api/comunidad-autonoma/comunidad-autonoma.model';

@Component({
  selector: 'mlt-comunidad-autonoma-ficha',
  templateUrl: './comunidad-autonoma-ficha.html',
  styleUrl: './comunidad-autonoma-ficha.css',
})
export class ComunidadAutonomaFicha {
  private readonly comunidadAutonomaApi = inject(ComunidadAutonomaApi);
  private readonly router = inject(Router);

  codigo = input<string | null>(null);
  id = signal<number | null>(null);
  nombre = signal('');

  ngOnInit(): void {
    const codigo = this.codigo();
    if (codigo) {
      this.comunidadAutonomaApi.obtenerPorCodigo(codigo).subscribe({
        next: (ca: ComunidadAutonoma) => {
          this.id.set(ca.id ?? null);
          this.nombre.set(ca.nombre);
        },
        error: () => {},
      });
    }
  }

  editar(): void {
    this.router.navigate(['/comunidades-autonomas', 'formulario', this.codigo()]);
  }

  volverAListado(): void {
    this.router.navigate(['/comunidades-autonomas']);
  }
}
