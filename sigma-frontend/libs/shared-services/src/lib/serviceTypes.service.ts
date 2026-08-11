import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ServiceTypeOptionsResponse, IServiceTypeApi } from '@shared-types';


@Injectable({
  providedIn: 'root'
})
export class ServiceTypeApi implements IServiceTypeApi {
  constructor(private http: HttpClient) {}

  getServiceTypes(): Observable<ServiceTypeOptionsResponse> {
    return this.http.get<ServiceTypeOptionsResponse>('assets/mocks/serviceTypes.json');
  }
}



