import { Observable } from 'rxjs';

// Modelo de datos
export interface Country {
    PHONE_CODE: string;
    COUNTRY_ID: number;
    COUNTRY_NAME: string;
    COUNTRY_CODE: string;
}

// Respuesta del endpoint
export interface CountriesResponse {
  registros: Country[];
  totalCount: number;
}

// Interfaz del servicio
export interface ICountriesService {
  getCountries(): Observable<CountriesResponse>;
}
