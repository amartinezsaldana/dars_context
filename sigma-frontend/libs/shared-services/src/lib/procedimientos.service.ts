import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ProcedimientosResponse, IProcedimientosService } from '@shared-types';

@Injectable({
  providedIn: 'root'
})
export class ProcedimientosService implements IProcedimientosService {
  constructor(private http: HttpClient) {}

  getProcedimientos(): Observable<ProcedimientosResponse> {
    return this.http.get<ProcedimientosResponse>('assets/mocks/procedimientos.json');
  }
}
