import { Observable } from 'rxjs';

// Modelo de datos para DataRetention
export interface DataRetention {
  IS_DELETED: number;
  CSP_SHOW: string;
  WARRANT_PK_ID: number;
  DILIG_PREV_ID: number;
  END_DATE: string;
  RD_HEADER_ID: string;
  ADDITIONAL_ATTACHMENT_ID: number;
  REQUEST_STATUS_ID: string;
  SUBGRUPO: string;
  ESPECIALIDAD: string;
  PRIORITY_ID: number;
  WARRANT_ROOT_ID: number;
  DATA_HEADER_ID: number;
  REQUEST_STATUS_NAME: string;
  CSP_HOST_ALIAS: string;
  DOWNLOAD_STATUS_SHOW: string;
  COD_GRUPO: string;
  IN_FIELD_TYPE_ID: number;
  CSP_ALIAS: string;
  REQ_RSP_DATA_TYPE_ID: number;
  START_HOUR: string;
  FLOW_STATE_SHOW: string;
  REQUEST_NUMBER: string;
  REJECTION_CAUSE: string;
  CREATION_DATE: string;
  WARRANT_CREATION_DATE: string;
  WARRANT_DOCUMENT_DATE: string;
  QTIP: string;
  FLOW_STATE_ID: number;
  CATALOGUE_REQUEST_SHOW: string;
  IN_FIELD_TYPE_SHOW: string;
  MODIFICATION_DATE: string;
  ORGANIZACION: string;
  SENT_REQUEST_PK_ID: number;
  CR_ID: number;
  DOWNLOAD_STATUS_ID: number;
  PROCEDURE_NUMBER: string;
  GRUPO: string;
  COMMENTS: string;
  COMMENTS_TO_ADMIN: string;
  CSP_SILC_ID: number;
  WARRANT_ID_XML: string;
  BEFORE_REQUEST_ID: string;
  SENT_REQUEST_ID: number;
  END_HOUR: string;
  ORIGINAL_WARRANT_DATE: string;
  CSP_ID: number;
  DELIVERY_POINT_HIB: string;
  DELIVERY_POINT_HIA: string;
  READABLE_COD_GRUPO: string;
  REQUEST_STATUS_SHOW: string;
  WARRANT_ATTACHMENT_ID: number;
  FILENAME: string;
  RDHI_STATE: number;
  CSP_STANDARD: number;
  IN_FIELD_TYPE_VALUE: string;
  EQUIPO: string;
  EDITING_USER_NAME: string;
  START_DATE: string;
  USER_NAME: string;
  PRIORITY_DESC: string;
  NUM_REF_INTERNA: string;
  UNIDAD: string;
  INPUT_FIELD_VALUE: string;
  CR_PREALTA: string;
  HI_STATE_SHOW: string;
  INPUT_FIELD_ID: number;
  FILEPATH: string;
  NIV: string;
  INCIDENCE_COUNT: number;
}

// Respuesta del endpoint
export interface DataRetentionResponse {
  registros: DataRetention[];
  totalCount: number;
}

// Interfaz del servicio
export interface IDataRetentionService {
  getDataRetentions(): Observable<DataRetentionResponse>;
}
