import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';

import { Provincia } from './provincia.model';

@Injectable({ providedIn: 'root' })
export class ProvinciaApi {
  private readonly http = inject(HttpClient);
  private readonly url = '/api/provincias';

  listarTodos() {
    return this.http.get<Provincia[]>(`${this.url}`);
  }

  listarPorComunidad(comunidadAutonomaId: number) {
    return this.http.get<Provincia[]>(`${this.url}?comunidadAutonomaId=${comunidadAutonomaId}`);
  }

  obtenerPorCodigo(codigo: string) {
    return this.http.get<Provincia>(`${this.url}/${codigo}`);
  }

  crear(codigo: string, nombre: string, comunidadAutonomaId: number) {
    return this.http.post<Provincia>(`${this.url}`, { codigo, nombre, comunidadAutonomaId });
  }

  actualizar(codigo: string, nombre: string, comunidadAutonomaId: number) {
    return this.http.put<Provincia>(`${this.url}/${codigo}`, { nombre, comunidadAutonomaId });
  }

  borrar(codigo: string) {
    return this.http.delete<void>(`${this.url}/${codigo}`);
  }
}