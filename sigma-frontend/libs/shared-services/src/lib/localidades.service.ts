import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { LocalidadesResponse, ILocalidadesService } from '@shared-types';

@Injectable({
  providedIn: 'root'
})
export class LocalidadesService implements ILocalidadesService {
  constructor(private http: HttpClient) {}

  getLocalidades(): Observable<LocalidadesResponse> {
    return this.http.get<LocalidadesResponse>('assets/mocks/localidades.json');
  }
}
