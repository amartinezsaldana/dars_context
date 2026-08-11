import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MonitorizacionesResponse, IMonitorizacionesService } from '@shared-types';

@Injectable({
  providedIn: 'root'
})
export class MonitorizacionesService implements IMonitorizacionesService {
  constructor(private http: HttpClient) {}

  getMonitorizaciones(): Observable<MonitorizacionesResponse> {
    return this.http.get<MonitorizacionesResponse>('assets/mocks/monitorizaciones.json');
  }
}
