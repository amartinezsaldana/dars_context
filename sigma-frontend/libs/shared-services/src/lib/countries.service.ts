import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CountriesResponse, ICountriesService } from '@shared-types';


@Injectable({
  providedIn: 'root'
})
export class CountriesService implements ICountriesService {
  constructor(private http: HttpClient) {}

  getCountries(): Observable<CountriesResponse> {
    return this.http.get<CountriesResponse>('assets/mocks/countries.json');
  }
}

