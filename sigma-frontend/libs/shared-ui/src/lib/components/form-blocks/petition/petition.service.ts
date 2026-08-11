import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { 
  CountriesResponse,
    DataTypeResponse,
    PrioritiesResponse,
    ServiceTypeOptionsResponse
} from '@shared-types';

import { 
  CountriesService,
  DataTypesService,
  PrioritiesService,
  ServiceTypeApi
} from '@shared-services';

@Injectable({
  providedIn: 'root'
})
export class PeticionService {
  constructor(
    private readonly countriesService: CountriesService,
    private readonly prioritiesService: PrioritiesService,
    private readonly serviceTypesService: ServiceTypeApi,
    private readonly dataTypesService: DataTypesService
  ) {}

  getCountries(): Observable<CountriesResponse> {
    return this.countriesService.getCountries();
  }
  getPriorities(): Observable<PrioritiesResponse> {
    return this.prioritiesService.getPriorities();
  }
  getServiceTypes(): Observable<ServiceTypeOptionsResponse> {
    return this.serviceTypesService.getServiceTypes();
  }

  getDataTypes(serviceTypeId: number): Observable<DataTypeResponse> {
    return this.dataTypesService.getDataTypes(serviceTypeId);
  }
}
  