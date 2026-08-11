import { Observable } from 'rxjs';

// Modelo de datos
export interface Priority {
    INC_PRIORITY_ID: number;
    INC_PRIORITY_DESC: string;
}

// Respuesta del endpoint
export interface PrioritiesResponse {
  registros: Priority[];
  totalCount: number;
}

// Interfaz del servicio
export interface IPrioritiesService {
  getPriorities(): Observable<PrioritiesResponse>;
}
