import { Observable } from "rxjs";

// Monitorización
export interface Monitorizacion {
  SERVICE_SHOW: string;
  SERVICE_VALUE: string;
  SERVICE_ID: number;
  SERVICE_DESC: string;
}
export interface MonitorizacionesResponse {
  registros: Monitorizacion[];
  totalCount: number;
}

// Interfaz del servicio
export interface IMonitorizacionesService {
  getMonitorizaciones(): Observable<MonitorizacionesResponse>;
}
