import { Observable } from "rxjs";

// Operadoras
export interface Operadora {
  CSP_ALIAS: string;
  CSP_DESC: string;
  CSP_STANDARD: number;
  CSP_SHOW: string;
  CSP_HOST_ALIAS_HI1: string;
  CSP_ADDRESS: string;
  CSP_IMPL_HI1_DIR: number;
  CSP_SILC_ID: number;
  CSP_HIDDEN: number;
  CSP_IMPL_EHI1: number;
  CSP_STANDARD_HI1: number;
  CSP_EHI1_ALIAS: string;
  CSP_ID: number;
  CSP_HOST_ALIAS: string;
  CSP_HIDDEN_HI1: number;
}
export interface OperadorasResponse {
  registros: Operadora[];
  totalCount: number;
}

// Interfaz del servicio
export interface IOperadorasService {
  getOperadoras(): Observable<OperadorasResponse>;
}
