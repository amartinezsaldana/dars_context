import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { OperadorasResponse, IOperadorasService } from '@shared-types';

@Injectable({
  providedIn: 'root'
})
export class OperadorasService implements IOperadorasService {
  constructor(private http: HttpClient) {}

  getOperadoras(): Observable<OperadorasResponse> {
    return this.http.get<OperadorasResponse>('assets/mocks/operadoras.json');
  }
}
