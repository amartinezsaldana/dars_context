import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { RequestsCatalogueResponse, IRequestsCatalogueService } from '@shared-types';


@Injectable({
  providedIn: 'root'
})
export class RequestsCatalogueService implements IRequestsCatalogueService {
  constructor(private readonly http: HttpClient) {}

  getRequestsCatalogue(): Observable<RequestsCatalogueResponse> {
    return this.http.get<RequestsCatalogueResponse>('assets/mocks/requests-catalogue.json');
  }
}
