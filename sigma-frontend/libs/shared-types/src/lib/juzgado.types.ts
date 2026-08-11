import { Observable } from "rxjs";

export interface Juzgado {
  TOWN_ID: number;
  COURT_NUMBER: string;
  COURT_SHOW: string;
  COURT_TYPE_ID: number;
  FUNCTIONAL_UNIT_CODE: string;
  PROVINCE_ID: number;
  COURT_CODE: string;
  COURT_ID: number;
  COURT_DESC: string;
}
export interface JuzgadosResponse {
  registros: Juzgado[];
  totalCount: number;
}

// Interfaz del servicio
export interface IJuzgadosService {
  getJuzgados(): Observable<JuzgadosResponse>;
}
