import { Component, inject, input, signal } from '@angular/core';
import { Router } from '@angular/router';
import { ProvinciaApi } from '../../../../api/provincia/provincia-api';
import { Provincia } from '../../../../api/provincia/provincia.model';

@Component({
  selector: 'mlt-provincia-ficha',
  templateUrl: './provincia-ficha.html',
  styleUrl: './provincia-ficha.css',
})
export class ProvinciaFicha {
  private readonly provinciaApi = inject(ProvinciaApi);
  private readonly router = inject(Router);

  codigo = input<string | null>(null);
  id = signal<number | null>(null);
  nombre = signal('');

  ngOnInit(): void {
    const codigo = this.codigo();
    if (codigo) {
      this.provinciaApi.obtenerPorCodigo(codigo).subscribe({
        next: (provincia: Provincia) => {
          this.id.set(provincia.id ?? null);
          this.nombre.set(provincia.nombre);
        },
        error: () => {},
      });
    }
  }

  editar(): void {
    this.router.navigate(['/provincias', 'formulario', this.codigo()]);
  }

  volverAListado(): void {
    this.router.navigate(['/provincias']);
  }
}
