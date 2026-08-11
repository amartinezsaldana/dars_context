import { Observable } from "rxjs";

// Localidades
export interface Localidad {
  TOWN_NAME: string;
  TOWN_SHOW: string;
  TOWN_ID: number;
  HAS_COURT: number;
  TOWN_CODE: string;
  TOWN_CODE_XML: string;
  PROVINCE_CODE: string;
}
export interface LocalidadesResponse {
  registros: Localidad[];
  totalCount: number;
}

// Interfaz del servicio
export interface ILocalidadesService {
  getLocalidades(): Observable<LocalidadesResponse>;
}
