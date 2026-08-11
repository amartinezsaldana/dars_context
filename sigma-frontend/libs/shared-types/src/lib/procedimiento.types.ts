import { Observable } from "rxjs";

// Procedimientos
export interface Procedimiento {
  PROCEDURE_TYPES_INITIALS: string;
  PROCEDURE_TYPE_SHOW: string;
  PROCEDURE_TYPE_DESC: string;
  PROCEDURE_TYPE_ID: number;
}
export interface ProcedimientosResponse {
  registros: Procedimiento[];
  totalCount: number;
}

// Interfaz del servicio
export interface IProcedimientosService {
  getProcedimientos(): Observable<ProcedimientosResponse>;
}
