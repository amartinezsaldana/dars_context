import { Observable } from 'rxjs';

// Modelo de datos
export interface RequestCatalogue {
  QUERY_TYPE_ID: number;
  REQ_RSP_DATA_TYPE_ID: number;
  CATALOGUE_REQUEST_ID: number;
  EXPORT_TO_SILC: number;
  REQ_FIELD_TYPE_ID: number;
  SERVICE_BLOCK_ID: string;
  DATA_CATEGORY_ID: number;
  CATALOGUE_REQUEST_SHOW: string;
  CR_PREALTA: string;
  CATALOGUE_REQUEST_VALUE: string;
  SERVICE_ID: number;
  CATALOGUE_REQUEST_DESC: string;
  CR_ID: number;
  IN_FIELD_TYPE_ID: number;
}

// Respuesta del endpoint
export interface RequestsCatalogueResponse {
  registros: RequestCatalogue[];
  totalCount: number; 
}

// Interfaz del servicio
export interface IRequestsCatalogueService {
  getRequestsCatalogue(): Observable<RequestsCatalogueResponse>;
}
