import { Observable } from "rxjs";

// Monitorización
export interface DataType {
  IN_FIELD_TYPE_PREALTA: string;
  IN_FIELD_TYPE_VALUE: string;
  IN_FIELD_TYPE_SHOW: string;
  IN_FIELD_TYPE_DESC: string;
  IN_FIELD_TYPE_ID: number;
}

export interface DataTypeResponse {
  registros: DataType[];
  totalCount: number;
}

// Interfaz del servicio
export interface IDataTypeService{
  getDataTypes(serviceTypeId: number): Observable<DataTypeResponse>;
}

