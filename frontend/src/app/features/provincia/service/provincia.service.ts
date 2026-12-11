import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Provincia } from '../../../../api/provincia/provincia.model';

@Injectable({
  providedIn: 'root'
})
export class ProvinciaService {

  private apiUrl = '/api/provincia';

  constructor(private http: HttpClient) { }

  getAll(): Observable<Provincia[]> {
    return this.http.get<Provincia[]>(this.apiUrl);
  }

  getByCodigo(codigo: string): Observable<Provincia> {
    return this.http.get<Provincia>(`${this.apiUrl}/${codigo}`);
  }

  create(provincia: Provincia): Observable<Provincia> {
    return this.http.post<Provincia>(this.apiUrl, provincia);
  }

  update(codigo: string, provincia: Provincia): Observable<Provincia> {
    return this.http.put<Provincia>(`${this.apiUrl}/${codigo}`, provincia);
  }

  deleteByCodigo(codigo: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${codigo}`);
  }
}