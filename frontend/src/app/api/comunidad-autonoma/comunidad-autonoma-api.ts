import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';

import { ComunidadAutonoma } from './comunidad-autonoma.model';

@Injectable({ providedIn: 'root' })
export class ComunidadAutonomaApi {
  private readonly http = inject(HttpClient);
  private readonly url = '/api/comunidades-autonomas';

  listarTodos() {
    return this.http.get<ComunidadAutonoma[]>(`${this.url}`);
  }

  listarPorId(id: number) {
    return this.http.get<ComunidadAutonoma>(`${this.url}/id/${id}`);
  }

  obtenerPorCodigo(codigo: string) {
    return this.http.get<ComunidadAutonoma>(`${this.url}/${codigo}`);
  }

  crear(comunidad: any) {
    return this.http.post<ComunidadAutonoma>(`${this.url}`, comunidad);
  }

  actualizar(codigo: string, comunidad: any) {
    return this.http.put<ComunidadAutonoma>(`${this.url}/${codigo}`, comunidad);
  }

  borrar(codigo: string) {
    return this.http.delete<void>(`${this.url}/${codigo}`);
  }
}