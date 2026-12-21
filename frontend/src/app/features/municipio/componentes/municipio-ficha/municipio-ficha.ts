import { Component, inject, input, signal } from '@angular/core';
import { Router } from '@angular/router';
import { MunicipioApi } from '../../../../api/municipio/municipio-api';
import { Municipio } from '../../../../api/municipio/municipio.model';

@Component({
  selector: 'mlt-municipio-ficha',
  templateUrl: './municipio-ficha.html',
  styleUrl: './municipio-ficha.css',
})
export class MunicipioFicha {
  private readonly municipioApi = inject(MunicipioApi);
  private readonly router = inject(Router);

  codigo = input<string | null>(null);
  id = signal<number | null>(null);
  nombre = signal('');

  ngOnInit(): void {
    const codigo = this.codigo();
    if (codigo) {
      this.municipioApi.obtenerPorCodigo(codigo).subscribe((municipio: Municipio) => {
        this.id.set(municipio.id ?? null);
        this.nombre.set(municipio.nombre);
      });
    }
  }

  editar(): void {
    this.router.navigate(['/municipios', 'formulario', this.codigo()]);
  }

  volverAListado(): void {
    this.router.navigate(['/municipios']);
  }
}
