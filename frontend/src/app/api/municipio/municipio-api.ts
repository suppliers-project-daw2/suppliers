import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';

import { Municipio } from './municipio.model';

@Injectable({ providedIn: 'root' })
export class MunicipioApi {
  private readonly http = inject(HttpClient);
  private readonly url = '/api/municipios';

  listarPorProvincia(provinciaId: number) {
    return this.http.get<Municipio[]>(`${this.url}?provinciaId=${provinciaId}`);
  }

  obtenerPorCodigo(codigo: string) {
    return this.http.get<Municipio>(`${this.url}/${codigo}`);
  }

  obtenerPorId(id: number) {
    return this.http.get<Municipio>(`${this.url}/id/${id}`);
  }

  crear(codigo: string, nombre: string, provinciaId: number) {
    return this.http.post<Municipio>(`${this.url}`, { codigo, nombre, provinciaId });
  }

  actualizar(codigo: string, nombre: string) {
    return this.http.put<Municipio>(`${this.url}/${codigo}`, { nombre });
  }

  borrar(codigo: string) {
    return this.http.delete<void>(`${this.url}/${codigo}`);
  }
}