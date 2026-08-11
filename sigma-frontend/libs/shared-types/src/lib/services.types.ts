import { Observable } from "rxjs";

// Monitorización
export interface ServiceTypeOption {
  SERVICE_SHOW: string;
  SERVICE_VALUE: string;
  SERVICE_ID: number;
  SERVICE_DESC: string;
  servicesByCsp: string;
}

export interface ServiceTypeOptionsResponse {
  registros: ServiceTypeOption[];
  totalCount: number;
}

// Interfaz del servicio
export interface IServiceTypeApi{
  getServiceTypes(): Observable<ServiceTypeOptionsResponse>;
}
