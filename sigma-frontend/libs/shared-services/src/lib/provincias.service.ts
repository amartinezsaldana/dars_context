import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ProvinciasResponse, IProvinciasService } from '@shared-types';


@Injectable({
  providedIn: 'root'
})
export class ProvinciasService implements IProvinciasService {
  constructor(private http: HttpClient) {}

  getProvincias(): Observable<ProvinciasResponse> {
    return this.http.get<ProvinciasResponse>('assets/mocks/provincias.json');
  }
}

