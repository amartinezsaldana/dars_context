import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { JuzgadosResponse, IJuzgadosService } from '@shared-types';

@Injectable({
  providedIn: 'root'
})
export class JuzgadosService implements IJuzgadosService {
  constructor(private http: HttpClient) {}

  getJuzgados(): Observable<JuzgadosResponse> {
    return this.http.get<JuzgadosResponse>('assets/mocks/juzgados.json');
  }
}
