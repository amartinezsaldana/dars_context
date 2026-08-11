import { Observable } from 'rxjs';

// Modelo de datos
export interface Provincia {
  COUNTRY_ID: number;
  PROVINCE_ID: number;
  PROVINCE_NAME: string;
  PROVINCE_CODE: string;
}

// Respuesta del endpoint
export interface ProvinciasResponse {
  registros: Provincia[];
  totalCount: number;
}

// Interfaz del servicio
export interface IProvinciasService {
  getProvincias(): Observable<ProvinciasResponse>;
}
